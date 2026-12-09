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
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests {@link CSVParser}.
 */
class CSVParserTest {

    /** Stream that records close(). */
    private static final class RecordingStream extends ByteArrayInputStream {
        private int closeCount;

        RecordingStream(final String s) {
            super(s.getBytes(StandardCharsets.UTF_8));
        }

        @Override
        public void close() throws IOException {
            closeCount++;
            super.close();
        }
    }

    /** Reader that records close(). */
    private static final class RecordingReader extends StringReader {
        private int closeCount;

        RecordingReader(final String s) {
            super(s);
        }

        @Override
        public void close() {
            closeCount++;
            super.close();
        }
    }

    private static List<List<String>> values(final CSVParser parser) {
        return parser.getRecords().stream().map(CSVRecord::toList).collect(Collectors.toList());
    }

    private static List<List<String>> parse(final CSVFormat format, final String input) throws IOException {
        try (CSVParser parser = CSVParser.parse(input, format)) {
            return values(parser);
        }
    }

    private static List<String> row(final String... values) {
        return Arrays.asList(values);
    }

    @Test
    void testBasicRecords() throws IOException {
        assertEquals(Arrays.asList(row("a", "b"), row("c", "d")), parse(CSVFormat.DEFAULT, "a,b\r\nc,d\r\n"));
        assertEquals(Arrays.asList(row("a", "b"), row("c", "d")), parse(CSVFormat.DEFAULT, "a,b\nc,d"));
        assertEquals(Arrays.asList(row("a", "b"), row("c")), parse(CSVFormat.DEFAULT, "a,b\rc"));
        assertTrue(parse(CSVFormat.DEFAULT, "").isEmpty());
        assertTrue(parse(CSVFormat.DEFAULT, "\n\n").isEmpty());
    }

    @Test
    void testQuotedValues() throws IOException {
        assertEquals(Arrays.asList(row("a,b", "c\"d", "e\nf")), parse(CSVFormat.DEFAULT, "\"a,b\",\"c\"\"d\",\"e\nf\"\n"));
    }

