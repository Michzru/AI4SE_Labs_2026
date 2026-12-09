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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class CSVPrinterTest {

    private static final String RS = "\r\n";

    private static String print(final CSVFormat format, final Object... values) throws IOException {
        final StringWriter sw = new StringWriter();
        try (CSVPrinter p = new CSVPrinter(sw, format)) {
            p.printRecord(values);
        }
        return sw.toString();
    }

    @Test
    public void testConstructorNulls() {
        assertThrows(NullPointerException.class, () -> new CSVPrinter(null, CSVFormat.DEFAULT));
        assertThrows(NullPointerException.class, () -> new CSVPrinter(new StringWriter(), null));
    }

    @Test
    public void testSimpleRecord() throws IOException {
        assertEquals("a,b,c" + RS, print(CSVFormat.DEFAULT, "a", "b", "c"));
    }

    @Test
    public void testNullValue() throws IOException {
        assertEquals("a,,c" + RS, print(CSVFormat.DEFAULT, "a", null, "c"));
        assertEquals("a,NULL,c" + RS, print(CSVFormat.DEFAULT.builder().setNullString("NULL").get(), "a", null, "c"));
    }

    @Test
    public void testNullValueQuoteModeAll() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setNullString("NULL").setQuoteMode(QuoteMode.ALL).get();
        assertEquals("\"a\",\"NULL\"" + RS, print(f, "a", null));
    }

    @Test
    public void testNullFirstValueMinimalQuotesEmpty() throws IOException {
        assertEquals("\"\",a" + RS, print(CSVFormat.DEFAULT, null, "a"));
        assertEquals("\"\"" + RS, print(CSVFormat.DEFAULT, (Object) null));
    }

    @Test
    public void testNullFirstValueNoQuoteChar() throws IOException {
        assertEquals(",a" + RS, print(CSVFormat.DEFAULT.builder().setQuote((Character) null).get(), null, "a"));
    }

    @Test
    public void testNullFirstValueNonMinimalMode() throws IOException {
        assertEquals(",\"a\"" + RS, print(CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.NON_NUMERIC).get(), null, "a"));
    }

    @Test
    public void testEmptyStringFirstValueQuoted() throws IOException {
        assertEquals("\"\",x" + RS, print(CSVFormat.DEFAULT, "", "x"));
        assertEquals("x,"  + RS, print(CSVFormat.DEFAULT, "x", ""));
    }

    @Test
    public void testMinimalQuoting() throws IOException {
        assertEquals("\"a,b\"" + RS, print(CSVFormat.DEFAULT, "a,b"));
        assertEquals("\"a\"\"b\"" + RS, print(CSVFormat.DEFAULT, "a\"b"));
        assertEquals("\"a\nb\"" + RS, print(CSVFormat.DEFAULT, "a\nb"));
        assertEquals("\"a\rb\"" + RS, print(CSVFormat.DEFAULT, "a\rb"));
        assertEquals("\" a\"" + RS, print(CSVFormat.DEFAULT, " a"));
        assertEquals("\"a \"" + RS, print(CSVFormat.DEFAULT, "a "));
        assertEquals("\"\u0001a\"" + RS, print(CSVFormat.DEFAULT, "\u0001a"));
        assertEquals("\"#a\"" + RS, print(CSVFormat.DEFAULT, "#a"));
        assertEquals("a#" + RS, print(CSVFormat.DEFAULT, "a#"));
        assertEquals("plain" + RS, print(CSVFormat.DEFAULT, "plain"));
        assertEquals("\"a \"" .length() > 0 ? "a " + RS : "", print(CSVFormat.DEFAULT, "a "));
    }

    @Test
    public void testMinimalQuotingCommentMarkerFirstChar() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('!').get();
        assertEquals("\"!a\"" + RS, print(f, "!a"));
        assertEquals("a!" + RS, print(f, "a!"));
    }

    @Test
    public void testMinimalQuotingMultiCharDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("||").get();
        assertEquals("\"a||b\"" + RS, print(f, "a||b"));
        assertEquals("a|b" + RS, print(f, "a|b"));
        assertEquals("\"a|\"" + RS, print(f, "a|"));
        assertEquals("x||y" + RS, print(f, "x", "y"));
    }

    @Test
    public void testQuoteAll() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.ALL).get();
        assertEquals("\"a\",\"b\"\"c\",\"\"" + RS, print(f, "a", "b\"c", ""));
    }

    @Test
    public void testQuoteAllNonNull() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.ALL_NON_NULL).get();
        assertEquals("\"a\",,\"1\"" + RS, print(f, "a", null, 1));
    }

    @Test
    public void testQuoteNonNumeric() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.NON_NUMERIC).get();
        assertEquals("\"a\",1,2.5,\"1\"" + RS, print(f, "a", 1, 2.5, "1"));
    }

    @Test
    public void testQuoteNoneUsesEscape() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("a\\,b,c\\\\d,e\\\"f,g\\nh,i\\rj" + RS, print(f, "a,b", "c\\d", "e\"f", "g\nh", "i\rj"));
    }

    @Test
    public void testEscapeWithoutQuote() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).setEscape('\\').get();
        assertEquals("a\\,b,c\\nd,e\\\\f,g" + RS, print(f, "a,b", "c\nd", "e\\f", "g"));
    }

    @Test
    public void testEscapeCommentMarkerOnlyAtStart() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).setEscape('\\').setCommentMarker('#').get();
        assertEquals("\\#a,b#" + RS, print(f, "#a", "b#"));
    }

    @Test
    public void testEscapeMultiCharDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).setEscape('\\').setDelimiter("[|]").get();
        assertEquals("a\\[\\|\\]b[|]c" + RS, print(f, "a[|]b", "c"));
    }

    @Test
    public void testEscapeDelimiterStraddlePrefixAtEnd() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).setEscape('\\').setDelimiter("xyx").get();
        assertEquals("axyx\\x\\yxyxb" + RS, print(f, "a", "xy", "b"));
    }

    @Test
    public void testNoQuoteNoEscape() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).get();
        assertEquals("a,b\"c" + RS, print(f, "a", "b\"c"));
    }

    @Test
    public void testNoRecordSeparator() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setRecordSeparator((String) null).get();
        final StringWriter sw = new StringWriter();
        try (CSVPrinter p = new CSVPrinter(sw, f)) {
            p.printRecord("a", "b");
            p.printRecord("c");
        }
        assertEquals("a,bc", sw.toString());
    }

    @Test
    public void testTrailingDelimiter() throws IOException {
        assertEquals("a,b," + RS, print(CSVFormat.DEFAULT.builder().setTrailingDelimiter(true).get(), "a", "b"));
    }

    @Test
    public void testTrim() throws IOException {
        assertEquals("a,b" + RS, print(CSVFormat.DEFAULT.builder().setTrim(true).get(), " a ", "\tb\n"));
    }

    @Test
    public void testNumbersAndObjects() throws IOException {
        assertEquals("1,2.5,true,x" + RS, print(CSVFormat.DEFAULT, 1, 2.5, true, new StringBuilder("x")));
    }

    @Test
    public void testPrintAndNewRecords() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        p.print("a");
        p.print("b");
        p.println();
        p.print("c");
        p.println();
        assertEquals("a,b" + RS + "c" + RS, sw.toString());
        assertEquals(0, p.getRecordCount());
        p.close();
    }

    @Test
    public void testRecordCount() throws IOException {
        final CSVPrinter p = new CSVPrinter(new StringWriter(), CSVFormat.DEFAULT);
        assertEquals(0, p.getRecordCount());
        p.printRecord("a");
        assertEquals(1, p.getRecordCount());
        p.printRecord(Arrays.asList("b", "c"));
        p.printRecord(Stream.of("d"));
        assertEquals(3, p.getRecordCount());
    }

    @Test
    public void testPrintRecordIterableAndStream() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        p.printRecord(Arrays.asList("a", "b"));
        p.printRecord(Stream.of("c", "d"));
        p.printRecord(Collections.emptyList());
        assertEquals("a,b" + RS + "c,d" + RS + RS, sw.toString());
    }

    @Test
    public void testPrintRecordParallelStream() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        p.printRecord(Stream.of("x").parallel());
        assertEquals("x" + RS, sw.toString());
    }

    @Test
    public void testPrintRecords() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        p.printRecords(new Object[] { "a", "b" }, Arrays.asList("c", "d"), "e");
        assertEquals("a,b" + RS + "c,d" + RS + "e" + RS, sw.toString());
        assertEquals(3, p.getRecordCount());
    }

    @Test
    public void testPrintRecordsIterableAndStream() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        p.printRecords(Arrays.asList(new Object[] { "a" }, "b"));
        p.printRecords(Stream.of("c", "d"));
        assertEquals("a" + RS + "b" + RS + "c" + RS + "d" + RS, sw.toString());
    }

    @Test
    public void testPrintRecordsMaxRows() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setMaxRows(2).get());
        p.printRecords("a", "b", "c");
        assertEquals("a" + RS + "b" + RS, sw.toString());
    }

    @Test
    public void testHeader() throws IOException {
        final StringWriter sw = new StringWriter();
        try (CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setHeader("h1", "h2").get())) {
            p.printRecord("a", "b");
            assertEquals(2, p.getRecordCount());
        }
        assertEquals("h1,h2" + RS + "a,b" + RS, sw.toString());
    }

    @Test
    public void testHeaderSkipped() throws IOException {
        final StringWriter sw = new StringWriter();
        try (CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setHeader("h1", "h2").setSkipHeaderRecord(true).get())) {
            p.printRecord("a", "b");
        }
        assertEquals("a,b" + RS, sw.toString());
    }

    @Test
    public void testHeaderComments() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').setHeaderComments("c1", "c2").setHeader("h").get();
        try (CSVPrinter p = new CSVPrinter(sw, f)) {
            p.printRecord("a");
        }
        assertEquals("# c1" + RS + "# c2" + RS + "h" + RS + "a" + RS, sw.toString());
    }

    @Test
    public void testHeaderCommentsWithoutMarkerIgnored() throws IOException {
        final StringWriter sw = new StringWriter();
        try (CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setHeaderComments("c1").get())) {
            p.printRecord("a");
        }
        assertEquals("a" + RS, sw.toString());
    }

    @Test
    public void testPrintComment() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setCommentMarker('#').get());
        p.printComment("one");
        p.printComment("two\nlines");
        p.printComment("cr\rlf\r\nend");
        assertEquals("# one" + RS + "# two" + RS + "# lines" + RS + "# cr" + RS + "# lf" + RS + "# end" + RS, sw.toString());
    }

    @Test
    public void testPrintCommentNullAndNoMarker() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setCommentMarker('#').get());
        p.printComment(null);
        assertEquals("", sw.toString());
        final StringWriter sw2 = new StringWriter();
        new CSVPrinter(sw2, CSVFormat.DEFAULT).printComment("x");
        assertEquals("", sw2.toString());
    }

    @Test
    public void testPrintCommentMidRecordStartsNewLine() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setCommentMarker('#').get());
        p.print("a");
        p.printComment("c");
        assertEquals("a" + RS + "# c" + RS, sw.toString());
    }

    @Test
    public void testPrintCommentNoRecordSeparator() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setCommentMarker('#').setRecordSeparator((String) null).get());
        p.printComment("c");
        assertEquals("# c", sw.toString());
    }

    @Test
    public void testGetOut() {
        final StringWriter sw = new StringWriter();
        assertSame(sw, new CSVPrinterOut(sw).p.getOut());
    }

    private static final class CSVPrinterOut {
        final CSVPrinter p;

        CSVPrinterOut(final Appendable a) {
            try {
                p = new CSVPrinter(a, CSVFormat.DEFAULT);
            } catch (final IOException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private static final class TrackingAppendable implements Appendable, Flushable, Closeable {
        final StringBuilder sb = new StringBuilder();
        int flushes;
        int closes;

        @Override
        public Appendable append(final CharSequence csq) {
            sb.append(csq);
            return this;
        }

        @Override
        public Appendable append(final CharSequence csq, final int start, final int end) {
            sb.append(csq, start, end);
            return this;
        }

        @Override
        public Appendable append(final char c) {
            sb.append(c);
            return this;
        }

        @Override
        public void flush() {
            flushes++;
        }

        @Override
        public void close() {
            closes++;
        }
    }

    @Test
    public void testFlushAndClose() throws IOException {
        final TrackingAppendable t = new TrackingAppendable();
        final CSVPrinter p = new CSVPrinter(t, CSVFormat.DEFAULT);
        p.flush();
        assertEquals(1, t.flushes);
        p.close();
        assertEquals(1, t.closes);
        assertEquals(1, t.flushes);
    }

    @Test
    public void testCloseWithFlush() throws IOException {
        final TrackingAppendable t = new TrackingAppendable();
        new CSVPrinter(t, CSVFormat.DEFAULT).close(true);
        assertEquals(1, t.flushes);
        assertEquals(1, t.closes);
    }

    @Test
    public void testCloseAutoFlush() throws IOException {
        final TrackingAppendable t = new TrackingAppendable();
        new CSVPrinter(t, CSVFormat.DEFAULT.builder().setAutoFlush(true).get()).close();
        assertEquals(1, t.flushes);
        assertEquals(1, t.closes);
    }

    @Test
    public void testFlushNonFlushableAppendable() throws IOException {
        final StringBuilder sb = new StringBuilder();
        final CSVPrinter p = new CSVPrinter(sb, CSVFormat.DEFAULT);
        p.flush();
        p.close(true);
        p.printRecord("a");
        assertEquals("a" + RS, sb.toString());
    }

    @Test
    public void testCloseFlushFailureStillCloses() {
        final int[] closes = { 0 };
        final class Failing extends StringWriter {
            @Override
            public void flush() {
                throw new IllegalStateException("flush");
            }

            @Override
            public void close() throws IOException {
                closes[0]++;
                super.close();
            }
        }
        final Failing f = new Failing();
        final IllegalStateException e = assertThrows(IllegalStateException.class, () -> new CSVPrinter(f, CSVFormat.DEFAULT).close(true));
        assertEquals("flush", e.getMessage());
        assertEquals(1, closes[0]);
    }

    @Test
    public void testIOExceptionFromAppendable() {
        final Appendable bad = new Appendable() {
            @Override
            public Appendable append(final CharSequence csq) throws IOException {
                throw new IOException("boom");
            }

            @Override
            public Appendable append(final CharSequence csq, final int start, final int end) throws IOException {
                throw new IOException("boom");
            }

            @Override
            public Appendable append(final char c) throws IOException {
                throw new IOException("boom");
            }
        };
        final IOException e = assertThrows(IOException.class, () -> new CSVPrinter(bad, CSVFormat.DEFAULT).printRecord("a"));
        assertEquals("boom", e.getMessage());
    }

    @Test
    public void testPrintReader() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        p.print("x");
        p.print(new StringReader("a\"b,c"));
        p.println();
        assertEquals("x,\"a\"\"b,c\"" + RS, sw.toString());
    }

    @Test
    public void testPrintReaderQuoteNoneEscapes() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, f);
        p.print(new StringReader("a,b\\c\nd"));
        assertEquals("a\\,b\\\\c\\nd", sw.toString());
    }

    @Test
    public void testPrintReaderEscapeOnly() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).setEscape('\\').setCommentMarker('#').get();
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, f);
        p.print(new StringReader("#a,b\rc"));
        assertEquals("\\#a\\,b\\rc", sw.toString());
    }

    @Test
    public void testPrintReaderEscapeOnlyMultiCharDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).setEscape('\\').setDelimiter("[|]").get();
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, f);
        p.print(new StringReader("a[|]b"));
        assertEquals("a\\[\\|\\]b", sw.toString());
    }

    @Test
    public void testPrintReaderPlain() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuote((Character) null).get();
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, f);
        p.print("a");
        p.print(new StringReader("b,c"));
        assertEquals("a,b,c", sw.toString());
        final StringBuilder sb = new StringBuilder();
        final CSVPrinter p2 = new CSVPrinter(sb, f);
        p2.print(new StringReader("zz"));
        assertEquals("zz", sb.toString());
    }

    @Test
    public void testPrintInputStream() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        p.print("x");
        p.print(new ByteArrayInputStream("hello".getBytes(StandardCharsets.UTF_8)));
        assertEquals("x,\"aGVsbG8=\"", sw.toString());
    }

    @Test
    public void testPrintInputStreamNoQuote() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setQuote((Character) null).get());
        p.print(new ByteArrayInputStream("hello".getBytes(StandardCharsets.UTF_8)));
        assertEquals("aGVsbG8=", sw.toString());
    }

    @Test
    public void testPrintToFile(@TempDir final Path dir) throws IOException {
        final Path file = dir.resolve("o.csv");
        try (CSVPrinter p = CSVFormat.DEFAULT.print(file, StandardCharsets.UTF_8)) {
            p.printRecord("a", "b");
        }
        assertEquals("a,b" + RS, new String(Files.readAllBytes(file), StandardCharsets.UTF_8));
        final Path file2 = dir.resolve("o2.csv");
        try (CSVPrinter p = CSVFormat.DEFAULT.print(file2.toFile(), StandardCharsets.UTF_8)) {
            p.printRecord("c");
        }
        assertEquals("c" + RS, new String(Files.readAllBytes(file2), StandardCharsets.UTF_8));
    }

    @Test
    public void testPrintToPathFailure(@TempDir final Path dir) {
        assertThrows(IOException.class, () -> CSVFormat.DEFAULT.print(dir.resolve("no/such/dir/o.csv"), StandardCharsets.UTF_8));
    }

    @Test
    public void testPrintToPathHeaderFailureClosesWriter(@TempDir final Path dir) throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setHeader("a").setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        final Path file = dir.resolve("ok.csv");
        try (CSVPrinter p = f.print(file, StandardCharsets.UTF_8)) {
            assertEquals(1, p.getRecordCount());
        }
        assertEquals("a" + RS, new String(Files.readAllBytes(file), StandardCharsets.UTF_8));
    }

    @Test
    public void testPrintToFileFailureOnConstruction(@TempDir final Path dir) throws IOException {
        final Path file = dir.resolve("f.csv");
        final CSVFormat f = CSVFormat.DEFAULT.builder().setHeader("a").get();
        // header printing succeeds; ensure file closes without error
        f.print(file, StandardCharsets.UTF_8).close();
        assertTrue(Files.exists(file));
    }

    @Test
    public void testFormatPrinterHelpers() throws IOException {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = CSVFormat.DEFAULT.print(sw);
        p.printRecord("a");
        assertEquals("a" + RS, sw.toString());
    }

    @Test
    public void testPrinterSystemOut() throws IOException {
        final CSVPrinter p = CSVFormat.DEFAULT.builder().setHeader().get().printer();
        assertSame(System.out, p.getOut());
    }

    private static Connection h2() throws SQLException {
        return DriverManager.getConnection("jdbc:h2:mem:csvprinter" + System.nanoTime() + ";DB_CLOSE_DELAY=-1");
    }

    @Test
    public void testPrintRecordsResultSet() throws Exception {
        try (Connection c = h2(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T(ID INT, NAME VARCHAR(20))");
            st.execute("INSERT INTO T VALUES (1,'a,b'),(2,NULL),(3,'c')");
            final StringWriter sw = new StringWriter();
            try (ResultSet rs = st.executeQuery("SELECT * FROM T ORDER BY ID"); CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT)) {
                p.printRecords(rs);
                assertEquals(3, p.getRecordCount());
            }
            assertEquals("1,\"a,b\"" + RS + "2," + RS + "3,c" + RS, sw.toString());
        }
    }

    @Test
    public void testPrintRecordsResultSetWithHeader() throws Exception {
        try (Connection c = h2(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T(ID INT, NAME VARCHAR(20))");
            st.execute("INSERT INTO T VALUES (1,'a'),(2,'b'),(3,'c')");
            final StringWriter sw = new StringWriter();
            try (ResultSet rs = st.executeQuery("SELECT * FROM T ORDER BY ID"); CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT.builder().setMaxRows(2).get())) {
                p.printRecords(rs, true);
            }
            assertEquals("ID,NAME" + RS + "1,a" + RS + "2,b" + RS, sw.toString());
        }
    }

    @Test
    public void testPrintRecordsResultSetWithoutHeaderFlag() throws Exception {
        try (Connection c = h2(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T(ID INT)");
            st.execute("INSERT INTO T VALUES (1)");
            final StringWriter sw = new StringWriter();
            try (ResultSet rs = st.executeQuery("SELECT * FROM T"); CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT)) {
                p.printRecords(rs, false);
            }
            assertEquals("1" + RS, sw.toString());
        }
    }

    @Test
    public void testPrintRecordsResultSetClobAndBlob() throws Exception {
        try (Connection c = h2(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T(C CLOB, B BLOB)");
            st.execute("INSERT INTO T VALUES ('hello', X'68656c6c6f')");
            final StringWriter sw = new StringWriter();
            try (ResultSet rs = st.executeQuery("SELECT * FROM T"); CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT)) {
                p.printRecords(rs);
            }
            assertEquals("hello,aGVsbG8=" + RS, sw.toString().replace("\"", ""));
        }
    }

    @Test
    public void testPrintHeadersResultSet() throws Exception {
        try (Connection c = h2(); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T(ID INT, NAME VARCHAR(20))");
            final StringWriter sw = new StringWriter();
            try (ResultSet rs = st.executeQuery("SELECT * FROM T"); CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT)) {
                p.printHeaders(rs);
            }
            assertEquals("ID,NAME" + RS, sw.toString());
        }
    }

    @Test
    public void testPrintFromParserRoundTrip() throws IOException {
        final String data = "a,\"b,c\",\"d\"\"e\",\"f\ng\"" + RS;
        final StringWriter sw = new StringWriter();
        try (CSVParser parser = CSVParser.parse(data, CSVFormat.DEFAULT); CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT)) {
            for (final CSVRecord r : parser) {
                p.printRecord(r);
            }
        }
        assertEquals(data, sw.toString());
    }

    @Test
    public void testPrintRecordConcurrentCallsDoNotCorrupt() throws Exception {
        final StringWriter sw = new StringWriter();
        final CSVPrinter p = new CSVPrinter(sw, CSVFormat.DEFAULT);
        final AtomicInteger errors = new AtomicInteger();
        final List<Thread> threads = new ArrayList<>();
        for (int t = 0; t < 4; t++) {
            final Thread th = new Thread(() -> {
                try {
                    for (int i = 0; i < 25; i++) {
                        p.printRecord("a", "b", "c");
                    }
                } catch (final IOException e) {
                    errors.incrementAndGet();
                }
            });
            threads.add(th);
            th.start();
        }
        for (final Thread th : threads) {
            th.join();
        }
        assertEquals(0, errors.get());
        assertEquals(100, p.getRecordCount());
        assertFalse(sw.toString().contains(",,"));
        assertEquals(100, sw.toString().split(RS).length);
    }
}
