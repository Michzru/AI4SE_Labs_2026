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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class CSVParserTest {

    enum Header {
        NAME, AGE
    }

    private static List<List<String>> parseAll(final String input, final CSVFormat format) throws IOException {
        final List<List<String>> out = new ArrayList<>();
        try (CSVParser parser = CSVParser.parse(input, format)) {
            for (final CSVRecord record : parser) {
                out.add(record.toList());
            }
        }
        return out;
    }

    /** The parser iterates lazily, so parse errors surface as UncheckedIOException wrapping the CSVException. */
    private static void assertParseError(final org.junit.jupiter.api.function.Executable action, final String message) {
        final UncheckedIOException e = assertThrows(UncheckedIOException.class, action::execute);
        assertTrue(e.getCause() instanceof CSVException, String.valueOf(e.getCause()));
        assertEquals(message, e.getCause().getMessage());
    }

    private static CSVRecord firstRecord(final String input, final CSVFormat format) throws IOException {
        try (CSVParser parser = CSVParser.parse(input, format)) {
            return parser.iterator().next();
        }
    }

    @Test
    void testSimpleRecordsWithCrlf() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a", "b", "c"), Arrays.asList("1", "2", "3")),
                parseAll("a,b,c\r\n1,2,3\r\n", CSVFormat.DEFAULT));
    }

    @Test
    void testLastRecordWithoutTrailingNewline() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("1", "2")),
                parseAll("a,b\n1,2", CSVFormat.DEFAULT));
    }

    @Test
    void testEmptyInputHasNoRecords() throws IOException {
        assertEquals(Collections.emptyList(), parseAll("", CSVFormat.DEFAULT));
        try (CSVParser parser = CSVParser.parse("", CSVFormat.DEFAULT)) {
            assertFalse(parser.iterator().hasNext());
            assertNull(parser.nextRecord());
            final NoSuchElementException e = assertThrows(NoSuchElementException.class, () -> parser.iterator().next());
            assertEquals("No more CSV records available", e.getMessage());
        }
    }

    @Test
    void testQuotedFieldsWithDelimiterNewlineAndDoubledQuote() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a,b", "line1\nline2", "say \"hi\"")),
                parseAll("\"a,b\",\"line1\nline2\",\"say \"\"hi\"\"\"\n", CSVFormat.DEFAULT));
    }

    @Test
    void testQuotedEmptyFieldIsEmptyString() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("", "x")), parseAll("\"\",x\n", CSVFormat.DEFAULT));
    }

    @Test
    void testUnquotedQuoteInsideTokenIsLiteral() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a\"b", "c")), parseAll("a\"b,c\n", CSVFormat.DEFAULT));
    }

    @Test
    void testEscapeCharacterUnescapesDelimiterAndNewline() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withEscape('\\');
        assertEquals(Arrays.asList(Arrays.asList("a,b", "c\nd")), parseAll("a\\,b,c\\nd\n", format));
    }

    @Test
    void testEscapeFollowedByUnknownCharacterKeepsBoth() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withEscape('\\');
        assertEquals(Arrays.asList(Arrays.asList("a\\zb")), parseAll("a\\zb\n", format));
    }

    @Test
    void testEscapeAtEndOfInputThrows() {
        final CSVFormat format = CSVFormat.DEFAULT.withEscape('\\');
        assertParseError(() -> parseAll("a\\", format), "EOF while processing escape sequence");
    }

    @Test
    void testEscapedDelimiterSequenceForMultiCharDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").setEscape('\\').get();
        assertEquals(Arrays.asList(Arrays.asList("a||b", "c")), parseAll("a\\|\\|b||c\n", format));
    }

    @Test
    void testMultiCharDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").get();
        assertEquals(Arrays.asList(Arrays.asList("a", "b", "c")), parseAll("a||b||c\n", format));
        assertEquals(Arrays.asList(Arrays.asList("a|b")), parseAll("a|b\n", format));
    }

    @Test
    void testInvalidCharacterAfterClosingQuoteThrows() {
        assertParseError(() -> parseAll("\"a\"b,c", CSVFormat.DEFAULT),
                "Invalid character between encapsulated token and delimiter at line: 1, position: 4");
    }

    @Test
    void testTrailingDataAppendedAfterClosingQuote() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setTrailingData(true).get();
        assertEquals(Arrays.asList(Arrays.asList("abc", "d")), parseAll("\"a\"bc,d\n", format));
    }

    @Test
    void testEofInsideEncapsulatedTokenThrows() {
        assertParseError(() -> parseAll("\"abc", CSVFormat.DEFAULT),
                "(startline 1) EOF reached before encapsulated token finished");
    }

    @Test
    void testLenientEofReturnsDataAtEof() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setLenientEof(true).get();
        assertEquals(Arrays.asList(Arrays.asList("abc")), parseAll("\"abc", format));
    }

    @Test
    void testBlankLinesSkippedWhenIgnoreEmptyLines() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a"), Arrays.asList("b")), parseAll("a\n\n\nb\n", CSVFormat.DEFAULT));
    }

    @Test
    void testBlankLinesKeptWhenIgnoreEmptyLinesDisabled() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a"), Arrays.asList(""), Arrays.asList("b")),
                parseAll("a\n\nb", CSVFormat.RFC4180));
    }

    @Test
    void testCarriageReturnOnlyLineEndings() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a"), Arrays.asList("b")), parseAll("a\rb\r", CSVFormat.DEFAULT));
    }

    @Test
    void testFirstEndOfLineDetection() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\r\nb", CSVFormat.DEFAULT)) {
            parser.getRecords();
            assertEquals("\r\n", parser.getFirstEndOfLine());
        }
        try (CSVParser parser = CSVParser.parse("a\nb", CSVFormat.DEFAULT)) {
            parser.getRecords();
            assertEquals("\n", parser.getFirstEndOfLine());
        }
        try (CSVParser parser = CSVParser.parse("a\rb", CSVFormat.DEFAULT)) {
            parser.getRecords();
            assertEquals("\r", parser.getFirstEndOfLine());
        }
        try (CSVParser parser = CSVParser.parse("a", CSVFormat.DEFAULT)) {
            parser.getRecords();
            assertNull(parser.getFirstEndOfLine());
        }
    }

    @Test
    void testCommentLineAttachedToFollowingRecord() throws IOException {
        final CSVRecord record = firstRecord("#first\na,b\n", CSVFormat.DEFAULT.withCommentMarker('#'));
        assertEquals(Arrays.asList("a", "b"), record.toList());
        assertTrue(record.hasComment());
        assertEquals("first", record.getComment());
    }

    @Test
    void testMultipleCommentLinesJoinedWithLf() throws IOException {
        final CSVRecord record = firstRecord("#c1\n#c2\na\n", CSVFormat.DEFAULT.withCommentMarker('#'));
        assertEquals("c1\nc2", record.getComment());
    }

    @Test
    void testRecordWithoutCommentHasNoComment() throws IOException {
        final CSVRecord record = firstRecord("a\n", CSVFormat.DEFAULT.withCommentMarker('#'));
        assertFalse(record.hasComment());
        assertNull(record.getComment());
    }

    @Test
    void testHashIsDataWithoutCommentMarker() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("#a")), parseAll("#a\n", CSVFormat.DEFAULT));
    }

    @Test
    void testTrailerCommentAfterLastRecord() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\n#trailer\n", CSVFormat.DEFAULT.withCommentMarker('#'))) {
            assertEquals(1, parser.getRecords().size());
            assertTrue(parser.hasTrailerComment());
            assertEquals("trailer", parser.getTrailerComment());
        }
    }

    @Test
    void testHeaderNamesAndMapFromFirstRecord() throws IOException {
        try (CSVParser parser = CSVParser.parse("name,age\nAlice,30\n", CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            assertEquals(Arrays.asList("name", "age"), parser.getHeaderNames());
            final Map<String, Integer> expected = new HashMap<>();
            expected.put("name", 0);
            expected.put("age", 1);
            assertEquals(expected, parser.getHeaderMap());
            final CSVRecord record = parser.iterator().next();
            assertEquals("Alice", record.get("name"));
            assertEquals("30", record.get("age"));
            // NOTE: looks like a bug, asserting current behaviour: the header record is not counted
            assertEquals(1, record.getRecordNumber());
        }
    }

    @Test
    void testHeaderNamesAreUnmodifiable() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\n", CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            assertThrows(UnsupportedOperationException.class, () -> parser.getHeaderNames().add("x"));
        }
    }

    @Test
    void testWithoutHeaderMapAndNamesAreEmpty() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\n", CSVFormat.DEFAULT)) {
            assertNull(parser.getHeaderMap());
            assertEquals(Collections.emptyList(), parser.getHeaderNames());
        }
    }

    @Test
    void testHeaderCommentFromSkippedHeaderRecord() throws IOException {
        try (CSVParser parser = CSVParser.parse("#hdr\nname\nAlice\n",
                CSVFormat.DEFAULT.withCommentMarker('#').withFirstRecordAsHeader())) {
            assertTrue(parser.hasHeaderComment());
            assertEquals("hdr", parser.getHeaderComment());
            assertEquals(1, parser.getRecords().size());
        }
    }

    @Test
    void testExplicitHeaderSkipsFirstRecord() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withHeader("x", "y").withSkipHeaderRecord(true);
        try (CSVParser parser = CSVParser.parse("h1,h2\n1,2\n", format)) {
            assertEquals(Arrays.asList("x", "y"), parser.getHeaderNames());
            assertEquals(1, parser.getRecords().size());
        }
    }

    @Test
    void testExplicitHeaderKeepsFirstRecordWhenNotSkipped() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withHeader("x", "y");
        try (CSVParser parser = CSVParser.parse("1,2\n", format)) {
            assertEquals(Arrays.asList(Arrays.asList("1", "2")), parseAll("1,2\n", format));
            assertEquals(1, parser.getRecords().size());
        }
    }

    @Test
    void testDuplicateHeaderDisallowedThrows() {
        final CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).setHeader().setSkipHeaderRecord(true).get();
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CSVParser.parse("a,a\n1,2\n", format));
        assertEquals("The header contains a duplicate name: \"a\" in [a, a]. If this is valid then use CSVFormat.Builder.setDuplicateHeaderMode().",
                e.getMessage());
    }

    @Test
    void testDuplicateHeaderAllowedByDefaultKeepsLastIndex() throws IOException {
        try (CSVParser parser = CSVParser.parse("a,a\n1,2\n", CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            assertEquals(Collections.singletonMap("a", 1), parser.getHeaderMap());
            assertEquals(Arrays.asList("a", "a"), parser.getHeaderNames());
        }
    }

    @Test
    void testBlankDuplicateHeadersAllowedWithAllowEmpty() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY)
                .setAllowMissingColumnNames(true)
                .setHeader().setSkipHeaderRecord(true).get();
        assertEquals(Arrays.asList(Arrays.asList("1", "2", "3")), parseAll(",,\n1,2,3\n", format));
    }

    @Test
    void testNonBlankDuplicateHeadersRejectedWithAllowEmpty() {
        final CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).setHeader().setSkipHeaderRecord(true).get();
        assertThrows(IllegalArgumentException.class, () -> CSVParser.parse("a,a\n1,2\n", format));
    }

    @Test
    void testBlankHeaderNameRejectedByDefault() {
        final CSVFormat format = CSVFormat.DEFAULT.withFirstRecordAsHeader();
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CSVParser.parse("a,,c\n1,2,3\n", format));
        assertEquals("A header name is missing in [a, , c]", e.getMessage());
    }

    @Test
    void testIgnoreHeaderCaseLookup() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setIgnoreHeaderCase(true).setHeader().setSkipHeaderRecord(true).get();
        try (CSVParser parser = CSVParser.parse("Name\nAlice\n", format)) {
            final CSVRecord record = parser.iterator().next();
            assertEquals("Alice", record.get("NAME"));
            assertTrue(parser.getHeaderMap().containsKey("name"));
        }
    }

    @Test
    void testNullStringMatchingUnquotedFieldBecomesNull() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withNullString("NULL");
        assertEquals(Arrays.asList(Arrays.asList(null, "x")), parseAll("NULL,x\n", format));
    }

    @Test
    void testStrictQuoteModeKeepsQuotedNullString() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setNullString("NULL").setQuoteMode(QuoteMode.ALL_NON_NULL).get();
        assertEquals(Arrays.asList(Arrays.asList("NULL", "x")), parseAll("\"NULL\",x\n", format));
        assertEquals(Arrays.asList(Arrays.asList(null, "x")), parseAll("NULL,x\n", format));
    }

    @Test
    void testStrictQuoteModeEmptyUnquotedFieldBecomesNull() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withQuoteMode(QuoteMode.ALL_NON_NULL);
        assertEquals(Arrays.asList(Arrays.asList(null, "x")), parseAll(",x\n", format));
        assertEquals(Arrays.asList(Arrays.asList("", "x")), parseAll("\"\",x\n", format));
    }

    @Test
    void testIgnoreSurroundingSpaces() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withIgnoreSurroundingSpaces(true);
        assertEquals(Arrays.asList(Arrays.asList("a", "b")), parseAll(" a , b \n", format));
    }

    @Test
    void testTrimOptionTrimsValues() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a", "b")), parseAll(" a ,b \n", CSVFormat.DEFAULT.withTrim()));
    }

    @Test
    void testTrailingDelimiterIgnoredWhenEnabled() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a", "b")), parseAll("a,b,\n", CSVFormat.DEFAULT.withTrailingDelimiter()));
    }

    @Test
    void testTrailingDelimiterKeptWhenDisabled() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a", "b", "")), parseAll("a,b,\n", CSVFormat.DEFAULT));
    }

    @Test
    void testMaxRowsLimitsIteration() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setMaxRows(2).get();
        assertEquals(Arrays.asList(Arrays.asList("1"), Arrays.asList("2")), parseAll("1\n2\n3\n", format));
    }

    @Test
    void testRecordNumbersAndCharacterPositions() throws IOException {
        try (CSVParser parser = CSVParser.parse("ab,c\nd\n", CSVFormat.DEFAULT)) {
            final Iterator2 it = new Iterator2(parser.iterator());
            final CSVRecord first = it.next();
            final CSVRecord second = it.next();
            assertEquals(1, first.getRecordNumber());
            assertEquals(0, first.getCharacterPosition());
            assertEquals(2, second.getRecordNumber());
            assertEquals(5, second.getCharacterPosition());
            assertEquals(2, parser.getRecordNumber());
        }
    }

    @Test
    void testBuilderOffsetsAndRecordNumber() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("a\n"))
                .setFormat(CSVFormat.DEFAULT).setCharacterOffset(10).setRecordNumber(5).get()) {
            final CSVRecord record = parser.iterator().next();
            assertEquals(5, record.getRecordNumber());
            assertEquals(10, record.getCharacterPosition());
        }
    }

    @Test
    void testByteOffsetTakesPrecedenceOverCharacterOffset() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("a\n"))
                .setFormat(CSVFormat.DEFAULT).setCharacterOffset(3).setByteOffset(7).get()) {
            final CSVRecord record = parser.iterator().next();
            assertEquals(3, record.getCharacterPosition());
            assertEquals(7, record.getBytePosition());
        }
    }

    @Test
    void testByteTrackingCountsMultiByteCharacters() throws IOException {
        try (CSVParser parser = CSVParser.builder().setReader(new StringReader("é,a\nb"))
                .setCharset(StandardCharsets.UTF_8).setTrackBytes(true).setFormat(CSVFormat.DEFAULT).get()) {
            final Iterator2 it = new Iterator2(parser.iterator());
            assertEquals(0, it.next().getBytePosition());
            assertEquals(5, it.next().getBytePosition());
        }
    }

    @Test
    void testParseFileAndPathAndStream(@TempDir final Path dir) throws IOException {
        final Path file = dir.resolve("data.csv");
        Files.write(file, "a,b\n1,2\n".getBytes(StandardCharsets.UTF_8));
        try (CSVParser parser = CSVParser.parse(file.toFile(), StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(2, parser.getRecords().size());
        }
        try (CSVParser parser = CSVParser.parse(file, StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(2, parser.getRecords().size());
        }
        try (CSVParser parser = CSVParser.parse(new ByteArrayInputStream("x,y\n".getBytes(StandardCharsets.UTF_8)),
                StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList("x", "y"), parser.iterator().next().toList());
        }
        try (CSVParser parser = CSVParser.parse(file.toUri().toURL(), StandardCharsets.UTF_8, CSVFormat.DEFAULT)) {
            assertEquals("1", parser.getRecords().get(1).get(0));
        }
    }

    @Test
    void testNullArgumentsRejected() {
        final NullPointerException s = assertThrows(NullPointerException.class, () -> CSVParser.parse((String) null, CSVFormat.DEFAULT));
        assertEquals("string", s.getMessage());
        final NullPointerException f = assertThrows(NullPointerException.class,
                () -> CSVParser.parse((File) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT));
        assertEquals("file", f.getMessage());
        final NullPointerException p = assertThrows(NullPointerException.class,
                () -> CSVParser.parse((Path) null, StandardCharsets.UTF_8, CSVFormat.DEFAULT));
        assertEquals("path", p.getMessage());
    }

    @Test
    void testCloseMakesParserUnusable() throws IOException {
        final CSVParser parser = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT);
        parser.close();
        assertTrue(parser.isClosed());
        final Iterator2 it = new Iterator2(parser.iterator());
        assertFalse(it.hasNext());
        final NoSuchElementException e = assertThrows(NoSuchElementException.class, it::next);
        assertEquals("CSVParser has been closed", e.getMessage());
    }

    @Test
    void testIteratorRemoveUnsupported() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\n", CSVFormat.DEFAULT)) {
            final java.util.Iterator<CSVRecord> it = parser.iterator();
            assertThrows(UnsupportedOperationException.class, it::remove);
        }
    }

    @Test
    void testStreamAndGetRecords() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\nb\nc\n", CSVFormat.DEFAULT)) {
            assertEquals(3, parser.stream().count());
        }
        try (CSVParser parser = CSVParser.parse("", CSVFormat.DEFAULT)) {
            assertEquals(Collections.emptyList(), parser.getRecords());
        }
    }

    @Test
    void testConsistencyOfShortRecords() throws IOException {
        try (CSVParser parser = CSVParser.parse("a,b\n1\n1,2\n", CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            final List<CSVRecord> records = parser.getRecords();
            assertFalse(records.get(0).isConsistent());
            assertTrue(records.get(1).isConsistent());
        }
    }

    @Test
    void testNextRecordStaysNullAtEnd() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\n", CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList("a"), parser.nextRecord().toList());
            assertNull(parser.nextRecord());
            assertNull(parser.nextRecord());
        }
    }

    @Test
    void testDeprecatedConstructorsParseRecords() throws IOException {
        try (CSVParser parser = new CSVParser(new StringReader("a,b\n"), CSVFormat.DEFAULT)) {
            assertEquals(Arrays.asList("a", "b"), parser.iterator().next().toList());
        }
        try (CSVParser parser = new CSVParser(new StringReader("a\n"), CSVFormat.DEFAULT, 4, 9)) {
            final CSVRecord record = parser.iterator().next();
            assertEquals(9, record.getRecordNumber());
            assertEquals(4, record.getCharacterPosition());
        }
    }

    @Test
    void testLockFreeParsingFromAnotherThreadStillWorks() throws IOException {
        final CSVParser parser = CSVParser.parse("a\n", CSVFormat.DEFAULT);
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> assertEquals(1, parser.getRecords().size()));
        parser.close();
    }

    @Test
    void testBuilderSetCharsetAndFormatCopy() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT;
        final CSVParser.Builder builder = CSVParser.builder().setReader(new StringReader("a;b\n")).setFormat(format);
        try (CSVParser parser = builder.setFormat(CSVFormat.DEFAULT.withDelimiter(';')).get()) {
            assertEquals(Arrays.asList("a", "b"), parser.iterator().next().toList());
        }
    }

    /** Small adapter to keep iterator usage terse in assertions. */
    private static final class Iterator2 {
        private final java.util.Iterator<CSVRecord> delegate;

        Iterator2(final java.util.Iterator<CSVRecord> delegate) {
            this.delegate = delegate;
        }

        boolean hasNext() {
            return delegate.hasNext();
        }

        CSVRecord next() {
            return delegate.next();
        }
    }

    @Test
    void testEscapedQuoteInsideQuotedToken() throws IOException {
        assertEquals(Arrays.asList(Arrays.asList("a\"b")), parseAll("\"a\\\"b\"\n", CSVFormat.DEFAULT.withEscape('\\')));
    }

    @Test
    void testEmptyInputWithHeadersHasNoRecords() throws IOException {
        try (CSVParser parser = CSVParser.parse("", CSVFormat.DEFAULT.withHeader("a").withSkipHeaderRecord(true))) {
            assertEquals(Arrays.asList("a"), parser.getHeaderNames());
            assertEquals(0, parser.getRecords().size());
        }
        try (CSVParser parser = CSVParser.parse("", CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            assertEquals(Collections.emptyList(), parser.getHeaderNames());
            assertEquals(0, parser.getRecords().size());
        }
    }

    @Test
    void testBlankDuplicateHeaderDisallowedThrows() {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setAllowMissingColumnNames(true)
                .setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).setHeader().setSkipHeaderRecord(true).get();
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CSVParser.parse(",x,\n1,2,3\n", format));
        assertEquals("The header contains a duplicate name: \"\" in [, x, ]. If this is valid then use CSVFormat.Builder.setDuplicateHeaderMode().",
                e.getMessage());
    }

    @Test
    void testCurrentLineNumberAdvancesWithRecords() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\nb\n", CSVFormat.DEFAULT)) {
            parser.iterator().next();
            assertEquals(1, parser.getCurrentLineNumber());
        }
    }

    @Test
    void testAbsentHeaderAndTrailerCommentsReportFalse() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\n", CSVFormat.DEFAULT)) {
            assertFalse(parser.hasHeaderComment());
            assertFalse(parser.hasTrailerComment());
            assertNull(parser.getTrailerComment());
        }
    }
}
