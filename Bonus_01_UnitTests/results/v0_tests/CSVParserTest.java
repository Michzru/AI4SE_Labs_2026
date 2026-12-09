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

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class CSVParserTest {

    private static List<List<String>> parse(final String input, final CSVFormat format) throws IOException {
        try (CSVParser p = CSVParser.parse(input, format)) {
            final List<List<String>> out = new ArrayList<>();
            for (final CSVRecord r : p) {
                out.add(r.toList());
            }
            return out;
        }
    }

    private static List<String> row(final String... values) {
        return Arrays.asList(values);
    }

    @Test
    public void testSimpleRecords() throws IOException {
        assertEquals(Arrays.asList(row("a", "b", "c"), row("d", "e", "f")), parse("a,b,c\nd,e,f\n", CSVFormat.DEFAULT));
    }

    @Test
    public void testCrLfAndCrSeparators() throws IOException {
        assertEquals(Arrays.asList(row("a", "b"), row("c", "d")), parse("a,b\r\nc,d", CSVFormat.DEFAULT));
        assertEquals(Arrays.asList(row("a", "b"), row("c", "d")), parse("a,b\rc,d", CSVFormat.DEFAULT));
    }

    @Test
    public void testEmptyInput() throws IOException {
        assertTrue(parse("", CSVFormat.DEFAULT).isEmpty());
    }

    @Test
    public void testEmptyFields() throws IOException {
        assertEquals(Collections.singletonList(row("", "", "")), parse(",,\n", CSVFormat.DEFAULT));
        assertEquals(Collections.singletonList(row("a", "")), parse("a,", CSVFormat.DEFAULT));
    }

    @Test
    public void testEmptyLinesIgnoredOrKept() throws IOException {
        assertEquals(Arrays.asList(row("a"), row("b")), parse("a\n\n\nb\n", CSVFormat.DEFAULT));
        assertEquals(Arrays.asList(row("a"), row(""), row("b")), parse("a\n\nb\n", CSVFormat.DEFAULT.builder().setIgnoreEmptyLines(false).get()));
    }

    @Test
    public void testQuotedFieldsWithEmbeddedNewlineDelimiterAndQuote() throws IOException {
        assertEquals(Collections.singletonList(row("a\nb", "c,d", "e\"f")), parse("\"a\nb\",\"c,d\",\"e\"\"f\"\n", CSVFormat.DEFAULT));
    }

    @Test
    public void testTrimAndIgnoreSurroundingSpaces() throws IOException {
        assertEquals(Collections.singletonList(row(" a ", "b ")), parse(" a ,b \n", CSVFormat.DEFAULT));
        assertEquals(Collections.singletonList(row("a", "b")), parse(" a ,b \n", CSVFormat.DEFAULT.builder().setTrim(true).get()));
        assertEquals(Collections.singletonList(row("a", "b")), parse(" a ,b \n", CSVFormat.DEFAULT.builder().setIgnoreSurroundingSpaces(true).get()));
    }

    @Test
    public void testTrailingDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setTrailingDelimiter(true).get();
        assertEquals(Arrays.asList(row("a", "b"), row("c", "d")), parse("a,b,\nc,d,\n", f));
        assertEquals(Collections.singletonList(row("a", "b")), parse("a,b,", f));
        assertEquals(Collections.singletonList(row("a", "")), parse("a,\"\"\n", f));
    }

    @Test
    public void testTrailingDelimiterDisabledKeepsEmpty() throws IOException {
        assertEquals(Collections.singletonList(row("a", "b", "")), parse("a,b,\n", CSVFormat.DEFAULT));
    }

    @Test
    public void testMultiCharDelimiter() throws IOException {
        assertEquals(Collections.singletonList(row("a", "b|c", "d")), parse("a||b|c||d", CSVFormat.DEFAULT.builder().setDelimiter("||").get()));
    }

    @Test
    public void testHeaderFromFirstRecord() throws IOException {
        try (CSVParser p = CSVParser.parse("a,b\n1,2\n3,4\n", CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get())) {
            assertEquals(Arrays.asList("a", "b"), p.getHeaderNames());
            final List<CSVRecord> recs = p.getRecords();
            assertEquals(2, recs.size());
            assertEquals("1", recs.get(0).get("a"));
            assertEquals("4", recs.get(1).get("b"));
            assertEquals(2, p.getRecordNumber());
        }
    }

    @Test
    public void testHeaderFromFirstRecordNotSkippedIsStillConsumed() throws IOException {
        try (CSVParser p = CSVParser.parse("a,b\n1,2\n", CSVFormat.DEFAULT.builder().setHeader().get())) {
            assertEquals(1, p.getRecords().size());
        }
    }

    @Test
    public void testExplicitHeader() throws IOException {
        try (CSVParser p = CSVParser.parse("1,2\n", CSVFormat.DEFAULT.builder().setHeader("x", "y").get())) {
            assertEquals(Arrays.asList("x", "y"), p.getHeaderNames());
            final Map<String, Integer> map = p.getHeaderMap();
            assertEquals(Integer.valueOf(0), map.get("x"));
            assertEquals(Integer.valueOf(1), map.get("y"));
            assertEquals(2, p.getHeaderCount());
            assertEquals("2", p.iterator().next().get("y"));
        }
    }

    @Test
    public void testExplicitHeaderSkipRecord() throws IOException {
        try (CSVParser p = CSVParser.parse("skipme,x\n1,2\n", CSVFormat.DEFAULT.builder().setHeader("a", "b").setSkipHeaderRecord(true).get())) {
            final List<CSVRecord> recs = p.getRecords();
            assertEquals(1, recs.size());
            assertEquals("1", recs.get(0).get("a"));
        }
    }

    @Test
    public void testSkipHeaderRecordOnEmptyInput() throws IOException {
        try (CSVParser p = CSVParser.parse("", CSVFormat.DEFAULT.builder().setHeader("a").setSkipHeaderRecord(true).get())) {
            assertTrue(p.getRecords().isEmpty());
        }
    }

    @Test
    public void testHeaderFromEmptyInput() throws IOException {
        try (CSVParser p = CSVParser.parse("", CSVFormat.DEFAULT.builder().setHeader().get())) {
            assertTrue(p.getHeaderNames().isEmpty());
            assertEquals(0, p.getHeaderCount());
            assertNotNull(p.getHeaderMap());
            assertTrue(p.getHeaderMap().isEmpty());
        }
    }

    @Test
    public void testNoHeaderMapIsNull() throws IOException {
        try (CSVParser p = CSVParser.parse("a", CSVFormat.DEFAULT)) {
            assertNull(p.getHeaderMap());
            assertNull(p.getHeaderMapRaw());
            assertTrue(p.getHeaderNames().isEmpty());
            assertEquals(0, p.getHeaderCount());
        }
    }

    @Test
    public void testHeaderMapIsCopy() throws IOException {
        try (CSVParser p = CSVParser.parse("1", CSVFormat.DEFAULT.builder().setHeader("a").get())) {
            final Map<String, Integer> m = p.getHeaderMap();
            m.put("zzz", 9);
            assertFalse(p.getHeaderMap().containsKey("zzz"));
            assertEquals(1, p.getHeaderMapRaw().size());
        }
    }

    @Test
    public void testHeaderNamesUnmodifiable() throws IOException {
        try (CSVParser p = CSVParser.parse("1", CSVFormat.DEFAULT.builder().setHeader("a").get())) {
            final List<String> names = p.getHeaderNames();
            assertThrows(UnsupportedOperationException.class, () -> names.add("b"));
        }
    }

    @Test
    public void testIgnoreHeaderCase() throws IOException {
        try (CSVParser p = CSVParser.parse("1,2\n", CSVFormat.DEFAULT.builder().setHeader("Aa", "Bb").setIgnoreHeaderCase(true).get())) {
            final CSVRecord r = p.iterator().next();
            assertEquals("1", r.get("aA"));
            assertEquals("2", r.get("BB"));
            assertTrue(p.getHeaderMap().containsKey("AA"));
        }
    }

    @Test
    public void testCaseSensitiveHeaderByDefault() throws IOException {
        try (CSVParser p = CSVParser.parse("1\n", CSVFormat.DEFAULT.builder().setHeader("Aa").get())) {
            final CSVRecord r = p.iterator().next();
            assertThrows(IllegalArgumentException.class, () -> r.get("aa"));
        }
    }

    @Test
    public void testMissingHeaderNameThrows() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CSVParser.parse("a,,c\n1,2,3\n", CSVFormat.DEFAULT.builder().setHeader().get()));
        assertEquals("A header name is missing in [a, , c]", e.getMessage());
    }

    @Test
    public void testBlankHeaderNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a, ,c\n", CSVFormat.DEFAULT.builder().setHeader().get()));
    }

    @Test
    public void testAllowMissingColumnNames() throws IOException {
        try (CSVParser p = CSVParser.parse("a,,c\n1,2,3\n", CSVFormat.DEFAULT.builder().setHeader().setAllowMissingColumnNames(true).get())) {
            assertEquals(3, p.getHeaderCount());
            assertEquals(Arrays.asList("a", "", "c"), p.getHeaderNames());
        }
    }

    @Test
    public void testNullHeaderNameSkipped() throws IOException {
        try (CSVParser p = CSVParser.parse("1,2\n", CSVFormat.DEFAULT.builder().setHeader("a", null).setAllowMissingColumnNames(true).get())) {
            assertEquals(2, p.getHeaderCount());
            assertEquals(Collections.singletonList("a"), p.getHeaderNames());
        }
    }

    @Test
    public void testDuplicateHeaderDisallowed() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CSVParser.parse("a,a\n1,2\n", CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get()));
        assertTrue(e.getMessage().startsWith("The header contains a duplicate name: \"a\" in [a, a]."), e.getMessage());
    }

    @Test
    public void testDuplicateHeaderAllowAll() throws IOException {
        try (CSVParser p = CSVParser.parse("a,a\n1,2\n", CSVFormat.DEFAULT.builder().setHeader().get())) {
            final CSVRecord r = p.iterator().next();
            assertEquals("2", r.get("a"));
            assertEquals(Arrays.asList("a", "a"), p.getHeaderNames());
        }
    }

    @Test
    public void testDuplicateHeaderAllowEmpty() throws IOException {
        final CSVFormat ok = CSVFormat.DEFAULT.builder().setHeader().setAllowMissingColumnNames(true)
                .setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).get();
        try (CSVParser p = CSVParser.parse("a,,\n1,2,3\n", ok)) {
            assertEquals(3, p.getHeaderCount());
        }
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,a\n", ok));
    }

    @Test
    public void testDuplicateEmptyHeaderDisallowed() {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setHeader().setAllowMissingColumnNames(true).setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,,\n", f));
    }

    @Test
    public void testNullString() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setNullString("NULL").get();
        final List<List<String>> res = parse("a,NULL,\"NULL\",\n", f);
        assertEquals(1, res.size());
        // quoted nullString is also null unless a strict quote mode is used
        assertEquals(Arrays.asList("a", null, null, ""), res.get(0));
    }

    @Test
    public void testNullStringEscaped() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setNullString("N").setEscape('\\').get();
        assertEquals(Collections.singletonList(Arrays.asList(null, "\\N")), parse("N,\\N\n", f));
        final CSVFormat g = CSVFormat.DEFAULT.builder().setNullString("\\").setEscape('\\').get();
        // escaped value equal to nullString is kept
        assertEquals(Collections.singletonList(Arrays.asList("\\")), parse("\\\\\n", g));
    }

    @Test
    public void testQuoteModeAllNonNull() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.ALL_NON_NULL).get();
        // empty unquoted -> null; quoted empty -> ""
        assertEquals(Collections.singletonList(Arrays.asList(null, "", "x")), parse(",\"\",x\n", f));
    }

    @Test
    public void testQuoteModeAllNonNullWithNullString() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.ALL_NON_NULL).setNullString("N").get();
        assertEquals(Collections.singletonList(Arrays.asList(null, "N", "")), parse("N,\"N\",\n", f));
    }

    @Test
    public void testQuoteModeNonNumeric() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.NON_NUMERIC).get();
        assertEquals(Collections.singletonList(Arrays.asList(null, "", "1")), parse(",\"\",1\n", f));
    }

    @Test
    public void testQuoteModeMinimalEmptyStaysEmpty() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.MINIMAL).get();
        assertEquals(Collections.singletonList(row("", "x")), parse(",x\n", f));
    }

    @Test
    public void testComments() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        try (CSVParser p = CSVParser.parse("# first\n# second\na,b\n# trailer\n", f)) {
            final List<CSVRecord> recs = p.getRecords();
            assertEquals(1, recs.size());
            assertEquals("first\nsecond", recs.get(0).getComment());
            assertTrue(recs.get(0).hasComment());
            assertEquals("trailer", p.getTrailerComment());
            assertTrue(p.hasTrailerComment());
            assertNull(p.getHeaderComment());
            assertFalse(p.hasHeaderComment());
        }
    }

    @Test
    public void testNoTrailerComment() throws IOException {
        try (CSVParser p = CSVParser.parse("a\n", CSVFormat.DEFAULT.builder().setCommentMarker('#').get())) {
            p.getRecords();
            assertNull(p.getTrailerComment());
            assertFalse(p.hasTrailerComment());
        }
    }

    @Test
    public void testHeaderComment() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').setHeader().setSkipHeaderRecord(true).get();
        try (CSVParser p = CSVParser.parse("# hc\nh1,h2\n1,2\n", f)) {
            assertEquals("hc", p.getHeaderComment());
            assertTrue(p.hasHeaderComment());
        }
    }

    @Test
    public void testHeaderCommentWithExplicitHeaderAndSkip() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').setHeader("a", "b").setSkipHeaderRecord(true).get();
        try (CSVParser p = CSVParser.parse("# hc\nx,y\n1,2\n", f)) {
            assertEquals("hc", p.getHeaderComment());
        }
    }

    @Test
    public void testRecordNumberAndLine() throws IOException {
        try (CSVParser p = CSVParser.parse("a\nb\nc\n", CSVFormat.DEFAULT)) {
            assertEquals(0, p.getRecordNumber());
            assertEquals(0, p.getCurrentLineNumber());
            final Iterator<CSVRecord> it = p.iterator();
            assertEquals(1, it.next().getRecordNumber());
            assertEquals(1, p.getRecordNumber());
            assertEquals(1, p.getCurrentLineNumber());
            assertEquals(2, it.next().getRecordNumber());
            assertEquals(3, it.next().getRecordNumber());
            assertEquals(3, p.getRecordNumber());
            assertEquals(3, p.getCurrentLineNumber());
        }
    }

    @Test
    public void testFirstEndOfLine() throws IOException {
        try (CSVParser p = CSVParser.parse("a\r\nb\n", CSVFormat.DEFAULT)) {
            assertNull(p.getFirstEndOfLine());
            p.getRecords();
            assertEquals("\r\n", p.getFirstEndOfLine());
        }
        try (CSVParser p = CSVParser.parse("a\nb\r\n", CSVFormat.DEFAULT)) {
            p.getRecords();
            assertEquals("\n", p.getFirstEndOfLine());
        }
    }

    @Test
    public void testCharacterPositions() throws IOException {
        try (CSVParser p = CSVParser.parse("ab,c\nde\n", CSVFormat.DEFAULT)) {
            final List<CSVRecord> recs = p.getRecords();
            assertEquals(0, recs.get(0).getCharacterPosition());
            assertEquals(5, recs.get(1).getCharacterPosition());
        }
    }

    @Test
    public void testBuilderOffsetsAndRecordNumber() throws IOException {
        try (CSVParser p = CSVParser.builder().setReader(new StringReader("a\nb\n")).setFormat(CSVFormat.DEFAULT).setCharacterOffset(100)
                .setRecordNumber(10).get()) {
            final List<CSVRecord> recs = p.getRecords();
            assertEquals(10, recs.get(0).getRecordNumber());
            assertEquals(11, recs.get(1).getRecordNumber());
            assertEquals(100, recs.get(0).getCharacterPosition());
            assertEquals(102, recs.get(1).getCharacterPosition());
            assertEquals(100, recs.get(0).getBytePosition());
        }
    }

    @Test
    public void testBuilderByteOffsetAndTrackBytes() throws IOException {
        try (CSVParser p = CSVParser.builder().setReader(new StringReader("aé\nb\n")).setFormat(CSVFormat.DEFAULT).setCharset(StandardCharsets.UTF_8)
                .setTrackBytes(true).setByteOffset(1000).setCharacterOffset(7).get()) {
            final List<CSVRecord> recs = p.getRecords();
            assertEquals(1000, recs.get(0).getBytePosition());
            assertEquals(7, recs.get(0).getCharacterPosition());
            assertEquals(1004, recs.get(1).getBytePosition());
            assertEquals(10, recs.get(1).getCharacterPosition());
        }
    }

    @Test
    public void testBuilderByteOffsetDefaultsToCharacterOffset() throws IOException {
        try (CSVParser p = CSVParser.builder().setReader(new StringReader("a\nb\n")).setCharacterOffset(5).get()) {
            assertEquals(5, p.getRecords().get(0).getBytePosition());
        }
    }

    @Test
    public void testBuilderDefaultFormat() throws IOException {
        try (CSVParser p = CSVParser.builder().setReader(new StringReader("a,b\n\nc\n")).get()) {
            assertEquals(2, p.getRecords().size());
        }
    }

    @Test
    public void testBuilderSetFormatNullGivesDefault() throws IOException {
        try (CSVParser p = CSVParser.builder().setReader(new StringReader("a,b\n")).setFormat(null).get()) {
            assertEquals(row("a", "b"), p.getRecords().get(0).toList());
        }
    }

    @Test
    @SuppressWarnings("deprecation")
    public void testDeprecatedConstructors() throws IOException {
        try (CSVParser p = new CSVParser(new StringReader("a\nb\n"), CSVFormat.DEFAULT)) {
            assertEquals(2, p.getRecords().size());
        }
        try (CSVParser p = new CSVParser(new StringReader("a\nb\n"), CSVFormat.DEFAULT, 50, 5)) {
            final List<CSVRecord> recs = p.getRecords();
            assertEquals(5, recs.get(0).getRecordNumber());
            assertEquals(50, recs.get(0).getCharacterPosition());
        }
        assertThrows(NullPointerException.class, () -> new CSVParser(new StringReader("a"), null));
    }

    @Test
    public void testParseStringNull() {
        assertThrows(NullPointerException.class, () -> CSVParser.parse((String) null, CSVFormat.DEFAULT));
    }

    @Test
    public void testParseFileNull() {
        assertThrows(NullPointerException.class, () -> CSVParser.parse((File) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT));
        assertThrows(NullPointerException.class, () -> CSVParser.parse((Path) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT));
        assertThrows(NullPointerException.class, () -> CSVParser.parse((URL) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT));
    }

    @Test
    public void testParseInputStream() throws IOException {
        final InputStream in = new ByteArrayInputStream("a,é\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser p = CSVParser.parse(in, StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(row("a", "é"), p.getRecords().get(0).toList());
        }
    }

    @Test
    public void testParseFileAndPath(@TempDir final Path dir) throws IOException {
        final Path file = dir.resolve("t.csv");
        Files.write(file, "x,y\n1,2\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser p = CSVParser.parse(file, StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(2, p.getRecords().size());
        }
        try (CSVParser p = CSVParser.parse(file.toFile(), StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(row("1", "2"), p.getRecords().get(1).toList());
        }
        try (CSVParser p = CSVParser.parse(file.toUri().toURL(), StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(row("x", "y"), p.getRecords().get(0).toList());
        }
    }

    @Test
    public void testParsePathMissingFile(@TempDir final Path dir) {
        assertThrows(IOException.class, () -> CSVParser.parse(dir.resolve("none.csv"), StandardCharsets.UTF_8, CSVFormat.DEFAULT));
    }

    @Test
    public void testParseFileClosesStreamOnConstructionFailure(@TempDir final Path dir) throws IOException {
        final Path file = dir.resolve("t.csv");
        Files.write(file, "a,a\n".getBytes(StandardCharsets.UTF_8));
        final CSVFormat f = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse(file, StandardCharsets.UTF_8, f));
        // file can be deleted afterwards (stream closed)
        Files.delete(file);
        assertFalse(Files.exists(file));
    }

    @Test
    public void testBuilderFromFileClosesReaderOnFailure(@TempDir final Path dir) throws IOException {
        final Path file = dir.resolve("t.csv");
        Files.write(file, "a,a\n".getBytes(StandardCharsets.UTF_8));
        final CSVFormat f = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.builder().setPath(file).setCharset(StandardCharsets.UTF_8).setFormat(f).get());
        assertThrows(IllegalArgumentException.class, () -> CSVParser.builder().setFile(file.toFile()).setCharset(StandardCharsets.UTF_8).setFormat(f).get());
        assertThrows(IllegalArgumentException.class, () -> CSVParser.builder().setURI(file.toUri()).setCharset(StandardCharsets.UTF_8).setFormat(f).get());
    }

    @Test
    public void testBuilderFromPathParses(@TempDir final Path dir) throws IOException {
        final Path file = dir.resolve("t.csv");
        Files.write(file, "a,b\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser p = CSVParser.builder().setPath(file).setCharset(StandardCharsets.UTF_8).get()) {
            assertEquals(row("a", "b"), p.getRecords().get(0).toList());
        }
    }

    @Test
    public void testReaderNotClosedOnFailureWhenNotOwned() throws IOException {
        final boolean[] closed = { false };
        final Reader r = new StringReader("a,a\n") {
            @Override
            public void close() {
                closed[0] = true;
                super.close();
            }
        };
        final CSVFormat f = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse(r, f));
        assertFalse(closed[0]);
    }

    @Test
    public void testCloseAndIsClosed() throws IOException {
        final CSVParser p = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT);
        assertFalse(p.isClosed());
        final Iterator<CSVRecord> it = p.iterator();
        assertTrue(it.hasNext());
        p.close();
        assertTrue(p.isClosed());
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    public void testNextClosedMessage() throws IOException {
        final CSVParser p = CSVParser.parse("a\n", CSVFormat.DEFAULT);
        final Iterator<CSVRecord> it = p.iterator();
        p.close();
        final NoSuchElementException e = assertThrows(NoSuchElementException.class, it::next);
        assertEquals("CSVParser has been closed", e.getMessage());
    }

    @Test
    public void testIteratorSemantics() throws IOException {
        try (CSVParser p = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT)) {
            final Iterator<CSVRecord> it = p.iterator();
            assertSame(it, p.iterator());
            assertTrue(it.hasNext());
            assertTrue(it.hasNext());
            assertEquals("a", it.next().get(0));
            assertEquals("b", it.next().get(0));
            assertFalse(it.hasNext());
            final NoSuchElementException e = assertThrows(NoSuchElementException.class, it::next);
            assertEquals("No more CSV records available", e.getMessage());
            assertThrows(UnsupportedOperationException.class, it::remove);
        }
    }

    @Test
    public void testNextWithoutHasNext() throws IOException {
        try (CSVParser p = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT)) {
            final Iterator<CSVRecord> it = p.iterator();
            assertEquals("a", it.next().get(0));
            assertEquals("b", it.next().get(0));
        }
    }

    @Test
    public void testMaxRows() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setMaxRows(2).get();
        assertEquals(Arrays.asList(row("a"), row("b")), parse("a\nb\nc\nd\n", f));
        assertEquals(3, parse("a\nb\nc\n", CSVFormat.DEFAULT.builder().setMaxRows(3).get()).size());
        assertEquals(4, parse("a\nb\nc\nd\n", CSVFormat.DEFAULT.builder().setMaxRows(0).get()).size());
    }

    @Test
    public void testStreamAndGetRecords() throws IOException {
        try (CSVParser p = CSVParser.parse("a\nb\nc\n", CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList("a", "b", "c"), p.stream().map(r -> r.get(0)).collect(Collectors.toList()));
        }
        try (CSVParser p = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT)) {
            assertEquals(2, p.getRecords().size());
            assertTrue(p.getRecords().isEmpty());
        }
    }

    @Test
    public void testIteratorWrapsIOException() throws IOException {
        final CSVParser p = CSVParser.parse("\"abc", CSVFormat.DEFAULT);
        final Iterator<CSVRecord> it = p.iterator();
        assertThrows(UncheckedIOException.class, it::hasNext);
    }

    @Test
    public void testNextRecordThrowsCsvException() throws IOException {
        final CSVParser p = CSVParser.parse("\"abc", CSVFormat.DEFAULT);
        assertThrows(CSVException.class, p::nextRecord);
    }

    @Test
    public void testExcelFormat() throws IOException {
        assertEquals(Arrays.asList(row("a", "b"), row(""), row("c", "dx")), parse("a,b\n\nc,\"d\"x", CSVFormat.EXCEL));
    }

    @Test
    public void testMysqlFormat() throws IOException {
        final List<List<String>> res = parse("a\tb\\tc\t\\N\n", CSVFormat.MYSQL);
        assertEquals(Collections.singletonList(Arrays.asList("a", "b\tc", null)), res);
    }

    @Test
    public void testTdf() throws IOException {
        assertEquals(Collections.singletonList(row("a", "b", "c")), parse("a\t b \tc\n", CSVFormat.TDF));
    }

    @Test
    public void testEscapeFormat() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').get();
        assertEquals(Collections.singletonList(row("a,b", "c\nd")), parse("a\\,b,c\\nd\n", f));
    }

    @Test
    public void testFormatParseConvenience() throws IOException {
        try (CSVParser p = CSVFormat.DEFAULT.parse(new StringReader("a,b"))) {
            assertArrayEquals(new String[] { "a", "b" }, p.getRecords().get(0).values());
        }
    }

    @Test
    public void testInvalidTrailingCharsAfterQuote() {
        final UncheckedIOException e = assertThrows(UncheckedIOException.class, () -> parse("\"a\"b,c\n", CSVFormat.DEFAULT));
        assertTrue(e.getCause() instanceof CSVException);
    }

    @Test
    public void testCommentOnlyInput() throws IOException {
        try (CSVParser p = CSVParser.parse("# only", CSVFormat.DEFAULT.builder().setCommentMarker('#').get())) {
            assertTrue(p.getRecords().isEmpty());
            assertEquals("only", p.getTrailerComment());
        }
    }

    @Test
    public void testLastRecordWithoutNewline() throws IOException {
        assertEquals(Arrays.asList(row("a", "b"), row("c", "d")), parse("a,b\nc,d", CSVFormat.DEFAULT));
        assertEquals(Collections.singletonList(row("a", "b")), parse("a,\"b\"", CSVFormat.DEFAULT));
    }

    @Test
    public void testHeaderLessRecordNotConsistentCheck() throws IOException {
        try (CSVParser p = CSVParser.parse("a,b\n1\n", CSVFormat.DEFAULT.builder().setHeader().get())) {
            assertFalse(p.iterator().next().isConsistent());
        }
    }
}
