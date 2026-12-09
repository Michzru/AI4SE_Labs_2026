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

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link CSVPrinter}.
 */
class CSVPrinterTest {

    /** Writer that records flush and close calls and can fail on flush. */
    private static final class RecordingWriter extends StringWriter {
        private int flushCount;
        private int closeCount;
        private final boolean failOnFlush;

        RecordingWriter(final boolean failOnFlush) {
            this.failOnFlush = failOnFlush;
        }

        @Override
        public void close() throws IOException {
            closeCount++;
            super.close();
        }

        @Override
        public void flush() {
            flushCount++;
            if (failOnFlush) {
                throw new IllegalStateException("flush failed");
            }
        }
    }

    /** Writer that always fails on write. */
    private static final class FailingWriter extends Writer {
        @Override
        public void close() {
            // nothing
        }

        @Override
        public void flush() {
            // nothing
        }

        @Override
        public void write(final char[] cbuf, final int off, final int len) throws IOException {
            throw new IOException("write failed");
        }
    }

    private static final CSVFormat COMMENTS = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();

    private static void assertUnlocked(final CSVPrinter printer) {
        // the preemptive timeout runs the code in another thread: a lock still held by this thread would block it
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> printer.print("z"));
    }

    private static Connection connection() throws SQLException {
        final Connection c = DriverManager.getConnection("jdbc:h2:mem:");
        try (Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T (ID INT, NAME VARCHAR(20), NOTE CLOB, DATA BLOB)");
            st.execute("INSERT INTO T VALUES (1, 'a', 'clobtext', X'010203')");
            st.execute("INSERT INTO T VALUES (2, NULL, 'x', X'04')");
            st.execute("INSERT INTO T VALUES (3, 'c', 'y', X'05')");
        }
        return c;
    }

    @Test
    void testConstructorNullArguments() {
        assertEquals("appendable", assertThrows(NullPointerException.class, () -> new CSVPrinter(null, CSVFormat.DEFAULT)).getMessage());
        assertEquals("format", assertThrows(NullPointerException.class, () -> new CSVPrinter(new StringBuilder(), null)).getMessage());
    }

    @Test
    void testGetOutAndRecordCount() throws IOException {
        final StringBuilder out = new StringBuilder();
        try (CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT)) {
            assertSame(out, printer.getOut());
            assertEquals(0, printer.getRecordCount());
            printer.printRecord("a");
            assertEquals(1, printer.getRecordCount());
            printer.printRecord("b");
            assertEquals(2, printer.getRecordCount());
            printer.println();
            assertEquals(2, printer.getRecordCount());
        }
        assertEquals("a\r\nb\r\n\r\n", out.toString());
    }

    @Test
    void testHeaderIsPrintedAndCounted() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT.builder().setHeader("a", "b").get());
        assertEquals("a,b\r\n", out.toString());
        assertEquals(1, printer.getRecordCount());
        printer.printRecord(1, 2);
        assertEquals("a,b\r\n1,2\r\n", out.toString());
    }

    @Test
    void testHeaderSkipped() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT.builder().setHeader("a", "b").setSkipHeaderRecord(true).get());
        assertEquals("", out.toString());
        assertEquals(0, printer.getRecordCount());
    }

    @Test
    void testHeaderComments() throws IOException {
        final StringBuilder out = new StringBuilder();
        new CSVPrinter(out, COMMENTS.builder().setHeaderComments("c1", "c2").setHeader("a", "b").get());
        assertEquals("# c1\r\n# c2\r\na,b\r\n", out.toString());
    }

    @Test
    void testHeaderCommentsIgnoredWithoutCommentMarker() throws IOException {
        final StringBuilder out = new StringBuilder();
        new CSVPrinter(out, CSVFormat.DEFAULT.builder().setHeaderComments("c1").setHeader("a").get());
        assertEquals("a\r\n", out.toString());
    }

    @Test
    void testHeaderCommentsWithoutHeader() throws IOException {
        final StringBuilder out = new StringBuilder();
        new CSVPrinter(out, COMMENTS.builder().setHeaderComments("c1").get());
        assertEquals("# c1\r\n", out.toString());
    }

    @Test
    void testPrint() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
        printer.print("a");
        printer.print(null);
        printer.print(3);
        printer.print("x,y");
        assertEquals("a,,3,\"x,y\"", out.toString());
        printer.println();
        printer.print(null);
        assertEquals("a,,3,\"x,y\"\r\n\"\"", out.toString());
    }

    @Test
    void testPrintRecordVarargsAndIterable() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
        printer.printRecord("a", null, "c");
        printer.printRecord(null, "b");
        printer.printRecord(Arrays.asList(1, 2, 3));
        printer.printRecord(Collections.emptyList());
        assertEquals("a,,c\r\n\"\",b\r\n1,2,3\r\n\r\n", out.toString());
        assertEquals(4, printer.getRecordCount());
    }

    @Test
    void testPrintRecordStream() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
        printer.printRecord(Stream.of("a", "b,c", 3));
        printer.printRecord(Stream.of("d", "e").parallel());
        assertEquals("a,\"b,c\",3\r\nd,e\r\n", out.toString());
        assertEquals(2, printer.getRecordCount());
    }

    @Test
    void testPrintRecords() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
        printer.printRecords(Arrays.asList(new Object[] { "a", "b" }, Arrays.asList("c", "d"), "e"));
        assertEquals("a,b\r\nc,d\r\ne\r\n", out.toString());
        assertEquals(3, printer.getRecordCount());
        printer.printRecords(new Object[] { new Object[] { "f" }, "g" });
        assertEquals("a,b\r\nc,d\r\ne\r\nf\r\ng\r\n", out.toString());
        printer.printRecords(Stream.of(Arrays.asList("h", "i"), "j"));
        assertEquals("a,b\r\nc,d\r\ne\r\nf\r\ng\r\nh,i\r\nj\r\n", out.toString());
        assertEquals(7, printer.getRecordCount());
    }

    @Test
    void testPrintRecordsHonoursMaxRows() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT.builder().setMaxRows(2).get());
        printer.printRecords(Arrays.asList("a", "b", "c"));
        assertEquals("a\r\nb\r\n", out.toString());
        printer.printRecords(Stream.of("x", "y", "z"));
        assertEquals("a\r\nb\r\nx\r\ny\r\n", out.toString());
    }

    @Test
    void testPrintComment() throws IOException {
        final String[][] cases = { { "hello", "# hello\r\n" }, { "a\nb", "# a\r\n# b\r\n" }, { "a\rb", "# a\r\n# b\r\n" }, { "a\r\nb", "# a\r\n# b\r\n" },
                { "a\r\n\r\nb", "# a\r\n# \r\n# b\r\n" }, { "a\r", "# a\r\n# \r\n" }, { "a\n", "# a\r\n# \r\n" }, { "", "# \r\n" } };
        for (final String[] c : cases) {
            final StringBuilder out = new StringBuilder();
            new CSVPrinter(out, COMMENTS).printComment(c[0]);
            assertEquals(c[1], out.toString(), "comment '" + c[0].replace("\r", "\\r").replace("\n", "\\n") + "'");
        }
    }

    @Test
    void testPrintCommentNullOrWithoutMarker() throws IOException {
        final StringBuilder out = new StringBuilder();
        new CSVPrinter(out, COMMENTS).printComment(null);
        assertEquals("", out.toString());
        new CSVPrinter(out, CSVFormat.DEFAULT).printComment("x");
        assertEquals("", out.toString());
    }

    @Test
    void testPrintCommentAfterValuesStartsNewLine() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, COMMENTS);
        printer.print("x");
        printer.printComment("c");
        assertEquals("x\r\n# c\r\n", out.toString());
        printer.print("y");
        assertEquals("x\r\n# c\r\ny", out.toString());
    }

    @Test
    void testPrintCommentWithoutRecordSeparator() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, COMMENTS.builder().setRecordSeparator((String) null).get());
        printer.printComment("a");
        printer.print("x");
        assertEquals("# ax", out.toString());
    }

    @Test
    void testFlushOnFlushableAndNonFlushable() throws IOException {
        final RecordingWriter writer = new RecordingWriter(false);
        final CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT);
        printer.flush();
        assertEquals(1, writer.flushCount);
        new CSVPrinter(new StringBuilder(), CSVFormat.DEFAULT).flush();
    }

    @Test
    void testCloseWithoutFlush() throws IOException {
        final RecordingWriter writer = new RecordingWriter(false);
        new CSVPrinter(writer, CSVFormat.DEFAULT).close();
        assertEquals(0, writer.flushCount);
        assertEquals(1, writer.closeCount);
    }

    @Test
    void testCloseWithFlush() throws IOException {
        final RecordingWriter writer = new RecordingWriter(false);
        new CSVPrinter(writer, CSVFormat.DEFAULT).close(true);
        assertEquals(1, writer.flushCount);
        assertEquals(1, writer.closeCount);
    }

    @Test
    void testCloseWithAutoFlush() throws IOException {
        final RecordingWriter writer = new RecordingWriter(false);
        new CSVPrinter(writer, CSVFormat.DEFAULT.builder().setAutoFlush(true).get()).close();
        assertEquals(1, writer.flushCount);
        assertEquals(1, writer.closeCount);
        final RecordingWriter explicitNoFlush = new RecordingWriter(false);
        new CSVPrinter(explicitNoFlush, CSVFormat.DEFAULT.builder().setAutoFlush(true).get()).close(false);
        assertEquals(1, explicitNoFlush.flushCount);
    }

    @Test
    void testCloseStillClosesWhenFlushFails() throws IOException {
        final RecordingWriter writer = new RecordingWriter(true);
        final CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT);
        final IllegalStateException e = assertThrows(IllegalStateException.class, () -> printer.close(true));
        assertEquals("flush failed", e.getMessage());
        assertEquals(1, writer.closeCount);
    }

    @Test
    void testCloseNonCloseableAppendable() throws IOException {
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
        printer.print("a");
        printer.close();
        printer.close(true);
        assertEquals("a", out.toString());
    }

    @Test
    void testLocksAreReleased() throws IOException {
        final CSVPrinter printer = new CSVPrinter(new StringBuilder(), COMMENTS);
        printer.print("a");
        assertUnlocked(printer);
        printer.printComment("c");
        assertUnlocked(printer);
        printer.println();
        assertUnlocked(printer);
        printer.printRecord("a", "b");
        assertUnlocked(printer);
        printer.printRecord(Arrays.asList("a", "b"));
        assertUnlocked(printer);
        printer.printRecord(Stream.of("a", "b"));
        assertUnlocked(printer);
        printer.printComment(null);
        assertUnlocked(printer);
    }

    @Test
    void testLockIsReleasedAfterFailure() {
        assertTimeoutPreemptively(Duration.ofSeconds(5), () -> {
            final CSVPrinter printer = new CSVPrinter(new StringBuilder(), COMMENTS);
            final CSVPrinter failing = new CSVPrinter(new StringBuilder(), COMMENTS);
            assertThrows(IllegalArgumentException.class, () -> failing.printRecord(new java.util.AbstractList<Object>() {
                @Override
                public Object get(final int index) {
                    throw new IllegalArgumentException("boom");
                }

                @Override
                public int size() {
                    return 1;
                }
            }));
            assertUnlocked(failing);
            assertUnlocked(printer);
        });
    }

    @Test
    void testFailingWriterPropagatesAndReleasesLock() throws IOException {
        final CSVPrinter printer = new CSVPrinter(new FailingWriter(), COMMENTS);
        assertThrows(IOException.class, () -> printer.printComment("x"));
        assertThrows(IOException.class, () -> printer.print("x"));
        assertThrows(IOException.class, printer::println);
        assertThrows(IOException.class, () -> printer.printRecord("x"));
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> assertThrows(IOException.class, () -> printer.print("z")));
    }

    @Test
    void testPrintRecordsResultSet() throws SQLException, IOException {
        try (Connection c = connection(); Statement st = c.createStatement()) {
            final StringBuilder out = new StringBuilder();
            final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
            try (ResultSet rs = st.executeQuery("SELECT * FROM T ORDER BY ID")) {
                printer.printRecords(rs);
            }
            assertEquals("1,a,\"clobtext\",\"AQID\"\r\n2,,\"x\",\"BA==\"\r\n3,c,\"y\",\"BQ==\"\r\n", out.toString());
            assertEquals(3, printer.getRecordCount());
            assertUnlocked(printer);
        }
    }

    @Test
    void testPrintRecordsResultSetWithHeader() throws SQLException, IOException {
        try (Connection c = connection(); Statement st = c.createStatement()) {
            final StringBuilder out = new StringBuilder();
            final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
            try (ResultSet rs = st.executeQuery("SELECT ID, NAME FROM T ORDER BY ID")) {
                printer.printRecords(rs, true);
            }
            assertEquals("ID,NAME\r\n1,a\r\n2,\r\n3,c\r\n", out.toString());
            assertUnlocked(printer);
        }
    }

    @Test
    void testPrintRecordsResultSetWithoutHeader() throws SQLException, IOException {
        try (Connection c = connection(); Statement st = c.createStatement()) {
            final StringBuilder out = new StringBuilder();
            final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
            try (ResultSet rs = st.executeQuery("SELECT ID FROM T ORDER BY ID")) {
                printer.printRecords(rs, false);
            }
            assertEquals("1\r\n2\r\n3\r\n", out.toString());
        }
    }

    @Test
    void testPrintHeadersResultSet() throws SQLException, IOException {
        try (Connection c = connection(); Statement st = c.createStatement()) {
            final StringBuilder out = new StringBuilder();
            final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
            try (ResultSet rs = st.executeQuery("SELECT ID, NAME, NOTE FROM T")) {
                printer.printHeaders(rs);
            }
            assertEquals("ID,NAME,NOTE\r\n", out.toString());
            assertUnlocked(printer);
        }
    }

    @Test
    void testPrintRecordsResultSetMaxRows() throws SQLException, IOException {
        try (Connection c = connection(); Statement st = c.createStatement()) {
            for (int max = 1; max <= 3; max++) {
                final StringBuilder out = new StringBuilder();
                final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT.builder().setMaxRows(max).get());
                try (ResultSet rs = st.executeQuery("SELECT ID FROM T ORDER BY ID")) {
                    printer.printRecords(rs);
                }
                final List<String> expected = new ArrayList<>();
                for (int i = 1; i <= max; i++) {
                    expected.add(i + "\r\n");
                }
                assertEquals(String.join("", expected), out.toString(), "maxRows " + max);
            }
        }
    }

    @Test
    void testPrintRecordsEmptyResultSet() throws SQLException, IOException {
        try (Connection c = connection(); Statement st = c.createStatement()) {
            final StringBuilder out = new StringBuilder();
            final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
            try (ResultSet rs = st.executeQuery("SELECT ID FROM T WHERE ID > 100")) {
                printer.printRecords(rs);
            }
            assertEquals("", out.toString());
            assertEquals(0, printer.getRecordCount());
        }
    }

    @Test
    void testLargeParallelStreamKeepsOrderWithoutLocking() throws IOException {
        final List<Integer> numbers = new ArrayList<>();
        final StringBuilder expected = new StringBuilder();
        for (int i = 0; i < 5000; i++) {
            numbers.add(i);
            expected.append(i).append(i == 4999 ? "\r\n" : ",");
        }
        final StringBuilder out = new StringBuilder();
        final CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
        assertTimeoutPreemptively(Duration.ofSeconds(20), () -> printer.printRecord(numbers.stream().parallel()));
        assertEquals(expected.toString(), out.toString());
    }
}
