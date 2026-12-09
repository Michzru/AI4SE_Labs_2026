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
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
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
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.function.IOStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests {@link CSVFormat} and {@link CSVFormat.Builder}.
 */
@SuppressWarnings("deprecation")
class CSVFormatTest {

    private enum Header {
        FIRST, SECOND
    }

    private static final CSVFormat FULL = CSVFormat.Builder.create()
            .setAllowMissingColumnNames(true)
            .setAutoFlush(true)
            .setCommentMarker('#')
            .setDelimiter(";")
            .setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW)
            .setEscape('\\')
            .setHeader("a", "b")
            .setHeaderComments("c1", "c2")
            .setIgnoreEmptyLines(true)
            .setIgnoreHeaderCase(true)
            .setIgnoreSurroundingSpaces(true)
            .setLenientEof(true)
            .setMaxRows(7)
            .setNullString("N")
            .setQuote('\'')
            .setQuoteMode(QuoteMode.ALL)
            .setRecordSeparator("\n")
            .setSkipHeaderRecord(true)
            .setTrailingData(true)
            .setTrailingDelimiter(true)
            .setTrim(true)
            .get();

    private static String first(final CSVFormat format, final Object value) throws IOException {
        final StringBuilder sb = new StringBuilder();
        format.print(value, sb, true);
        return sb.toString();
    }

    private static String later(final CSVFormat format, final Object value) throws IOException {
        final StringBuilder sb = new StringBuilder();
        format.print(value, sb, false);
        return sb.toString();
    }

    private static CSVFormat.Builder builder() {
        return CSVFormat.DEFAULT.builder();
    }

    private static Connection connection() throws SQLException {
        final Connection c = DriverManager.getConnection("jdbc:h2:mem:");
        try (Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T (ID INT, NAME VARCHAR(20))");
        }
        return c;
    }

    // ---------------------------------------------------------------- builder

    @Test
    void testBuilderCreateDefaults() {
        final CSVFormat f = CSVFormat.Builder.create().get();
        assertEquals(CSVFormat.DEFAULT, f);
        assertEquals(",", f.getDelimiterString());
        assertEquals(Character.valueOf('"'), f.getQuoteCharacter());
        assertEquals("\r\n", f.getRecordSeparator());
        assertTrue(f.getIgnoreEmptyLines());
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, f.getDuplicateHeaderMode());
        assertEquals(0, f.getMaxRows());
    }

    @Test
    void testBuilderSettersAndGetters() {
        final CSVFormat f = FULL;
        assertTrue(f.getAllowMissingColumnNames());
        assertTrue(f.getAutoFlush());
        assertEquals(Character.valueOf('#'), f.getCommentMarker());
        assertEquals(";", f.getDelimiterString());
        assertEquals(DuplicateHeaderMode.DISALLOW, f.getDuplicateHeaderMode());
        assertEquals(Character.valueOf('\\'), f.getEscapeCharacter());
        assertArrayEquals(new String[] { "a", "b" }, f.getHeader());
        assertArrayEquals(new String[] { "c1", "c2" }, f.getHeaderComments());
        assertTrue(f.getIgnoreEmptyLines());
        assertTrue(f.getIgnoreHeaderCase());
        assertTrue(f.getIgnoreSurroundingSpaces());
        assertTrue(f.getLenientEof());
        assertEquals(7, f.getMaxRows());
        assertEquals("N", f.getNullString());
        assertEquals(Character.valueOf('\''), f.getQuoteCharacter());
        assertEquals(QuoteMode.ALL, f.getQuoteMode());
        assertEquals("\n", f.getRecordSeparator());
        assertTrue(f.getSkipHeaderRecord());
        assertTrue(f.getTrailingData());
        assertTrue(f.getTrailingDelimiter());
        assertTrue(f.getTrim());
    }

    @Test
    void testBuilderSettersCanTurnOptionsOff() {
        final CSVFormat f = FULL.builder().setAllowMissingColumnNames(false).setAutoFlush(false).setIgnoreEmptyLines(false).setIgnoreHeaderCase(false)
                .setIgnoreSurroundingSpaces(false).setLenientEof(false).setMaxRows(0).setSkipHeaderRecord(false).setTrailingData(false)
                .setTrailingDelimiter(false).setTrim(false).get();
        assertFalse(f.getAllowMissingColumnNames());
        assertFalse(f.getAutoFlush());
        assertFalse(f.getIgnoreEmptyLines());
        assertFalse(f.getIgnoreHeaderCase());
        assertFalse(f.getIgnoreSurroundingSpaces());
        assertFalse(f.getLenientEof());
        assertEquals(0, f.getMaxRows());
        assertFalse(f.getSkipHeaderRecord());
        assertFalse(f.getTrailingData());
        assertFalse(f.getTrailingDelimiter());
        assertFalse(f.getTrim());
    }

    @Test
    void testBuilderFromFormatKeepsEveryField() throws IOException {
        final CSVFormat copy = FULL.builder().get();
        assertEquals(FULL, copy);
        assertEquals(FULL.hashCode(), copy.hashCode());
        assertEquals(FULL.toString(), copy.toString());
        assertEquals(FULL, CSVFormat.Builder.create(FULL).get());
        assertTrue(copy.getAllowMissingColumnNames());
        assertTrue(copy.getAutoFlush());
        assertEquals(Character.valueOf('#'), copy.getCommentMarker());
        assertEquals(DuplicateHeaderMode.DISALLOW, copy.getDuplicateHeaderMode());
        assertEquals(Character.valueOf('\\'), copy.getEscapeCharacter());
        assertArrayEquals(new String[] { "a", "b" }, copy.getHeader());
        assertArrayEquals(new String[] { "c1", "c2" }, copy.getHeaderComments());
        assertTrue(copy.getIgnoreEmptyLines());
        assertTrue(copy.getIgnoreHeaderCase());
        assertTrue(copy.getIgnoreSurroundingSpaces());
        assertTrue(copy.getLenientEof());
        assertEquals(7, copy.getMaxRows());
        assertEquals("N", copy.getNullString());
        assertEquals(Character.valueOf('\''), copy.getQuoteCharacter());
        assertEquals(QuoteMode.ALL, copy.getQuoteMode());
        assertEquals("\n", copy.getRecordSeparator());
        assertTrue(copy.getSkipHeaderRecord());
        assertTrue(copy.getTrailingData());
        assertTrue(copy.getTrailingDelimiter());
        assertTrue(copy.getTrim());
        // the quoted null string must survive the copy
        assertEquals("'N'", first(copy, null));
    }

    @Test
    @SuppressWarnings("deprecation")
    void testBuilderBuildIsDeprecatedAlias() {
        assertEquals(CSVFormat.DEFAULT, builder().build());
    }

    @Test
    void testBuilderCommentMarkerRejectsLineBreaks() {
        assertEquals("The comment start marker character cannot be a line break",
                assertThrows(IllegalArgumentException.class, () -> builder().setCommentMarker('\n')).getMessage());
        assertThrows(IllegalArgumentException.class, () -> builder().setCommentMarker('\r'));
        assertThrows(IllegalArgumentException.class, () -> builder().setCommentMarker(Character.valueOf('\n')));
        assertThrows(IllegalArgumentException.class, () -> builder().setCommentMarker(Character.valueOf('\r')));
        assertNull(builder().setCommentMarker((Character) null).get().getCommentMarker());
        assertEquals(Character.valueOf('x'), builder().setCommentMarker(Character.valueOf('x')).get().getCommentMarker());
    }

    @Test
    void testBuilderEscapeRejectsLineBreaks() {
        assertEquals("The escape character cannot be a line break", assertThrows(IllegalArgumentException.class, () -> builder().setEscape('\n')).getMessage());
        assertThrows(IllegalArgumentException.class, () -> builder().setEscape('\r'));
        assertThrows(IllegalArgumentException.class, () -> builder().setEscape(Character.valueOf('\n')));
        assertNull(builder().setEscape((Character) null).get().getEscapeCharacter());
    }

    @Test
    void testBuilderQuoteRejectsLineBreaks() {
        assertEquals("The quoteCharacter cannot be a line break", assertThrows(IllegalArgumentException.class, () -> builder().setQuote('\n')).getMessage());
        assertThrows(IllegalArgumentException.class, () -> builder().setQuote('\r'));
        assertThrows(IllegalArgumentException.class, () -> builder().setQuote(Character.valueOf('\r')));
        assertNull(builder().setQuote((Character) null).get().getQuoteCharacter());
    }

    @Test
    void testBuilderDelimiterValidation() {
        assertEquals("The delimiter cannot be a line break", assertThrows(IllegalArgumentException.class, () -> builder().setDelimiter("a\nb")).getMessage());
        assertThrows(IllegalArgumentException.class, () -> builder().setDelimiter("\r"));
        assertThrows(IllegalArgumentException.class, () -> builder().setDelimiter('\n'));
        assertEquals("The delimiter cannot be empty", assertThrows(IllegalArgumentException.class, () -> builder().setDelimiter("")).getMessage());
        assertEquals("source", assertThrows(NullPointerException.class, () -> builder().setDelimiter((String) null)).getMessage());
        assertEquals("ab", builder().setDelimiter("ab").get().getDelimiterString());
        assertEquals("x", builder().setDelimiter('x').get().getDelimiterString());
    }

    @Test
    void testBuilderDuplicateHeaderModeNull() {
        assertEquals("duplicateHeaderMode", assertThrows(NullPointerException.class, () -> builder().setDuplicateHeaderMode(null)).getMessage());
    }

    @Test
    void testBuilderDeprecatedAllowDuplicateHeaderNames() {
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, builder().setAllowDuplicateHeaderNames(true).get().getDuplicateHeaderMode());
        assertEquals(DuplicateHeaderMode.ALLOW_EMPTY, builder().setAllowDuplicateHeaderNames(false).get().getDuplicateHeaderMode());
    }

    @Test
    void testBuilderHeaderFromEnum() {
        assertArrayEquals(new String[] { "FIRST", "SECOND" }, builder().setHeader(Header.class).get().getHeader());
        assertNull(builder().setHeader((Class<? extends Enum<?>>) null).get().getHeader());
    }

    @Test
    void testBuilderHeaderArrayIsCloned() {
        final String[] header = { "a", "b" };
        final CSVFormat f = builder().setHeader(header).get();
        header[0] = "changed";
        assertArrayEquals(new String[] { "a", "b" }, f.getHeader());
        f.getHeader()[0] = "changed";
        assertArrayEquals(new String[] { "a", "b" }, f.getHeader());
        assertNull(builder().get().getHeader());
        assertNull(builder().setHeader((String[]) null).get().getHeader());
        assertArrayEquals(new String[0], builder().setHeader().get().getHeader());
    }

    @Test
    void testBuilderHeaderFromResultSet() throws SQLException {
        try (Connection c = connection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT ID, NAME AS LABEL FROM T")) {
            assertArrayEquals(new String[] { "ID", "LABEL" }, builder().setHeader(rs).get().getHeader());
            assertArrayEquals(new String[] { "ID", "LABEL" }, builder().setHeader(rs.getMetaData()).get().getHeader());
        }
        assertNull(builder().setHeader((ResultSet) null).get().getHeader());
        assertNull(builder().setHeader((java.sql.ResultSetMetaData) null).get().getHeader());
    }

    @Test
    void testBuilderHeaderComments() {
        final String[] comments = { "x", "y" };
        final CSVFormat f = builder().setHeaderComments(comments).get();
        comments[0] = "changed";
        assertArrayEquals(new String[] { "x", "y" }, f.getHeaderComments());
        f.getHeaderComments()[0] = "changed";
        assertArrayEquals(new String[] { "x", "y" }, f.getHeaderComments());
        assertArrayEquals(new String[] { "1", null, "z" }, builder().setHeaderComments(1, null, "z").get().getHeaderComments());
        assertNull(builder().setHeaderComments((Object[]) null).get().getHeaderComments());
        assertNull(builder().setHeaderComments((String[]) null).get().getHeaderComments());
        assertNull(builder().get().getHeaderComments());
    }

    @Test
    void testBuilderRecordSeparator() {
        assertEquals("\r", builder().setRecordSeparator('\r').get().getRecordSeparator());
        assertEquals("--", builder().setRecordSeparator("--").get().getRecordSeparator());
        assertNull(builder().setRecordSeparator((String) null).get().getRecordSeparator());
    }

    @Test
    void testQuotedNullStringFollowsNullStringAndQuote() throws IOException {
        final CSVFormat nullThenQuote = builder().setQuoteMode(QuoteMode.ALL).setNullString("N").setQuote('\'').get();
        assertEquals("'N'", first(nullThenQuote, null));
        final CSVFormat quoteThenNull = builder().setQuoteMode(QuoteMode.ALL).setQuote('\'').setNullString("N").get();
        assertEquals("'N'", first(quoteThenNull, null));
        final CSVFormat defaultQuote = builder().setQuoteMode(QuoteMode.ALL).setNullString("N").get();
        assertEquals("\"N\"", first(defaultQuote, null));
        final CSVFormat noQuote = builder().setQuoteMode(QuoteMode.ALL).setQuote(null).setNullString("N").get();
        assertEquals("\"N\"", first(noQuote, null));
    }

    // ------------------------------------------------------------- predefined

    @Test
    void testPredefinedToStrings() {
        assertEquals("Delimiter=<,> QuoteChar=<\"> RecordSeparator=<\r\n> EmptyLines:ignored SkipHeaderRecord:false", CSVFormat.DEFAULT.toString());
        assertEquals("Delimiter=<,> QuoteChar=<\"> RecordSeparator=<\r\n> SkipHeaderRecord:false", CSVFormat.EXCEL.toString());
        assertEquals("Delimiter=<|> Escape=<\\> QuoteChar=<\"> RecordSeparator=<\n> EmptyLines:ignored SkipHeaderRecord:false",
                CSVFormat.INFORMIX_UNLOAD.toString());
        assertEquals("Delimiter=<,> QuoteChar=<\"> RecordSeparator=<\n> EmptyLines:ignored SkipHeaderRecord:false", CSVFormat.INFORMIX_UNLOAD_CSV.toString());
        assertEquals("Delimiter=<,> Escape=<\"> QuoteChar=<\"> QuoteMode=<MINIMAL> RecordSeparator=<\r\n> EmptyLines:ignored SkipHeaderRecord:false",
                CSVFormat.MONGODB_CSV.toString());
        assertEquals("Delimiter=<\t> Escape=<\"> QuoteChar=<\"> QuoteMode=<MINIMAL> RecordSeparator=<\r\n> EmptyLines:ignored SkipHeaderRecord:false",
                CSVFormat.MONGODB_TSV.toString());
        assertEquals("Delimiter=<\t> Escape=<\\> QuoteMode=<ALL_NON_NULL> NullString=<\\N> RecordSeparator=<\n> SkipHeaderRecord:false",
                CSVFormat.MYSQL.toString());
        assertEquals("Delimiter=<,> Escape=<\\> QuoteChar=<\"> QuoteMode=<MINIMAL> NullString=<\\N> RecordSeparator=<" + System.lineSeparator()
                + "> SkipHeaderRecord:false", CSVFormat.ORACLE.toString());
        assertEquals("Delimiter=<,> QuoteChar=<\"> QuoteMode=<ALL_NON_NULL> NullString=<> RecordSeparator=<\n> SkipHeaderRecord:false",
                CSVFormat.POSTGRESQL_CSV.toString());
        assertEquals("Delimiter=<\t> Escape=<\\> QuoteMode=<ALL_NON_NULL> NullString=<\\N> RecordSeparator=<\n> SkipHeaderRecord:false",
                CSVFormat.POSTGRESQL_TEXT.toString());
        assertEquals("Delimiter=<,> QuoteChar=<\"> RecordSeparator=<\r\n> SkipHeaderRecord:false", CSVFormat.RFC4180.toString());
        assertEquals("Delimiter=<\t> QuoteChar=<\"> RecordSeparator=<\r\n> EmptyLines:ignored SurroundingSpaces:ignored SkipHeaderRecord:false",
                CSVFormat.TDF.toString());
    }

    @Test
    void testPredefinedHiddenOptions() {
        assertTrue(CSVFormat.EXCEL.getAllowMissingColumnNames());
        assertTrue(CSVFormat.EXCEL.getTrailingData());
        assertTrue(CSVFormat.EXCEL.getLenientEof());
        assertFalse(CSVFormat.DEFAULT.getAllowMissingColumnNames());
        assertFalse(CSVFormat.DEFAULT.getTrailingData());
        assertFalse(CSVFormat.DEFAULT.getLenientEof());
        assertTrue(CSVFormat.ORACLE.getTrim());
        assertFalse(CSVFormat.DEFAULT.getTrim());
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, CSVFormat.DEFAULT.getDuplicateHeaderMode());
        assertNull(CSVFormat.POSTGRESQL_CSV.getEscapeCharacter());
        assertNull(CSVFormat.MYSQL.getQuoteCharacter());
        assertNull(CSVFormat.POSTGRESQL_TEXT.getQuoteCharacter());
        assertEquals("\t", CSVFormat.TDF.getDelimiterString());
    }

    @Test
    void testPredefinedEnum() {
        final CSVFormat[] formats = { CSVFormat.DEFAULT, CSVFormat.EXCEL, CSVFormat.INFORMIX_UNLOAD, CSVFormat.INFORMIX_UNLOAD_CSV, CSVFormat.MONGODB_CSV,
                CSVFormat.MONGODB_TSV, CSVFormat.MYSQL, CSVFormat.ORACLE, CSVFormat.POSTGRESQL_CSV, CSVFormat.POSTGRESQL_TEXT, CSVFormat.RFC4180,
                CSVFormat.TDF };
        final CSVFormat.Predefined[] values = CSVFormat.Predefined.values();
        assertEquals(formats.length, values.length);
        for (int i = 0; i < values.length; i++) {
            assertSame(formats[i], values[i].getFormat(), values[i].name());
            assertSame(formats[i], CSVFormat.valueOf(values[i].name()));
            assertEquals(values[i], CSVFormat.Predefined.valueOf(values[i].name()));
        }
        assertSame(CSVFormat.EXCEL, CSVFormat.valueOf("Excel"));
        assertThrows(IllegalArgumentException.class, () -> CSVFormat.valueOf("NoSuchFormat"));
    }

    @Test
    void testNewFormat() {
        final CSVFormat f = CSVFormat.newFormat('|');
        assertEquals("|", f.getDelimiterString());
        assertNull(f.getQuoteCharacter());
        assertNull(f.getEscapeCharacter());
        assertNull(f.getCommentMarker());
        assertNull(f.getRecordSeparator());
        assertNull(f.getNullString());
        assertNull(f.getQuoteMode());
        assertFalse(f.getIgnoreEmptyLines());
        assertEquals("Delimiter=<|> SkipHeaderRecord:false", f.toString());
    }

    // ------------------------------------------------------------- validation

    @Test
    void testValidation() {
        assertEquals("The quoteChar character and the delimiter cannot be the same ('\"')",
                assertThrows(IllegalArgumentException.class, () -> builder().setDelimiter('"').get()).getMessage());
        assertThrows(IllegalArgumentException.class, () -> builder().setDelimiter("a\"").get());
        assertEquals("The escape character and the delimiter cannot be the same ('\\')",
                assertThrows(IllegalArgumentException.class, () -> builder().setEscape('\\').setDelimiter('\\').get()).getMessage());
        assertEquals("The comment start character and the delimiter cannot be the same ('#')",
                assertThrows(IllegalArgumentException.class, () -> builder().setCommentMarker('#').setDelimiter('#').get()).getMessage());
        assertEquals("The comment start character and the quoteChar cannot be the same ('\"')",
                assertThrows(IllegalArgumentException.class, () -> builder().setCommentMarker('"').get()).getMessage());
        assertEquals("The comment start and the escape character cannot be the same ('#')",
                assertThrows(IllegalArgumentException.class, () -> builder().setCommentMarker('#').setEscape('#').get()).getMessage());
        assertEquals("Quote mode set to NONE but no escape character is set",
                assertThrows(IllegalArgumentException.class, () -> builder().setQuoteMode(QuoteMode.NONE).get()).getMessage());
    }

    @Test
    void testValidationAcceptsDistinctCharacters() {
        final CSVFormat f = builder().setDelimiter(';').setEscape('\\').setCommentMarker('#').setQuote('\'').setQuoteMode(QuoteMode.NONE).get();
        assertEquals(";", f.getDelimiterString());
        assertNotEquals(null, f);
        assertNull(builder().setQuote(null).setCommentMarker('"').get().getQuoteCharacter());
    }

    @Test
    void testValidationDuplicateHeaders() {
        final String message = "The header contains a duplicate name: \"a\" in [a, b, a]. If this is valid then use CSVFormat.Builder.setDuplicateHeaderMode().";
        assertEquals(message, assertThrows(IllegalArgumentException.class,
                () -> builder().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).setHeader("a", "b", "a").get()).getMessage());
        assertEquals(message, assertThrows(IllegalArgumentException.class,
                () -> builder().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).setHeader("a", "b", "a").get()).getMessage());
        assertEquals(Arrays.asList("a", "b", "a"),
                Arrays.asList(builder().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_ALL).setHeader("a", "b", "a").get().getHeader()));
    }

    @Test
    void testValidationBlankHeaders() {
        final CSVFormat.Builder empty = builder().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY);
        assertEquals(3, empty.setHeader("a", "", "").get().getHeader().length);
        assertEquals(3, empty.setHeader("a", null, " ").get().getHeader().length);
        final CSVFormat.Builder disallow = builder().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW);
        assertEquals(2, disallow.setHeader("a", "").get().getHeader().length);
        assertThrows(IllegalArgumentException.class, () -> disallow.setHeader("a", "", "").get());
        assertThrows(IllegalArgumentException.class, () -> disallow.setHeader("a", null, " ").get());
        assertThrows(IllegalArgumentException.class, () -> disallow.setHeader("a", "\t", "").get());
    }

    @Test
    void testIsBlank() {
        assertTrue(CSVFormat.isBlank(null));
        assertTrue(CSVFormat.isBlank(""));
        assertTrue(CSVFormat.isBlank(" \t"));
        assertFalse(CSVFormat.isBlank("a"));
        assertFalse(CSVFormat.isBlank(" a "));
    }

    // ----------------------------------------------------------------- equals

    private static void assertDiffers(final String what, final CSVFormat base, final CSVFormat other) {
        assertNotEquals(base, other, what);
        assertNotEquals(other, base, what);
        assertNotEquals(base.hashCode(), other.hashCode(), what);
    }

    @Test
    void testEqualsAndHashCodeEachField() {
        final CSVFormat base = FULL;
        assertEquals(base, base);
        assertEquals(base, base.builder().get());
        assertEquals(base.hashCode(), base.builder().get().hashCode());
        assertDiffers("allowMissingColumnNames", base, base.builder().setAllowMissingColumnNames(false).get());
        assertDiffers("autoFlush", base, base.builder().setAutoFlush(false).get());
        assertDiffers("commentMarker", base, base.builder().setCommentMarker('!').get());
        assertDiffers("commentMarker null", base, base.builder().setCommentMarker((Character) null).get());
        assertDiffers("delimiter", base, base.builder().setDelimiter(':').get());
        assertDiffers("duplicateHeaderMode", base, base.builder().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_ALL).get());
        assertDiffers("escape", base, base.builder().setEscape('/').get());
        assertDiffers("escape null", base, base.builder().setEscape((Character) null).setQuoteMode(QuoteMode.ALL).get());
        assertDiffers("headerComments", base, base.builder().setHeaderComments("c1", "other").get());
        assertDiffers("headerComments null", base, base.builder().setHeaderComments((String[]) null).get());
        assertDiffers("headers", base, base.builder().setHeader("a", "c").get());
        assertDiffers("headers null", base, base.builder().setHeader((String[]) null).get());
        assertDiffers("ignoreEmptyLines", base, base.builder().setIgnoreEmptyLines(false).get());
        assertDiffers("ignoreHeaderCase", base, base.builder().setIgnoreHeaderCase(false).get());
        assertDiffers("ignoreSurroundingSpaces", base, base.builder().setIgnoreSurroundingSpaces(false).get());
        assertDiffers("lenientEof", base, base.builder().setLenientEof(false).get());
        assertDiffers("maxRows", base, base.builder().setMaxRows(8).get());
        assertDiffers("nullString", base, base.builder().setNullString("M").get());
        assertDiffers("nullString null", base, base.builder().setNullString(null).get());
        assertDiffers("quote", base, base.builder().setQuote('"').get());
        assertDiffers("quote null", base, base.builder().setQuote(null).get());
        assertDiffers("quoteMode", base, base.builder().setQuoteMode(QuoteMode.MINIMAL).get());
        assertDiffers("quoteMode null", base, base.builder().setQuoteMode(null).get());
        assertDiffers("recordSeparator", base, base.builder().setRecordSeparator("\r\n").get());
        assertDiffers("recordSeparator null", base, base.builder().setRecordSeparator((String) null).get());
        assertDiffers("skipHeaderRecord", base, base.builder().setSkipHeaderRecord(false).get());
        assertDiffers("trailingData", base, base.builder().setTrailingData(false).get());
        assertDiffers("trailingDelimiter", base, base.builder().setTrailingDelimiter(false).get());
        assertDiffers("trim", base, base.builder().setTrim(false).get());
    }

    @Test
    void testEqualsNullAndOtherType() {
        assertNotEquals(null, CSVFormat.DEFAULT);
        assertNotEquals("Delimiter=<,>", CSVFormat.DEFAULT);
        assertFalse(CSVFormat.DEFAULT.equals(null));
        assertFalse(CSVFormat.DEFAULT.equals(new Object()));
        assertEquals(CSVFormat.DEFAULT, builder().get());
        assertNotEquals(CSVFormat.DEFAULT, CSVFormat.EXCEL);
    }

    // --------------------------------------------------------------- toString

    @Test
    void testToStringFull() {
        assertEquals("Delimiter=<;> Escape=<\\> QuoteChar=<'> QuoteMode=<ALL> CommentStart=<#> NullString=<N> RecordSeparator=<\n> EmptyLines:ignored"
                + " SurroundingSpaces:ignored IgnoreHeaderCase:ignored SkipHeaderRecord:true HeaderComments:[c1, c2] Header:[a, b]", FULL.toString());
    }

    // ---------------------------------------------------------------- getters

    @Test
    void testDeprecatedAndPackageGetters() {
        assertEquals(',', CSVFormat.DEFAULT.getDelimiter());
        assertEquals('a', builder().setDelimiter("abc").get().getDelimiter());
        assertArrayEquals(new char[] { 'a', 'b', 'c' }, builder().setDelimiter("abc").get().getDelimiterCharArray());
        assertTrue(CSVFormat.DEFAULT.getAllowDuplicateHeaderNames());
        assertFalse(builder().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).get().getAllowDuplicateHeaderNames());
        assertFalse(builder().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get().getAllowDuplicateHeaderNames());
        assertEquals(0, CSVFormat.DEFAULT.getEscapeChar());
        assertEquals('\\', FULL.getEscapeChar());
    }

    @Test
    void testIsSetMethods() {
        assertFalse(CSVFormat.DEFAULT.isCommentMarkerSet());
        assertTrue(FULL.isCommentMarkerSet());
        assertFalse(CSVFormat.DEFAULT.isEscapeCharacterSet());
        assertTrue(FULL.isEscapeCharacterSet());
        assertFalse(CSVFormat.DEFAULT.isNullStringSet());
        assertTrue(FULL.isNullStringSet());
        assertTrue(CSVFormat.DEFAULT.isQuoteCharacterSet());
        assertFalse(CSVFormat.MYSQL.isQuoteCharacterSet());
    }

    @Test
    void testCopy() {
        final CSVFormat copy = FULL.copy();
        assertEquals(FULL, copy);
        assertTrue(copy != FULL);
        assertSame(null, CSVFormat.copy(null));
        assertEquals(FULL, CSVFormat.copy(FULL));
    }

    @Test
    void testCloneAndToStringArray() {
        assertNull(CSVFormat.clone((String[]) null));
        final String[] original = { "a" };
        final String[] cloned = CSVFormat.clone(original);
        assertArrayEquals(original, cloned);
        assertTrue(original != cloned);
        assertNull(CSVFormat.toStringArray(null));
        assertArrayEquals(new String[] { "1", null, "x" }, CSVFormat.toStringArray(new Object[] { 1, null, "x" }));
        assertArrayEquals(new String[0], CSVFormat.toStringArray(new Object[0]));
    }

    @Test
    void testInstanceTrim() {
        assertEquals("a", builder().setTrim(true).get().trim("  a\t"));
        assertEquals("  a\t", CSVFormat.DEFAULT.trim("  a\t"));
    }

    @Test
    void testStaticTrim() {
        assertEquals("a b", CSVFormat.trim((CharSequence) "  a b \t"));
        assertEquals("a b", CSVFormat.trim(new StringBuilder("  a b ")).toString());
        assertEquals("a b", CSVFormat.trim(new StringBuilder("a b ")).toString());
        assertEquals("a b", CSVFormat.trim(new StringBuilder(" a b")).toString());
        assertEquals("", CSVFormat.trim(new StringBuilder("   ")).toString());
        assertEquals("", CSVFormat.trim(new StringBuilder(" ")).toString());
        assertEquals("", CSVFormat.trim(new StringBuilder("")).toString());
        assertEquals("a", CSVFormat.trim(new StringBuilder("\u0001\ta\n\u0000")).toString());
        assertEquals("\u00a0a\u00a0", CSVFormat.trim(new StringBuilder("\u00a0a\u00a0")).toString());
        final StringBuilder unchanged = new StringBuilder("abc");
        assertSame(unchanged, CSVFormat.trim(unchanged));
    }

    @Test
    void testRowLimits() {
        assertFalse(CSVFormat.DEFAULT.useMaxRows());
        assertTrue(CSVFormat.DEFAULT.useRow(1000));
        assertFalse(builder().setMaxRows(-1).get().useMaxRows());
        assertTrue(builder().setMaxRows(1).get().useMaxRows());
        final CSVFormat two = builder().setMaxRows(2).get();
        assertTrue(two.useRow(1));
        assertTrue(two.useRow(2));
        assertFalse(two.useRow(3));
    }

    @Test
    void testLimitStream() throws IOException {
        final CSVFormat two = builder().setMaxRows(2).get();
        assertEquals(2, two.limit(IOStream.of("a", "b", "c")).count());
        assertEquals(3, CSVFormat.DEFAULT.limit(IOStream.of("a", "b", "c")).count());
        assertEquals(1, builder().setMaxRows(1).get().limit(IOStream.of("a", "b")).count());
    }

    // --------------------------------------------------------------- printing

    @Test
    void testPrintNullHandling() throws IOException {
        assertEquals("\"\"", first(CSVFormat.DEFAULT, null));
        assertEquals("", later(CSVFormat.DEFAULT, null).substring(1));
        assertEquals(",", later(CSVFormat.DEFAULT, null));
        assertEquals("", first(builder().setQuote(null).get(), null));
        assertEquals("N", first(builder().setNullString("N").get(), null));
        assertEquals(",N", later(builder().setNullString("N").get(), null));
        assertEquals("\"\"", first(builder().setNullString("").get(), null));
        assertEquals("", first(builder().setNullString("").setQuoteMode(QuoteMode.ALL_NON_NULL).get(), null));
        assertEquals("", first(builder().setQuoteMode(QuoteMode.ALL_NON_NULL).get(), null));
        assertEquals("\"N\"", first(builder().setNullString("N").setQuoteMode(QuoteMode.ALL).get(), null));
        assertEquals("N", first(builder().setNullString("N").setQuoteMode(QuoteMode.NON_NUMERIC).get(), null));
        assertEquals("\"\"", first(builder().setQuoteMode(QuoteMode.MINIMAL).get(), null));
        assertEquals("", first(builder().setQuoteMode(QuoteMode.NON_NUMERIC).get(), null));
    }

    @Test
    void testPrintValueTypes() throws IOException {
        assertEquals("42", first(CSVFormat.DEFAULT, 42));
        assertEquals("abc", first(CSVFormat.DEFAULT, new StringBuilder("abc")));
        assertEquals("true", first(CSVFormat.DEFAULT, Boolean.TRUE));
        assertEquals(",x", later(CSVFormat.DEFAULT, "x"));
        assertEquals("||x", later(builder().setDelimiter("||").get(), "x"));
    }

    @Test
    void testPrintTrim() throws IOException {
        final CSVFormat trim = builder().setTrim(true).get();
        assertEquals("a", first(trim, "  a  "));
        assertEquals("a", first(trim, new StringBuilder("\t a \n")));
        assertEquals("\"\"", first(trim, "   "));
        assertEquals("\"  a  \"", first(CSVFormat.DEFAULT, "  a  "));
    }

    @Test
    void testQuoteModeMinimalStart() throws IOException {
        assertEquals("abc", first(CSVFormat.DEFAULT, "abc"));
        assertEquals("\"\"", first(CSVFormat.DEFAULT, ""));
        assertEquals("", later(CSVFormat.DEFAULT, "").substring(1));
        assertEquals("\" a\"", first(CSVFormat.DEFAULT, " a"));
        assertEquals("\"!a\"", first(CSVFormat.DEFAULT, "!a"));
        assertEquals("\"#a\"", first(CSVFormat.DEFAULT, "#a"));
        assertEquals("$a", first(CSVFormat.DEFAULT, "$a"));
        assertEquals("\"\u2003a\"", first(CSVFormat.DEFAULT, "\u2003a"));
        assertEquals("\u00a0a", first(CSVFormat.DEFAULT, "\u00a0a"));
        assertEquals("\"\ta\"", first(CSVFormat.DEFAULT, "\ta"));
    }

    @Test
    void testQuoteModeMinimalMiddleAndEnd() throws IOException {
        assertEquals("a b", first(CSVFormat.DEFAULT, "a b"));
        assertEquals("\"a,b\"", first(CSVFormat.DEFAULT, "a,b"));
        assertEquals("\"a\"\"b\"", first(CSVFormat.DEFAULT, "a\"b"));
        assertEquals("\"\"\"\"", first(CSVFormat.DEFAULT, "\""));
        assertEquals("\"\"\"x\"", first(CSVFormat.DEFAULT, "\"x"));
        assertEquals("\"x\"\"\"", first(CSVFormat.DEFAULT, "x\""));
        assertEquals("\"a\nb\"", first(CSVFormat.DEFAULT, "a\nb"));
        assertEquals("\"a\rb\"", first(CSVFormat.DEFAULT, "a\rb"));
        assertEquals("\"a \"", first(CSVFormat.DEFAULT, "a "));
        assertEquals("\"a\u2003\"", first(CSVFormat.DEFAULT, "a\u2003"));
        assertEquals("a\u00a0", first(CSVFormat.DEFAULT, "a\u00a0"));
        assertEquals("\"a\u0001\"", first(CSVFormat.DEFAULT, "a\u0001"));
        assertEquals("a$", first(CSVFormat.DEFAULT, "a$"));
    }

    @Test
    void testQuoteModeMinimalCommentMarker() throws IOException {
        final CSVFormat marker = builder().setCommentMarker('@').get();
        assertEquals("\"@a\"", first(marker, "@a"));
        assertEquals("a@", first(marker, "a@"));
        assertEquals("@a", first(CSVFormat.DEFAULT, "@a"));
    }

    @Test
    void testQuoteModeMinimalEscape() throws IOException {
        final CSVFormat escape = builder().setEscape('\\').get();
        assertEquals("\"a\\\\b\"", first(escape, "a\\b"));
        assertEquals("\"a\\\"b\"", first(escape, "a\"b"));
        assertEquals("abc", first(escape, "abc"));
    }

    @Test
    void testQuoteModeMinimalMultiCharacterDelimiter() throws IOException {
        final CSVFormat f = builder().setDelimiter("||").get();
        assertEquals("\"a||b\"", first(f, "a||b"));
        assertEquals("a|b", first(f, "a|b"));
        assertEquals("\"a|\"", first(f, "a|"));
        assertEquals("|a", first(f, "|a"));
        assertEquals("\"|\"", first(f, "|"));
        assertEquals("\"a||\"", first(f, "a||"));
        assertEquals("a|b|c", first(f, "a|b|c"));
    }

    @Test
    void testQuoteModeAll() throws IOException {
        final CSVFormat all = builder().setQuoteMode(QuoteMode.ALL).get();
        assertEquals("\"abc\"", first(all, "abc"));
        assertEquals("\"1\"", first(all, 1));
        assertEquals("\"a\"\"b\"", first(all, "a\"b"));
        assertEquals("\"\"", first(all, ""));
        final CSVFormat nonNull = builder().setQuoteMode(QuoteMode.ALL_NON_NULL).get();
        assertEquals("\"abc\"", first(nonNull, "abc"));
        assertEquals("\"\"", first(nonNull, ""));
    }

    @Test
    void testQuoteModeNonNumeric() throws IOException {
        final CSVFormat f = builder().setQuoteMode(QuoteMode.NON_NUMERIC).get();
        assertEquals("1", first(f, 1));
        assertEquals("1.5", first(f, 1.5));
        assertEquals("\"1\"", first(f, "1"));
        assertEquals("\"abc\"", first(f, "abc"));
        assertEquals("\"a\"\"b\"", first(f, "a\"b"));
        assertEquals("\"true\"", first(f, true));
    }

    @Test
    void testQuoteModeNone() throws IOException {
        final CSVFormat f = builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("a\\,b", first(f, "a,b"));
        assertEquals("a\\\"b", first(f, "a\"b"));
        assertEquals("a\\nb", first(f, "a\nb"));
        assertEquals("abc", first(f, "abc"));
    }

    @Test
    void testQuoteModeNullBehavesAsMinimal() throws IOException {
        final CSVFormat minimal = builder().setQuoteMode(QuoteMode.MINIMAL).get();
        for (final String s : new String[] { "abc", "a,b", " a", "", "a\"b", "a " }) {
            assertEquals(first(minimal, s), first(CSVFormat.DEFAULT, s), "'" + s + "'");
        }
    }

    @Test
    void testCustomQuoteCharacter() throws IOException {
        final CSVFormat f = builder().setQuote('\'').get();
        assertEquals("'a''b'", first(f, "a'b"));
        assertEquals("a\"b", first(f, "a\"b"));
        assertEquals("'a,b'", first(f, "a,b"));
    }

    @Test
    void testPrintWithEscapes() throws IOException {
        final CSVFormat f = builder().setQuote(null).setEscape('\\').get();
        assertEquals("abc", first(f, "abc"));
        assertEquals("a\\,b", first(f, "a,b"));
        assertEquals("a\\nb", first(f, "a\nb"));
        assertEquals("a\\rb", first(f, "a\rb"));
        assertEquals("a\\\\b", first(f, "a\\b"));
        assertEquals("a\"b", first(f, "a\"b"));
        assertEquals(",a\\,b", later(f, "a,b"));
        assertEquals("\\,", first(f, ","));
        assertEquals("a\\,", first(f, "a,"));
        assertEquals("", first(f, ""));
        assertEquals("a\\,\\,b", first(f, "a,,b"));
    }

    @Test
    void testPrintWithEscapesCommentMarkerOnlyAtStart() throws IOException {
        final CSVFormat f = builder().setQuote(null).setEscape('\\').setCommentMarker('#').get();
        assertEquals("\\#a", first(f, "#a"));
        assertEquals("a#", first(f, "a#"));
        assertEquals("\\##", first(f, "##"));
    }

    @Test
    void testPrintWithEscapesQuoteCharacterWhenQuoteSet() throws IOException {
        final CSVFormat f = builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').setQuote('\'').get();
        assertEquals("a\\'b", first(f, "a'b"));
    }

    @Test
    void testPrintWithEscapesMultiCharacterDelimiter() throws IOException {
        final CSVFormat f = builder().setQuote(null).setEscape('\\').setDelimiter("||").get();
        assertEquals("a\\|\\|b", first(f, "a||b"));
        assertEquals("a|b", first(f, "a|b"));
        assertEquals("a\\|", first(f, "a|"));
        assertEquals("\\|", first(f, "|"));
        assertEquals("a\\|\\|", first(f, "a||"));
        assertEquals("\\|\\|\\|", first(f, "|||"));
    }

    @Test
    void testPrintWithEscapesDelimiterStraddle() throws IOException {
        final CSVFormat plain = builder().setQuote(null).setEscape('\\').setDelimiter("xx").get();
        assertEquals("a\\x", first(plain, "ax"));
        assertEquals("axy", first(plain, "axy"));
        final CSVFormat letters = builder().setQuote(null).setEscape('\\').setDelimiter("tt").get();
        assertEquals("at", first(letters, "at"));
        assertEquals("a\\t\\t", first(letters, "att"));
        for (final String d : new String[] { "rr", "nn", "bb", "ff" }) {
            final CSVFormat f = builder().setQuote(null).setEscape('\\').setDelimiter(d).get();
            assertEquals("a" + d.charAt(0), first(f, "a" + d.charAt(0)), d);
        }
    }

    @Test
    void testPrintWithoutQuoteAndEscape() throws IOException {
        final CSVFormat f = builder().setQuote(null).get();
        assertEquals("a,b\nc", first(f, "a,b\nc"));
        assertEquals(",a\"b", later(f, "a\"b"));
    }

    @Test
    void testPrintReaderPlain() throws IOException {
        final CSVFormat f = builder().setQuote(null).get();
        assertEquals("abc,d", first(f, new StringReader("abc,d")));
        assertEquals(",abc", later(f, new StringReader("abc")));
        final StringWriter writer = new StringWriter();
        f.print(new StringReader("w,x"), writer, true);
        assertEquals("w,x", writer.toString());
    }

    @Test
    void testPrintReaderQuoted() throws IOException {
        assertEquals("\"a\"\"b,c\"", first(CSVFormat.DEFAULT, new StringReader("a\"b,c")));
        assertEquals(",\"x\"", later(CSVFormat.DEFAULT, new StringReader("x")));
        assertEquals("\"\"", first(CSVFormat.DEFAULT, new StringReader("")));
        final CSVFormat escape = builder().setEscape('\\').get();
        assertEquals("\"a\\\\b\"", first(escape, new StringReader("a\\b")));
        assertEquals("\"a\"\"b\"", first(escape, new StringReader("a\"b")));
        final CSVFormat none = builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("a\\\"b\\,c", first(none, new StringReader("a\"b,c")));
    }

    @Test
    void testPrintReaderEscaped() throws IOException {
        final CSVFormat f = builder().setQuote(null).setEscape('\\').setCommentMarker('#').get();
        assertEquals("abc", first(f, new StringReader("abc")));
        assertEquals("a\\,b", first(f, new StringReader("a,b")));
        assertEquals("a\\nb\\rc", first(f, new StringReader("a\nb\rc")));
        assertEquals("a\\\\b", first(f, new StringReader("a\\b")));
        assertEquals("\\#a", first(f, new StringReader("#a")));
        assertEquals("a#", first(f, new StringReader("a#")));
        assertEquals("", first(f, new StringReader("")));
        assertEquals(",\\,", later(f, new StringReader(",")));
    }

    @Test
    void testPrintReaderEscapedQuoteCharacter() throws IOException {
        final CSVFormat f = builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("a\\\"b", first(f, new StringReader("a\"b")));
    }

    @Test
    void testPrintReaderEscapedMultiCharacterDelimiter() throws IOException {
        final CSVFormat f = builder().setQuote(null).setEscape('\\').setDelimiter("||").get();
        assertEquals("a\\|\\|b", first(f, new StringReader("a||b")));
        assertEquals("a|b", first(f, new StringReader("a|b")));
        assertEquals("a\\|", first(f, new StringReader("a|")));
        assertEquals("\\|", first(f, new StringReader("|")));
        assertEquals("a\\|\\|", first(f, new StringReader("a||")));
        final CSVFormat plain = builder().setQuote(null).setEscape('\\').setDelimiter("xx").get();
        assertEquals("a\\x", first(plain, new StringReader("ax")));
        assertEquals("axy", first(plain, new StringReader("axy")));
        final CSVFormat letters = builder().setQuote(null).setEscape('\\').setDelimiter("tt").get();
        assertEquals("at", first(letters, new StringReader("at")));
    }

    @Test
    void testPrintInputStream() throws IOException {
        final byte[] bytes = "hello".getBytes(StandardCharsets.UTF_8);
        assertEquals("\"aGVsbG8=\"", first(CSVFormat.DEFAULT, new ByteArrayInputStream(bytes)));
        assertEquals(",\"aGVsbG8=\"", later(CSVFormat.DEFAULT, new ByteArrayInputStream(bytes)));
        assertEquals("aGVsbG8=", first(builder().setQuote(null).get(), new ByteArrayInputStream(bytes)));
        assertEquals(";aGVsbG8=", later(builder().setQuote(null).setDelimiter(';').get(), new ByteArrayInputStream(bytes)));
        assertEquals("\"\"", first(CSVFormat.DEFAULT, new ByteArrayInputStream(new byte[0])));
    }

    @Test
    void testPrintln() throws IOException {
        final StringBuilder sb = new StringBuilder();
        CSVFormat.DEFAULT.println(sb);
        assertEquals("\r\n", sb.toString());
        final StringBuilder trailing = new StringBuilder();
        builder().setTrailingDelimiter(true).get().println(trailing);
        assertEquals(",\r\n", trailing.toString());
        final StringBuilder none = new StringBuilder();
        builder().setRecordSeparator((String) null).get().println(none);
        assertEquals("", none.toString());
        final StringBuilder both = new StringBuilder();
        builder().setRecordSeparator((String) null).setTrailingDelimiter(true).get().println(both);
        assertEquals(",", both.toString());
    }

    @Test
    void testPrintRecordAppendable() throws IOException {
        final StringBuilder sb = new StringBuilder();
        CSVFormat.DEFAULT.printRecord(sb, "a", null, "b c", 1);
        assertEquals("a,,b c,1\r\n", sb.toString());
        final StringBuilder empty = new StringBuilder();
        CSVFormat.DEFAULT.printRecord(empty);
        assertEquals("\r\n", empty.toString());
        final StringBuilder trailing = new StringBuilder();
        builder().setTrailingDelimiter(true).get().printRecord(trailing, "a", "b");
        assertEquals("a,b,\r\n", trailing.toString());
        final StringBuilder nullFirst = new StringBuilder();
        CSVFormat.DEFAULT.printRecord(nullFirst, null, "b");
        assertEquals("\"\",b\r\n", nullFirst.toString());
    }

    @Test
    void testFormat() {
        assertEquals("a,b", CSVFormat.DEFAULT.format("a", "b"));
        assertEquals("a,\"b,c\",", CSVFormat.DEFAULT.format("a", "b,c", null));
        assertEquals("1;2", builder().setDelimiter(';').setRecordSeparator('\n').get().format(1, 2));
        assertEquals("a,b", builder().setRecordSeparator((String) null).get().format("a", "b"));
        assertEquals("a,b,", builder().setTrailingDelimiter(true).get().format("a", "b"));
        assertEquals("a", builder().setRecordSeparator("--").get().format("a"));
        assertEquals("", CSVFormat.DEFAULT.format());
    }

    @Test
    void testPrinterFactories(@TempDir final Path dir) throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = CSVFormat.DEFAULT.print(sb)) {
            printer.printRecord("a", "b");
        }
        assertEquals("a,b\r\n", sb.toString());
        final Path path = dir.resolve("out.csv");
        try (CSVPrinter printer = CSVFormat.DEFAULT.print(path, StandardCharsets.UTF_8)) {
            printer.printRecord("\u00e9", "b");
        }
        assertEquals("\u00e9,b\r\n", new String(Files.readAllBytes(path), StandardCharsets.UTF_8));
        final java.io.File file = dir.resolve("out2.csv").toFile();
        try (CSVPrinter printer = CSVFormat.DEFAULT.print(file, StandardCharsets.UTF_8)) {
            printer.printRecord("x");
        }
        assertEquals("x\r\n", new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8));
    }

    @Test
    void testPrinterWritesHeaderToFile(@TempDir final Path dir) throws IOException {
        final Path path = dir.resolve("h.csv");
        try (CSVPrinter printer = builder().setHeader("h1", "h2").get().print(path, StandardCharsets.UTF_8)) {
            printer.printRecord(1, 2);
        }
        assertEquals("h1,h2\r\n1,2\r\n", new String(Files.readAllBytes(path), StandardCharsets.UTF_8));
    }

    @Test
    void testPrintToSystemOut() throws IOException {
        final PrintStream original = System.out;
        final ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(captured, true, "UTF-8"));
            final CSVPrinter printer = CSVFormat.DEFAULT.printer();
            printer.printRecord("a", "b");
            printer.flush();
        } finally {
            System.setOut(original);
        }
        assertEquals("a,b\r\n", new String(captured.toByteArray(), StandardCharsets.UTF_8));
    }

    @Test
    void testParseReader() throws IOException {
        try (CSVParser parser = CSVFormat.DEFAULT.parse(new StringReader("a,b\n"))) {
            assertEquals(Arrays.asList("a", "b"), parser.getRecords().get(0).toList());
        }
    }

    // ------------------------------------------------------- deprecated withX

    @Test
    void testDeprecatedWithMethods() {
        final CSVFormat d = CSVFormat.DEFAULT;
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, d.withAllowDuplicateHeaderNames().getDuplicateHeaderMode());
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, d.withAllowDuplicateHeaderNames(true).getDuplicateHeaderMode());
        assertEquals(DuplicateHeaderMode.ALLOW_EMPTY, d.withAllowDuplicateHeaderNames(false).getDuplicateHeaderMode());
        assertTrue(d.withAllowMissingColumnNames().getAllowMissingColumnNames());
        assertTrue(d.withAllowMissingColumnNames(true).getAllowMissingColumnNames());
        assertFalse(CSVFormat.EXCEL.withAllowMissingColumnNames(false).getAllowMissingColumnNames());
        assertTrue(d.withAutoFlush(true).getAutoFlush());
        assertFalse(d.withAutoFlush(true).withAutoFlush(false).getAutoFlush());
        assertEquals(Character.valueOf('#'), d.withCommentMarker('#').getCommentMarker());
        assertEquals(Character.valueOf('%'), d.withCommentMarker(Character.valueOf('%')).getCommentMarker());
        assertEquals(";", d.withDelimiter(';').getDelimiterString());
        assertEquals(Character.valueOf('\\'), d.withEscape('\\').getEscapeCharacter());
        assertEquals(Character.valueOf('/'), d.withEscape(Character.valueOf('/')).getEscapeCharacter());
        assertArrayEquals(new String[0], d.withFirstRecordAsHeader().getHeader());
        assertTrue(d.withFirstRecordAsHeader().getSkipHeaderRecord());
        assertArrayEquals(new String[] { "FIRST", "SECOND" }, d.withHeader(Header.class).getHeader());
        assertArrayEquals(new String[] { "x", "y" }, d.withHeader("x", "y").getHeader());
        assertArrayEquals(new String[] { "1", null }, d.withHeaderComments(1, null).getHeaderComments());
        assertTrue(CSVFormat.EXCEL.withIgnoreEmptyLines().getIgnoreEmptyLines());
        assertFalse(d.withIgnoreEmptyLines(false).getIgnoreEmptyLines());
        assertTrue(d.withIgnoreHeaderCase().getIgnoreHeaderCase());
        assertFalse(d.withIgnoreHeaderCase(false).getIgnoreHeaderCase());
        assertTrue(d.withIgnoreSurroundingSpaces().getIgnoreSurroundingSpaces());
        assertTrue(d.withIgnoreSurroundingSpaces(true).getIgnoreSurroundingSpaces());
        assertEquals("N", d.withNullString("N").getNullString());
        assertEquals(Character.valueOf('\''), d.withQuote('\'').getQuoteCharacter());
        assertEquals(Character.valueOf('`'), d.withQuote(Character.valueOf('`')).getQuoteCharacter());
        assertNull(d.withQuote(null).getQuoteCharacter());
        assertEquals(QuoteMode.ALL, d.withQuoteMode(QuoteMode.ALL).getQuoteMode());
        assertEquals("\n", d.withRecordSeparator('\n').getRecordSeparator());
        assertEquals("--", d.withRecordSeparator("--").getRecordSeparator());
        assertTrue(d.withSkipHeaderRecord().getSkipHeaderRecord());
        assertFalse(d.withSkipHeaderRecord(true).withSkipHeaderRecord(false).getSkipHeaderRecord());
        assertEquals(System.lineSeparator(), d.withSystemRecordSeparator().getRecordSeparator());
        assertTrue(d.withTrailingDelimiter().getTrailingDelimiter());
        assertFalse(d.withTrailingDelimiter(false).getTrailingDelimiter());
        assertTrue(d.withTrim().getTrim());
        assertFalse(d.withTrim(true).withTrim(false).getTrim());
    }

    @Test
    void testDeprecatedWithHeaderFromResultSet() throws SQLException {
        try (Connection c = connection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery("SELECT ID, NAME FROM T")) {
            assertArrayEquals(new String[] { "ID", "NAME" }, CSVFormat.DEFAULT.withHeader(rs).getHeader());
            assertArrayEquals(new String[] { "ID", "NAME" }, CSVFormat.DEFAULT.withHeader(rs.getMetaData()).getHeader());
        }
    }

    // ---------------------------------------------------------- serialization

    @Test
    void testSerialization() throws IOException, ClassNotFoundException {
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(FULL);
        }
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            final CSVFormat copy = (CSVFormat) in.readObject();
            assertEquals(FULL, copy);
            assertEquals("'N'", first(copy, null));
            // the transient write lock must be re-created
            assertEquals("'a';'b';", copy.builder().setHeader((String[]) null).setHeaderComments((String[]) null).get().format("a", "b"));
        }
    }

    @Test
    void testAllPredefinedFormatsAreSerializable() throws IOException, ClassNotFoundException {
        for (final CSVFormat.Predefined p : CSVFormat.Predefined.values()) {
            final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
                out.writeObject(p.getFormat());
            }
            try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
                assertEquals(p.getFormat(), in.readObject(), p.name());
            }
        }
    }

    @Test
    void testRoundTripThroughParser() throws IOException {
        final List<List<String>> rows = Arrays.asList(Arrays.asList("a", "b,c", "d\"e"), Arrays.asList("", " x ", "line\nbreak"));
        final StringBuilder sb = new StringBuilder();
        try (CSVPrinter printer = CSVFormat.DEFAULT.print(sb)) {
            for (final List<String> row : rows) {
                printer.printRecord(row);
            }
        }
        try (CSVParser parser = CSVFormat.DEFAULT.parse(new StringReader(sb.toString()))) {
            assertEquals(rows, parser.getRecords().stream().map(CSVRecord::toList).collect(Collectors.toList()));
        }
    }

    @Test
    void testGeneratedQuotedNullStringParticipatesInEquality() {
        final CSVFormat withoutQuotedNull = CSVFormat.newFormat(',').builder().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_ALL).get();
        final CSVFormat withQuotedNull = withoutQuotedNull.builder().setQuote((Character) null).get();
        assertDiffers("quotedNullString", withoutQuotedNull, withQuotedNull);
    }

    @Test
    void testPrintReaderEscapedThreeCharacterDelimiterStraddle() throws IOException {
        final CSVFormat f = builder().setQuote(null).setEscape('\\').setDelimiter("|||").get();
        assertEquals("x\\|\\|", first(f, new StringReader("x||")));
        assertEquals("x\\|", first(f, new StringReader("x|")));
        assertEquals("x\\|\\|\\|", first(f, new StringReader("x|||")));
        assertEquals("x\\|\\|", first(f, "x||"));
    }

    @Test
    void testDeserializingInvalidFormatFails() throws IOException {
        final CSVFormat valid = CSVFormat.DEFAULT.builder().setDelimiter("~").setQuote('Q').get();
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(valid);
        }
        // patch the serialized delimiter "~" (UTF length 1) into "Q" so that delimiter and quote clash
        final byte[] data = bytes.toByteArray();
        int patched = 0;
        for (int i = 0; i + 2 < data.length; i++) {
            if (data[i] == 0 && data[i + 1] == 1 && data[i + 2] == '~') {
                data[i + 2] = 'Q';
                patched++;
            }
        }
        assertEquals(1, patched);
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(data))) {
            final java.io.InvalidObjectException e = assertThrows(java.io.InvalidObjectException.class, in::readObject);
            assertEquals("The quoteChar character and the delimiter cannot be the same ('Q')", e.getMessage());
            assertTrue(e.getCause() instanceof IllegalArgumentException);
        }
    }

    @Test
    void testPrintToPathFailureClosesWriterAndReportsCloseFailure(@TempDir final Path dir) {
        final StringBuilder comment = new StringBuilder();
        for (int i = 0; i < 9000; i++) {
            comment.append('\u00e9');
        }
        final CSVFormat format = builder().setCommentMarker('#').setHeaderComments(comment.toString()).get();
        final IOException e = assertThrows(IOException.class, () -> format.print(dir.resolve("fail.csv"), StandardCharsets.US_ASCII));
        assertEquals(1, e.getSuppressed().length);
    }
}