    @Test
    void testEmptyLinesKept() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setIgnoreEmptyLines(false).get();
        assertEquals(Arrays.asList(row("a"), row(""), row("b")), parse(format, "a\n\nb\n"));
    }

    @Test
    void testRecordNumbersAndLineNumber() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\nb\nc\n", CSVFormat.DEFAULT)) {
            assertEquals(0, parser.getRecordNumber());
            final Iterator<CSVRecord> it = parser.iterator();
            assertEquals(1, it.next().getRecordNumber());
            assertEquals(1, parser.getRecordNumber());
            assertEquals(1, parser.getCurrentLineNumber());
            assertEquals(2, it.next().getRecordNumber());
            assertEquals(2, parser.getRecordNumber());
            assertEquals(2, parser.getCurrentLineNumber());
        }
    }

    @Test
    void testFirstEndOfLine() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\r\nb\n", CSVFormat.DEFAULT)) {
            assertNull(parser.getFirstEndOfLine());
            parser.getRecords();
            assertEquals("\r\n", parser.getFirstEndOfLine());
        }
        try (CSVParser parser = CSVParser.parse("a\nb\r\n", CSVFormat.DEFAULT)) {
            parser.getRecords();
            assertEquals("\n", parser.getFirstEndOfLine());
        }
    }

    @Test
    void testParseNullArguments() {
        assertEquals("string", assertThrows(NullPointerException.class, () -> CSVParser.parse((String) null, CSVFormat.DEFAULT)).getMessage());
        assertEquals("file", assertThrows(NullPointerException.class, () -> CSVParser.parse((File) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT)).getMessage());
        assertEquals("path", assertThrows(NullPointerException.class, () -> CSVParser.parse((Path) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT)).getMessage());
        assertEquals("url", assertThrows(NullPointerException.class, () -> CSVParser.parse((URL) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT)).getMessage());
    }

    @Test
    void testParseFileAndPath(@TempDir final Path dir) throws IOException {
        final Path path = dir.resolve("data.csv");
        Files.write(path, "a,é\nc,d\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser parser = CSVParser.parse(path.toFile(), StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList(row("a", "é"), row("c", "d")), values(parser));
        }
        try (CSVParser parser = CSVParser.parse(path, StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList(row("a", "é"), row("c", "d")), values(parser));
        }
        try (CSVParser parser = CSVParser.parse(path, StandardCharsets.ISO_8859_1, CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList(row("a", "Ã©"), row("c", "d")), values(parser));
        }
    }

    @Test
    void testParseMissingFile(@TempDir final Path dir) {
        assertThrows(NoSuchFileException.class, () -> CSVParser.parse(dir.resolve("missing.csv"), StandardCharsets.UTF_8, CSVFormat.DEFAULT));
    }

    @Test
    void testParseUrl(@TempDir final Path dir) throws IOException {
        final Path path = dir.resolve("u.csv");
        Files.write(path, "x,y\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser parser = CSVParser.parse(path.toUri().toURL(), StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList(row("x", "y")), values(parser));
        }
    }

    @Test
    void testParseInputStream() throws IOException {
        final InputStream in = new ByteArrayInputStream("a,é\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser parser = CSVParser.parse(in, StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList(row("a", "é")), values(parser));
        }
    }

    @Test
    void testParseUrlClosesStreamWhenParserCreationFails() throws IOException {
        final RecordingStream stream = new RecordingStream("a,a\n");
        final URLStreamHandler handler = new URLStreamHandler() {
            @Override
            protected URLConnection openConnection(final URL u) {
                return new URLConnection(u) {
                    @Override
                    public void connect() {
                        // nothing
                    }

                    @Override
                    public InputStream getInputStream() {
                        return stream;
                    }
                };
            }
        };
        final URL url = new URL(null, "test://host/data.csv", handler);
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse(url, StandardCharsets.UTF_8, format));
        assertEquals(1, stream.closeCount);
    }

    @Test
    void testParseUrlDoesNotCloseStreamOnSuccess() throws IOException {
        final RecordingStream stream = new RecordingStream("a,b\n");
        final URLStreamHandler handler = new URLStreamHandler() {
            @Override
            protected URLConnection openConnection(final URL u) {
                return new URLConnection(u) {
                    @Override
                    public void connect() {
                        // nothing
                    }

                    @Override
                    public InputStream getInputStream() {
                        return stream;
                    }
                };
            }
        };
        try (CSVParser parser = CSVParser.parse(new URL(null, "test://host/data.csv", handler), StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(0, stream.closeCount);
            assertEquals(Arrays.asList(row("a", "b")), values(parser));
        }
    }

    @Test
    void testParseReader() throws IOException {
        try (CSVParser parser = CSVParser.parse(new StringReader("a;b\n"), CSVFormat.DEFAULT.builder().setDelimiter(';').get())) {
            assertEquals(Arrays.asList(row("a", "b")), values(parser));
        }
        try (CSVParser parser = CSVFormat.DEFAULT.parse(new StringReader("a,b\n"))) {
            assertEquals(Arrays.asList(row("a", "b")), values(parser));
        }
    }

    @Test
    void testBuilderDefaultsToDefaultFormat() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("a;b,c\n")).get()) {
            assertEquals(Arrays.asList(row("a;b", "c")), values(parser));
        }
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("a;b,c\n")).setFormat(null).get()) {
            assertEquals(Arrays.asList(row("a;b", "c")), values(parser));
        }
    }

    @Test
    void testBuilderWithoutSourceFails() {
        assertThrows(IllegalStateException.class, () -> CSVParser.builder().get());
    }

    @Test
    void testBuilderRecordNumberAndOffsets() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("a,b\nc,d\n")).setRecordNumber(5).setCharacterOffset(100).get()) {
            final List<CSVRecord> records = parser.getRecords();
            assertEquals(5, records.get(0).getRecordNumber());
            assertEquals(6, records.get(1).getRecordNumber());
            assertEquals(100, records.get(0).getCharacterPosition());
            assertEquals(104, records.get(1).getCharacterPosition());
            assertEquals(100, records.get(0).getBytePosition());
            assertEquals(6, parser.getRecordNumber());
        }
    }

    @Test
    void testBuilderByteOffsetOverridesCharacterOffset() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("a,b\nc,d\n")).setCharacterOffset(10).setByteOffset(20)
                .setCharset(StandardCharsets.UTF_8).setTrackBytes(true).get()) {
            final List<CSVRecord> records = parser.getRecords();
            assertEquals(10, records.get(0).getCharacterPosition());
            assertEquals(20, records.get(0).getBytePosition());
            assertEquals(14, records.get(1).getCharacterPosition());
            assertEquals(24, records.get(1).getBytePosition());
        }
    }

    @Test
    void testBuilderByteOffsetZeroIsHonoured() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("a\n")).setCharacterOffset(10).setByteOffset(0).get()) {
            assertEquals(0, parser.getRecords().get(0).getBytePosition());
        }
    }

    @Test
    void testBuilderTrackBytesRequiresFlag() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("é\nb\n")).setCharset(StandardCharsets.UTF_8).get()) {
            final List<CSVRecord> records = parser.getRecords();
            assertEquals(0, records.get(1).getBytePosition());
            assertEquals(2, records.get(1).getCharacterPosition());
        }
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("é\nb\n")).setCharset(StandardCharsets.UTF_8).setTrackBytes(true)
                .get()) {
            assertEquals(3, parser.getRecords().get(1).getBytePosition());
        }
    }

    @Test
    void testBuilderFromFilePathAndUri(@TempDir final Path dir) throws IOException {
        final Path path = dir.resolve("b.csv");
        Files.write(path, "a,b\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser parser = CSVParser.builder().setFile(path.toFile()).setCharset(StandardCharsets.UTF_8).get()) {
            assertEquals(Arrays.asList(row("a", "b")), values(parser));
        }
        try (CSVParser parser = CSVParser.builder().setPath(path).setCharset(StandardCharsets.UTF_8).get()) {
            assertEquals(Arrays.asList(row("a", "b")), values(parser));
        }
        try (CSVParser parser = CSVParser.builder().setURI(path.toUri()).setCharset(StandardCharsets.UTF_8).get()) {
            assertEquals(Arrays.asList(row("a", "b")), values(parser));
        }
    }

    @Test
    void testBuilderOwnedSourceFailureStillThrows(@TempDir final Path dir) throws IOException {
        final Path path = dir.resolve("dup.csv");
        Files.write(path, "a,a\n".getBytes(StandardCharsets.UTF_8));
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.builder().setFile(path.toFile()).setCharset(StandardCharsets.UTF_8).setFormat(format).get());
        assertThrows(IllegalArgumentException.class, () -> CSVParser.builder().setPath(path).setCharset(StandardCharsets.UTF_8).setFormat(format).get());
        assertThrows(IllegalArgumentException.class, () -> CSVParser.builder().setURI(path.toUri()).setCharset(StandardCharsets.UTF_8).setFormat(format).get());
    }

    @Test
    void testBuilderCallerOwnedReaderIsNotClosedOnFailure() {
        final RecordingReader reader = new RecordingReader("a,a\n");
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.builder().setReader(reader).setFormat(format).get());
        assertEquals(0, reader.closeCount);
    }

    @Test
    @SuppressWarnings("deprecation")
    void testDeprecatedConstructors() throws IOException {
        try (CSVParser parser = new CSVParser(new StringReader("a,b\nc\n"), CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList(row("a", "b"), row("c")), values(parser));
            assertEquals(2, parser.getRecordNumber());
        }
        try (CSVParser parser = new CSVParser(new StringReader("a,b\nc\n"), CSVFormat.DEFAULT, 10, 7)) {
            final List<CSVRecord> records = parser.getRecords();
            assertEquals(7, records.get(0).getRecordNumber());
            assertEquals(10, records.get(0).getCharacterPosition());
            assertEquals(14, records.get(1).getCharacterPosition());
        }
        assertEquals("format", assertThrows(NullPointerException.class, () -> new CSVParser(new StringReader(""), null)).getMessage());
    }

    @Test
    void testHeaderFromFirstRecord() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        try (CSVParser parser = CSVParser.parse("a,b,c\n1,2,3\n", format)) {
            assertEquals(Arrays.asList("a", "b", "c"), parser.getHeaderNames());
            assertEquals(3, parser.getHeaderCount());
            final Map<String, Integer> map = parser.getHeaderMap();
            assertEquals(Arrays.asList("a", "b", "c"), Arrays.asList(map.keySet().toArray(new String[0])));
            assertEquals(Integer.valueOf(0), map.get("a"));
            assertEquals(Integer.valueOf(2), map.get("c"));
            assertEquals(Arrays.asList(row("1", "2", "3")), values(parser));
        }
    }

    @Test
    void testHeaderFirstRecordNotSkippedWhenFlagIsFalse() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().get();
        try (CSVParser parser = CSVParser.parse("a,b\n1,2\n", format)) {
            assertEquals(Arrays.asList("a", "b"), parser.getHeaderNames());
            assertEquals(Arrays.asList(row("1", "2")), values(parser));
        }
    }

    @Test
    void testExplicitHeader() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("x", "y").get();
        try (CSVParser parser = CSVParser.parse("1,2\n3,4\n", format)) {
            assertEquals(Arrays.asList("x", "y"), parser.getHeaderNames());
            assertEquals(Arrays.asList(row("1", "2"), row("3", "4")), values(parser));
        }
    }

    @Test
    void testExplicitHeaderSkipsFirstRecord() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("x", "y").setSkipHeaderRecord(true).get();
        try (CSVParser parser = CSVParser.parse("a,b\n1,2\n", format)) {
            assertEquals(Arrays.asList("x", "y"), parser.getHeaderNames());
            assertEquals(Arrays.asList(row("1", "2")), values(parser));
        }
    }

    @Test
    void testExplicitHeaderSkipWithEmptyInput() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("x").setSkipHeaderRecord(true).get();
        try (CSVParser parser = CSVParser.parse("", format)) {
            assertEquals(Arrays.asList("x"), parser.getHeaderNames());
            assertNull(parser.getHeaderComment());
            assertTrue(values(parser).isEmpty());
        }
    }

    @Test
    void testHeaderWithEmptyInput() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().get();
        try (CSVParser parser = CSVParser.parse("", format)) {
            assertNotNull(parser.getHeaderMap());
            assertTrue(parser.getHeaderMap().isEmpty());
            assertTrue(parser.getHeaderNames().isEmpty());
            assertEquals(0, parser.getHeaderCount());
        }
    }

    @Test
    void testNoHeader() throws IOException {
        try (CSVParser parser = CSVParser.parse("a,b\n", CSVFormat.DEFAULT)) {
            assertNull(parser.getHeaderMap());
            assertNull(parser.getHeaderMapRaw());
            assertTrue(parser.getHeaderNames().isEmpty());
            assertEquals(0, parser.getHeaderCount());
            assertThrows(UnsupportedOperationException.class, () -> parser.getHeaderNames().add("x"));
        }
    }

    @Test
    void testHeaderMapIsACopyAndHeaderNamesUnmodifiable() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("x", "y").get();
        try (CSVParser parser = CSVParser.parse("1,2\n", format)) {
            final Map<String, Integer> copy = parser.getHeaderMap();
            copy.clear();
            assertEquals(2, parser.getHeaderMap().size());
            assertNotNull(parser.getHeaderMapRaw());
            assertThrows(UnsupportedOperationException.class, () -> parser.getHeaderNames().add("z"));
        }
    }

    @Test
    void testIgnoreHeaderCase() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("Name", "AGE").setIgnoreHeaderCase(true).get();
        try (CSVParser parser = CSVParser.parse("n,3\n", format)) {
            assertEquals(Integer.valueOf(0), parser.getHeaderMap().get("name"));
            assertEquals(Integer.valueOf(1), parser.getHeaderMap().get("age"));
            assertEquals("3", parser.getRecords().get(0).get("Age"));
        }
        final CSVFormat caseSensitive = CSVFormat.DEFAULT.builder().setHeader("Name").get();
        try (CSVParser parser = CSVParser.parse("n\n", caseSensitive)) {
            assertNull(parser.getHeaderMap().get("name"));
            assertEquals(Integer.valueOf(0), parser.getHeaderMap().get("Name"));
        }
    }

    @Test
    void testIgnoreHeaderCaseDuplicateDetection() {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setIgnoreHeaderCase(true).setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,A\n", format));
    }

    @Test
    void testMissingHeaderName() {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().get();
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,,c\n", format));
        assertEquals("A header name is missing in [a, , c]", e.getMessage());
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a, ,c\n", format));
    }

    @Test
    void testAllowMissingColumnNames() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setAllowMissingColumnNames(true).get();
        try (CSVParser parser = CSVParser.parse("a,,c\n", format)) {
            assertEquals(Arrays.asList("a", "", "c"), parser.getHeaderNames());
            assertEquals(3, parser.getHeaderCount());
            assertEquals(Integer.valueOf(1), parser.getHeaderMap().get(""));
        }
    }

    @Test
    void testNullHeaderEntryIsNotListed() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("a", null, "c").setAllowMissingColumnNames(true).get();
        try (CSVParser parser = CSVParser.parse("1,2,3\n", format)) {
            assertEquals(Arrays.asList("a", "c"), parser.getHeaderNames());
            assertEquals(3, parser.getHeaderCount());
            assertEquals(2, parser.getHeaderMap().size());
            assertEquals(Integer.valueOf(2), parser.getHeaderMap().get("c"));
        }
    }

    @Test
    void testDuplicateHeaderModes() throws IOException {
        final CSVFormat all = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_ALL).get();
        try (CSVParser parser = CSVParser.parse("a,a\n", all)) {
            assertEquals(Arrays.asList("a", "a"), parser.getHeaderNames());
            assertEquals(Integer.valueOf(1), parser.getHeaderMap().get("a"));
        }
        final CSVFormat disallow = CSVFormat.DEFAULT.builder().setHeader().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,b,a\n", disallow));
        assertEquals("The header contains a duplicate name: \"a\" in [a, b, a]. If this is valid then use CSVFormat.Builder.setDuplicateHeaderMode().",
                e.getMessage());
        final CSVFormat empty = CSVFormat.DEFAULT.builder().setHeader().setAllowMissingColumnNames(true).setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY)
                .get();
        try (CSVParser parser = CSVParser.parse("a,,,b\n", empty)) {
            assertEquals(4, parser.getHeaderCount());
        }
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,,a\n", empty));
    }

    @Test
    void testDisallowAllowsSingleBlankButNotTwo() throws IOException {
        final CSVFormat disallow = CSVFormat.DEFAULT.builder().setHeader().setAllowMissingColumnNames(true).setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW)
                .get();
        try (CSVParser parser = CSVParser.parse("a,,b\n", disallow)) {
            assertEquals(3, parser.getHeaderCount());
        }
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,,\n", disallow));
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse(",a,\n", disallow));
    }

    @Test
    void testHeaderComment() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setCommentMarker('#').get();
        try (CSVParser parser = CSVParser.parse("# about\na,b\n1,2\n", format)) {
            assertTrue(parser.hasHeaderComment());
            assertEquals("about", parser.getHeaderComment());
            assertFalse(parser.hasTrailerComment());
            assertNull(parser.getTrailerComment());
        }
        try (CSVParser parser = CSVParser.parse("a,b\n", format)) {
            assertFalse(parser.hasHeaderComment());
            assertNull(parser.getHeaderComment());
        }
    }

    @Test
    void testHeaderCommentWithSkippedExplicitHeader() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader("x", "y").setSkipHeaderRecord(true).setCommentMarker('#').get();
        try (CSVParser parser = CSVParser.parse("# note\na,b\n1,2\n", format)) {
            assertEquals("note", parser.getHeaderComment());
        }
    }

    @Test
    void testTrailerComment() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        try (CSVParser parser = CSVParser.parse("a,b\n# end1\n# end2\n", format)) {
            assertEquals(Arrays.asList(row("a", "b")), values(parser));
            assertTrue(parser.hasTrailerComment());
            assertEquals("end1\nend2", parser.getTrailerComment());
        }
    }

    @Test
    void testOnlyCommentsProduceNoRecords() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        try (CSVParser parser = CSVParser.parse("# c", format)) {
            assertTrue(parser.getRecords().isEmpty());
            assertEquals("c", parser.getTrailerComment());
        }
    }

    @Test
    void testCommentAttachedToRecordAtEof() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        final List<CSVRecord> records = CSVParser.parse("# c1\n# c2\na,b", format).getRecords();
        assertEquals(1, records.size());
        assertEquals("c1\nc2", records.get(0).getComment());
        assertEquals(Arrays.asList("a", "b"), records.get(0).toList());
    }

    @Test
    void testNullString() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setNullString("NULL").get();
        assertEquals(Arrays.asList(row("a", null, "NULLX", null)), parse(format, "a,NULL,NULLX,\"NULL\"\n"));
    }

    @Test
    void testNullStringEscapedIsKept() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setNullString("N,").setEscape('\\').get();
        // escaped delimiter makes the content "N," but marks the token as escaped, so it is no null
        assertEquals(Arrays.asList(row("N,", "N,")), parse(format, "N\\,,N\\,\n"));
    }

    @Test
    void testNullStringWithStrictQuoteMode() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setNullString("NULL").setQuoteMode(QuoteMode.ALL_NON_NULL).get();
        assertEquals(Arrays.asList(row(null, "NULL", "")), parse(format, "NULL,\"NULL\",\n"));
    }

    @Test
    void testStrictQuoteModesWithoutNullString() throws IOException {
        for (final QuoteMode mode : new QuoteMode[] { QuoteMode.ALL_NON_NULL, QuoteMode.NON_NUMERIC }) {
            final CSVFormat format = CSVFormat.DEFAULT.builder().setQuoteMode(mode).get();
            assertEquals(Arrays.asList(row("a", null, "", "b")), parse(format, "a,,\"\",b\n"), mode.name());
        }
        for (final QuoteMode mode : new QuoteMode[] { QuoteMode.ALL, QuoteMode.MINIMAL, QuoteMode.NONE }) {
            final CSVFormat format = CSVFormat.DEFAULT.builder().setQuoteMode(mode).setEscape('\\').get();
            assertEquals(Arrays.asList(row("a", "", "", "b")), parse(format, "a,,\"\",b\n"), mode.name());
        }
        assertEquals(Arrays.asList(row("a", "", "b")), parse(CSVFormat.DEFAULT, "a,,b\n"));
    }

    @Test
    void testPostgresCsvNulls() throws IOException {
        assertEquals(Arrays.asList(row("a", null, "")), parse(CSVFormat.POSTGRESQL_CSV, "a,,\"\"\n"));
    }

    @Test
    void testMysqlNulls() throws IOException {
        assertEquals(Arrays.asList(row("a", null, "b\tc")), parse(CSVFormat.MYSQL, "a\t\\N\tb\\\tc\n"));
    }

    @Test
    void testTrailingDelimiter() throws IOException {
        final CSVFormat on = CSVFormat.DEFAULT.builder().setTrailingDelimiter(true).get();
        assertEquals(Arrays.asList(row("a", "b"), row("c")), parse(on, "a,b,\nc,\n"));
        assertEquals(Arrays.asList(row("a", "b")), parse(on, "a,b,"));
        assertEquals(Arrays.asList(row("a", "")), parse(on, "a,\"\"\n"));
        assertEquals(Arrays.asList(row("a", "")), parse(on, "a,,\n"));
        assertEquals(Arrays.asList(row("a", "b", "")), parse(CSVFormat.DEFAULT, "a,b,\n"));
    }

    @Test
    void testTrimValues() throws IOException {
        final CSVFormat trim = CSVFormat.DEFAULT.builder().setTrim(true).get();
        assertEquals(Arrays.asList(row("a", "b c", "")), parse(trim, " a ,\tb c\t,  \n"));
        assertEquals(Arrays.asList(row(" a ", "b")), parse(CSVFormat.DEFAULT, " a ,b\n"));
    }

    @Test
    void testIterator() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT)) {
            final Iterator<CSVRecord> it = parser.iterator();
            assertSame(it, parser.iterator());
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
    void testIteratorNextWithoutHasNext() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT)) {
            final Iterator<CSVRecord> it = parser.iterator();
            assertEquals("a", it.next().get(0));
            assertEquals("b", it.next().get(0));
            assertThrows(NoSuchElementException.class, it::next);
        }
    }

    @Test
    void testIteratorAfterClose() throws IOException {
        final CSVParser parser = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT);
        final Iterator<CSVRecord> it = parser.iterator();
        assertTrue(it.hasNext());
        assertFalse(parser.isClosed());
        parser.close();
        assertTrue(parser.isClosed());
        assertFalse(it.hasNext());
        final NoSuchElementException e = assertThrows(NoSuchElementException.class, it::next);
        assertEquals("CSVParser has been closed", e.getMessage());
    }

    @Test
    void testMaxRows() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setMaxRows(2).get();
        try (CSVParser parser = CSVParser.parse("a\nb\nc\nd\n", format)) {
            final Iterator<CSVRecord> it = parser.iterator();
            assertEquals("a", it.next().get(0));
            assertTrue(it.hasNext());
            assertEquals("b", it.next().get(0));
            assertFalse(it.hasNext());
            assertThrows(NoSuchElementException.class, it::next);
            assertEquals(2, parser.getRecordNumber());
        }
        assertEquals(Arrays.asList(row("a")), parse(CSVFormat.DEFAULT.builder().setMaxRows(1).get(), "a\nb\n"));
        assertEquals(Arrays.asList(row("a"), row("b")), parse(CSVFormat.DEFAULT.builder().setMaxRows(0).get(), "a\nb\n"));
        assertEquals(Arrays.asList(row("a"), row("b")), parse(CSVFormat.DEFAULT.builder().setMaxRows(-1).get(), "a\nb\n"));
    }

    @Test
    void testParseErrorInIteratorIsUnchecked() throws IOException {
        try (CSVParser parser = CSVParser.parse("\"abc", CSVFormat.DEFAULT)) {
            final Iterator<CSVRecord> it = parser.iterator();
            final UncheckedIOException e = assertThrows(UncheckedIOException.class, it::hasNext);
            assertTrue(e.getCause() instanceof CSVException);
        }
    }

    @Test
    void testStreamAndGetRecords() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\nb\nc\n", CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList("a", "b", "c"), parser.stream().map(r -> r.get(0)).collect(Collectors.toList()));
        }
        try (CSVParser parser = CSVParser.parse("a\nb\nc\n", CSVFormat.DEFAULT)) {
            assertEquals(3, parser.getRecords().size());
        }
    }

    @Test
    void testExcelFormatLeniency() throws IOException {
        assertEquals(Arrays.asList(row("abc")), parse(CSVFormat.EXCEL, "\"abc"));
        assertEquals(Arrays.asList(row("ab", "c")), parse(CSVFormat.EXCEL, "\"a\"b,c\n"));
        assertEquals(Arrays.asList(row("a"), row(""), row("b")), parse(CSVFormat.EXCEL, "a\n\nb\n"));
    }

    @Test
    void testInvalidQuoteSequenceFails() {
        final UncheckedIOException e = assertThrows(UncheckedIOException.class, () -> {
            try (CSVParser parser = CSVParser.parse("\"a\"b\n", CSVFormat.DEFAULT)) {
                parser.getRecords();
            }
        });
        assertTrue(e.getCause() instanceof CSVException);
    }

    @Test
    void testEscapeFormats() throws IOException {
        assertEquals(Arrays.asList(row("a,b", "c\nd")), parse(CSVFormat.DEFAULT.builder().setEscape('\\').get(), "a\\,b,c\\nd\n"));
        assertEquals(Arrays.asList(row("a\"b")), parse(CSVFormat.MONGODB_CSV, "\"a\"\"b\"\n"));
    }

    @Test
    void testRecordsKnowParserAndHeader() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        try (CSVParser parser = CSVParser.parse("a,b\n1,2\n", format)) {
            final CSVRecord r = parser.iterator().next();
            assertSame(parser, r.getParser());
            assertEquals("2", r.get("b"));
        }
    }

    @Test
    void testPositionsAreTracked() throws IOException {
        try (CSVParser parser = CSVParser.parse("ab,c\nd\n", CSVFormat.DEFAULT)) {
            final List<CSVRecord> records = parser.getRecords();
            assertEquals(0, records.get(0).getCharacterPosition());
            assertEquals(5, records.get(1).getCharacterPosition());
            assertArrayEquals(new String[] { "ab", "c" }, records.get(0).values());
        }
    }
}
