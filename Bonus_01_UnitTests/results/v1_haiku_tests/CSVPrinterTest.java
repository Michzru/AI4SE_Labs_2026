/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.apache.commons.csv;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.time.Duration;
import java.util.Arrays;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

class CSVPrinterTest {

    /** Writer that counts flush calls and records close. */
    private static final class TrackingWriter extends java.io.StringWriter {
        int flushCount;
        boolean closed;
        IOException closeFailure;

        @Override
        public void flush() {
            flushCount++;
        }

        @Override
        public void close() throws IOException {
            closed = true;
            if (closeFailure != null) {
                throw closeFailure;
            }
        }
    }

    /** Appendable that fails on the first append and succeeds afterwards. */
    private static final class FailOnceAppendable implements Appendable {
        private boolean failed;
        private final StringBuilder sb = new StringBuilder();

        @Override
        public Appendable append(final CharSequence csq) throws IOException {
            if (!failed) {
                failed = true;
                throw new IOException("first append fails");
            }
            sb.append(csq);
            return this;
        }

        @Override
        public Appendable append(final CharSequence csq, final int start, final int end) throws IOException {
            return append(csq.subSequence(start, end));
        }

        @Override
        public Appendable append(final char c) throws IOException {
            return append(String.valueOf(c));
        }
    }

    private static ResultSet resultSetWithRows() throws SQLException {
        final ResultSetMetaData md = mock(ResultSetMetaData.class);
        when(md.getColumnCount()).thenReturn(2);
        when(md.getColumnLabel(1)).thenReturn("id");
        when(md.getColumnLabel(2)).thenReturn("name");
        final ResultSet rs = mock(ResultSet.class);
        when(rs.getMetaData()).thenReturn(md);
        when(rs.next()).thenReturn(true, true, false);
        when(rs.getObject(1)).thenReturn("a", "c");
        when(rs.getObject(2)).thenReturn("b", "d");
        return rs;
    }

    @Test
    void testPrintRecordDefaultQuotesOnlyWhenNeeded() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecord("a", "b c", "d,e");
        }
        assertEquals("a,b c,\"d,e\"\r\n", sb.toString());
    }

    @Test
    void testPrintNullFirstValueAsQuotedEmptyString() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecord(null, "x");
        }
        assertEquals("\"\",x\r\n", sb.toString());
    }

    @Test
    void testPrintNullUsesNullStringWhenSet() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.withNullString("NULL"))) {
            printer.printRecord(null, "x");
        }
        assertEquals("NULL,x\r\n", sb.toString());
    }

    @Test
    void testPrintNullWithQuoteModeAllUsesQuotedNullString() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.builder().setNullString("NULL").setQuoteMode(QuoteMode.ALL).get())) {
            printer.printRecord(null, "x");
        }
        assertEquals("\"NULL\",\"x\"\r\n", sb.toString());
    }

    @Test
    void testPrintRecordFromIterableAndStream() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecord(Arrays.asList(1, 2, 3));
            printer.printRecord(Stream.of("a", "b"));
        }
        assertEquals("1,2,3\r\na,b\r\n", sb.toString());
    }

    @Test
    void testPrintRecordsFromIterableWithNestedValues() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecords(Arrays.asList(new Object[] { "a", "b" }, Arrays.asList("c", "d"), "e"));
        }
        assertEquals("a,b\r\nc,d\r\ne\r\n", sb.toString());
    }

    @Test
    void testPrintRecordsVarargsAndStream() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecords(new Object[] { new Object[] { "a", "b" }, "c" });
            printer.printRecords(Stream.of(Arrays.asList(1, 2), "x"));
        }
        assertEquals("a,b\r\nc\r\n1,2\r\nx\r\n", sb.toString());
    }

    @Test
    void testPrintRecordsHonoursMaxRows() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.builder().setMaxRows(1).get())) {
            printer.printRecords(Arrays.asList("a", "b"));
        }
        assertEquals("a\r\n", sb.toString());
    }

    @Test
    void testPrintCommentWritesMarkerAndSeparator() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.withCommentMarker('#'))) {
            printer.printComment("hi");
            printer.printRecord("a");
        }
        assertEquals("# hi\r\na\r\n", sb.toString());
    }

    @Test
    void testPrintCommentSplitsLinesAndHandlesLineBreaks() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withCommentMarker('#');
        for (final String comment : Arrays.asList("x\ny", "x\r\ny", "x\ry")) {
            final StringBuilder sb = new StringBuilder();
            try (CSVPrinter printer = new CSVPrinter(sb, format)) {
                printer.printComment(comment);
            }
            assertEquals("# x\r\n# y\r\n", sb.toString(), comment);
        }
    }

    @Test
    void testPrintCommentIgnoredWhenNullOrMarkerUnset() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.withCommentMarker('#'))) {
            printer.printComment(null);
        }
        assertEquals("", sb.toString());
        final StringBuilder sb2 = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb2, CSVFormat.DEFAULT)) {
            printer.printComment("ignored");
        }
        assertEquals("", sb2.toString());
    }

    @Test
    void testPrintCommentAfterPartialRecordStartsNewLine() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.withCommentMarker('#'))) {
            printer.print("a");
            printer.printComment("c");
        }
        assertEquals("a\r\n# c\r\n", sb.toString());
    }

    @Test
    void testHeaderAndHeaderCommentsPrintedInConstructor() throws IOException {
        final StringBuilder sb = new StringBuilder();
        final CSVFormat format = CSVFormat.DEFAULT.withHeaderComments("c1").withCommentMarker('#').withHeader("h1", "h2");
        try (CSVPrinter printer = new CSVPrinter(sb, format)) {
            printer.printRecord("1", "2");
        }
        assertEquals("# c1\r\nh1,h2\r\n1,2\r\n", sb.toString());
    }

    @Test
    void testSkipHeaderRecordSuppressesHeader() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.withHeader("h1", "h2").withSkipHeaderRecord(true))) {
            printer.printRecord("1", "2");
        }
        assertEquals("1,2\r\n", sb.toString());
    }

    @Test
    void testPrintSeveralValuesThenPrintln() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.print("a");
            printer.print("b");
            printer.println();
            assertEquals(0, printer.getRecordCount());
        }
        assertEquals("a,b\r\n", sb.toString());
    }

    @Test
    void testRecordCountAndGetOut() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecord("a");
            printer.printRecord("b");
            assertEquals(2, printer.getRecordCount());
            assertSame(sb, printer.getOut());
        }
    }

    @Test
    void testPrintReaderValueIsQuotedAndEscaped() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.print(new StringReader("x\"y"));
        }
        assertEquals("\"x\"\"y\"", sb.toString());
    }

    @Test
    void testPrintInputStreamValueIsBase64Quoted() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.print(new ByteArrayInputStream("abc".getBytes(StandardCharsets.UTF_8)));
        }
        assertEquals("\"YWJj\"", sb.toString());
    }

    @Test
    void testPrintWithEscapesWhenQuoteDisabled() throws IOException {
        final StringBuilder sb = new StringBuilder();
        final CSVFormat format = CSVFormat.DEFAULT.builder().setQuote((Character) null).setEscape('\\').get();
        try (CSVPrinter printer = new CSVPrinter(sb, format)) {
            printer.printRecord("a,b");
        }
        assertEquals("a\\,b\r\n", sb.toString());
    }

    @Test
    void testFlushDelegatesOnlyToFlushableAppendable() throws IOException {
        final TrackingWriter writer = new TrackingWriter();
        try (CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            printer.flush();
            assertEquals(1, writer.flushCount);
        }
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.flush();
        }
        assertEquals("", sb.toString());
    }

    @Test
    void testCloseFlushesWhenAutoFlushOrRequested() throws IOException {
        final TrackingWriter autoWriter = new TrackingWriter();
        new CSVPrinter(autoWriter, CSVFormat.DEFAULT.withAutoFlush(true)).close();
        assertEquals(1, autoWriter.flushCount);
        assertTrue(autoWriter.closed);

        final TrackingWriter explicitWriter = new TrackingWriter();
        new CSVPrinter(explicitWriter, CSVFormat.DEFAULT).close(true);
        assertEquals(1, explicitWriter.flushCount);

        final TrackingWriter plainWriter = new TrackingWriter();
        new CSVPrinter(plainWriter, CSVFormat.DEFAULT).close(false);
        assertEquals(0, plainWriter.flushCount);
        assertTrue(plainWriter.closed);
    }

    @Test
    void testCloseFailurePropagates() throws IOException {
        final TrackingWriter writer = new TrackingWriter();
        writer.closeFailure = new IOException("close failed");
        final CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT);
        final IOException e = assertThrows(IOException.class, printer::close);
        assertEquals("close failed", e.getMessage());
    }

    @Test
    void testConstructorRejectsNullArguments() {
        final NullPointerException a = assertThrows(NullPointerException.class,
                () -> new CSVPrinter(null, CSVFormat.DEFAULT));
        assertEquals("appendable", a.getMessage());
        final NullPointerException f = assertThrows(NullPointerException.class,
                () -> new CSVPrinter(new StringBuilder(), null));
        assertEquals("format", f.getMessage());
    }

    @Test
    void testLockIsReleasedWhenAppendableFails() throws IOException {
        final FailOnceAppendable appendable = new FailOnceAppendable();
        final CSVPrinter printer = new CSVPrinter(appendable, CSVFormat.DEFAULT);
        assertThrows(IOException.class, () -> printer.print("a"));
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> printer.println());
        assertEquals("\r\n", appendable.sb.toString());
    }

    @Test
    void testPrintHeadersFromResultSet() throws Exception {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printHeaders(resultSetWithRows());
        }
        assertEquals("id,name\r\n", sb.toString());
    }

    @Test
    void testPrintRecordsFromResultSet() throws Exception {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecords(resultSetWithRows());
            assertEquals(2, printer.getRecordCount());
        }
        assertEquals("a,b\r\nc,d\r\n", sb.toString());
    }

    @Test
    void testPrintRecordsFromResultSetWithHeader() throws Exception {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecords(resultSetWithRows(), true);
        }
        assertEquals("id,name\r\na,b\r\nc,d\r\n", sb.toString());
    }

    @Test
    void testPrintRecordsFromResultSetWithClobAndBlob() throws Exception {
        final Clob clob = mock(Clob.class);
        when(clob.getCharacterStream()).thenReturn(new StringReader("c1"));
        final Blob blob = mock(Blob.class);
        when(blob.getBinaryStream()).thenReturn(new ByteArrayInputStream("xy".getBytes(StandardCharsets.UTF_8)));
        final ResultSetMetaData md = mock(ResultSetMetaData.class);
        when(md.getColumnCount()).thenReturn(2);
        final ResultSet rs = mock(ResultSet.class);
        when(rs.getMetaData()).thenReturn(md);
        when(rs.next()).thenReturn(true, false);
        when(rs.getObject(1)).thenReturn(clob);
        when(rs.getObject(2)).thenReturn(blob);
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.printRecords(rs);
        }
        assertEquals("\"c1\",\"eHk=\"\r\n", sb.toString());
    }

    @Test
    void testPrintRecordsFromResultSetFailsWithSqlException() throws Exception {
        final ResultSet rs = mock(ResultSet.class);
        when(rs.getMetaData()).thenThrow(new SQLException("no metadata"));
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            assertThrows(SQLException.class, () -> printer.printRecords(rs));
        }
    }

    @Test
    void testPrintRecordsStreamAndWriterIsNotClosedByPrinterUntilClose() throws IOException {
        final TrackingWriter writer = new TrackingWriter();
        final CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT);
        printer.printRecords(Stream.of("a", "b"));
        assertFalse(writer.closed);
        printer.close();
        assertTrue(writer.closed);
        assertEquals("a\r\nb\r\n", writer.toString());
    }

    @Test
    void testPrintRecordAppendableOverloadOnFormat() throws IOException {
        final StringBuilder sb = new StringBuilder();
        CSVFormat.DEFAULT.printRecord(sb, "a", "b");
        assertEquals("a,b\r\n", sb.toString());
    }

    @Test
    void testWriterCloseFailureIsNotPrinterSwallowed() throws IOException {
        final Writer writer = new TrackingWriter();
        try (CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            printer.printRecord("z");
        }
        assertEquals("z\r\n", writer.toString());
    }

    private static void assertLockReleased(final CSVPrinter printer) {
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> printer.println());
    }

    @Test
    void testLocksReleasedAfterEachPublicMethod() throws Exception {
        final CSVPrinter printer = new CSVPrinter(new StringBuilder(), CSVFormat.DEFAULT.withCommentMarker('#'));
        printer.printComment("c");
        assertLockReleased(printer);
        printer.println();
        assertLockReleased(printer);
        printer.print("x");
        assertLockReleased(printer);
        printer.printRecord(Arrays.asList("a"));
        assertLockReleased(printer);
        printer.printRecord(Stream.of("b"));
        assertLockReleased(printer);
        printer.printRecords(resultSetWithRows());
        assertLockReleased(printer);
        printer.printHeaders(resultSetWithRows());
        assertLockReleased(printer);
        printer.printRecords(Stream.of("d"));
        assertLockReleased(printer);
        printer.close();
    }

    @Test
    void testPrintRecordsFromResultSetHonoursMaxRows() throws Exception {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.builder().setMaxRows(1).get())) {
            printer.printRecords(resultSetWithRows());
            assertEquals(1, printer.getRecordCount());
        }
        assertEquals("a,b\r\n", sb.toString());
    }

    @Test
    void testPrintCommentWithTrailingCarriageReturn() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT.withCommentMarker('#'))) {
            printer.printComment("x\r");
        }
        assertEquals("# x\r\n# \r\n", sb.toString());
    }

    @Test
    void testPrintReaderAfterValueWritesDelimiterFirst() throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(sb, CSVFormat.DEFAULT)) {
            printer.print("a");
            printer.print(new StringReader("b"));
            printer.println();
        }
        assertEquals("a,\"b\"\r\n", sb.toString());
    }
}
