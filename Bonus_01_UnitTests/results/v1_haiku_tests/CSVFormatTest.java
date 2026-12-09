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
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CSVFormatTest {

    enum Column {
        ID, NAME
    }

    private static CSVFormat.Builder defaults() {
        return CSVFormat.DEFAULT.builder();
    }

    @Test
    void testDefaultFormatProperties() {
        final CSVFormat f = CSVFormat.DEFAULT;
        assertEquals(',', f.getDelimiter());
        assertEquals(",", f.getDelimiterString());
        assertEquals(Character.valueOf('"'), f.getQuoteCharacter());
        assertEquals("\r\n", f.getRecordSeparator());
        assertTrue(f.getIgnoreEmptyLines());
        assertTrue(f.getAllowDuplicateHeaderNames());
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, f.getDuplicateHeaderMode());
        assertNull(f.getQuoteMode());
        assertNull(f.getCommentMarker());
        assertNull(f.getEscapeCharacter());
        assertNull(f.getNullString());
        assertNull(f.getHeader());
        assertNull(f.getHeaderComments());
        assertFalse(f.getAutoFlush());
        assertFalse(f.getAllowMissingColumnNames());
        assertFalse(f.getIgnoreHeaderCase());
        assertFalse(f.getIgnoreSurroundingSpaces());
        assertFalse(f.getLenientEof());
        assertFalse(f.getTrailingData());
        assertFalse(f.getTrailingDelimiter());
        assertFalse(f.getSkipHeaderRecord());
        assertFalse(f.getTrim());
        assertEquals(0, f.getMaxRows());
        assertFalse(f.isCommentMarkerSet());
        assertFalse(f.isEscapeCharacterSet());
        assertFalse(f.isNullStringSet());
        assertTrue(f.isQuoteCharacterSet());
    }

    @Test
    void testRfc4180AndExcelPredefinedFlags() {
        assertFalse(CSVFormat.RFC4180.getIgnoreEmptyLines());
        assertEquals(QuoteMode.MINIMAL, CSVFormat.RFC4180.builder().setQuoteMode(QuoteMode.MINIMAL).get().getQuoteMode());
        assertFalse(CSVFormat.EXCEL.getIgnoreEmptyLines());
        assertTrue(CSVFormat.EXCEL.getAllowMissingColumnNames());
        assertTrue(CSVFormat.EXCEL.getTrailingData());
        assertTrue(CSVFormat.EXCEL.getLenientEof());
    }

    @Test
    void testMysqlAndTdfPredefinedFormats() {
        final CSVFormat mysql = CSVFormat.MYSQL;
        assertEquals('\t', mysql.getDelimiter());
        assertEquals(Character.valueOf('\\'), mysql.getEscapeCharacter());
        assertNull(mysql.getQuoteCharacter());
        assertEquals("\\N", mysql.getNullString());
        assertEquals(QuoteMode.ALL_NON_NULL, mysql.getQuoteMode());
        assertEquals("\n", mysql.getRecordSeparator());
        assertFalse(mysql.getIgnoreEmptyLines());
        assertTrue(CSVFormat.TDF.getIgnoreSurroundingSpaces());
        assertEquals('\t', CSVFormat.TDF.getDelimiter());
    }

    @Test
    void testPredefinedEnumMapsToConstants() {
        assertSame(CSVFormat.DEFAULT, CSVFormat.Predefined.Default.getFormat());
        assertSame(CSVFormat.EXCEL, CSVFormat.Predefined.Excel.getFormat());
        assertSame(CSVFormat.MYSQL, CSVFormat.Predefined.MySQL.getFormat());
        assertSame(CSVFormat.ORACLE, CSVFormat.Predefined.Oracle.getFormat());
        assertSame(CSVFormat.RFC4180, CSVFormat.Predefined.RFC4180.getFormat());
        assertSame(CSVFormat.TDF, CSVFormat.Predefined.TDF.getFormat());
        assertSame(CSVFormat.POSTGRESQL_CSV, CSVFormat.Predefined.PostgreSQLCsv.getFormat());
        assertSame(CSVFormat.POSTGRESQL_TEXT, CSVFormat.Predefined.PostgreSQLText.getFormat());
        assertSame(CSVFormat.MONGODB_CSV, CSVFormat.Predefined.MongoDBCsv.getFormat());
        assertSame(CSVFormat.MONGODB_TSV, CSVFormat.Predefined.MongoDBTsv.getFormat());
        assertSame(CSVFormat.INFORMIX_UNLOAD, CSVFormat.Predefined.InformixUnload.getFormat());
        assertSame(CSVFormat.INFORMIX_UNLOAD_CSV, CSVFormat.Predefined.InformixUnloadCsv.getFormat());
        assertEquals(12, CSVFormat.Predefined.values().length);
    }

    @Test
    void testValueOfReturnsPredefinedFormat() {
        assertSame(CSVFormat.EXCEL, CSVFormat.valueOf("Excel"));
        assertThrows(IllegalArgumentException.class, () -> CSVFormat.valueOf("Nope"));
    }

    @Test
    void testNewFormatHasOnlyDelimiter() {
        final CSVFormat f = CSVFormat.newFormat(';');
        assertEquals(';', f.getDelimiter());
        assertNull(f.getQuoteCharacter());
        assertNull(f.getRecordSeparator());
        assertFalse(f.getIgnoreEmptyLines());
    }

    @Test
    void testBuilderCreateEqualsDefault() {
        assertEquals(CSVFormat.DEFAULT, CSVFormat.Builder.create().build());
        assertEquals(CSVFormat.DEFAULT, CSVFormat.Builder.create().get());
    }

    @Test
    void testBuilderFromExistingFormatKeepsAllFields() {
        final CSVFormat source = CSVFormat.EXCEL.builder().setHeader("a", "b").setHeaderComments("h")
                .setCommentMarker('#').setEscape('\\').setNullString("N").setQuoteMode(QuoteMode.ALL)
                .setMaxRows(3).setTrim(true).setTrailingDelimiter(true).setSkipHeaderRecord(true)
                .setIgnoreHeaderCase(true).setAutoFlush(true).setRecordSeparator("\n").get();
        final CSVFormat copy = source.builder().get();
        assertNotSame(source, copy);
        assertEquals(source, copy);
        assertArrayEquals(new String[] { "a", "b" }, copy.getHeader());
        assertEquals(3, copy.getMaxRows());
        assertTrue(copy.getTrim());
        assertTrue(copy.getAutoFlush());
    }

    @Test
    void testSetDelimiterRejectsEmptyAndLineBreaks() {
        final IllegalArgumentException empty = assertThrows(IllegalArgumentException.class, () -> defaults().setDelimiter(""));
        assertEquals("The delimiter cannot be empty", empty.getMessage());
        final IllegalArgumentException lb = assertThrows(IllegalArgumentException.class, () -> defaults().setDelimiter("a\rb"));
        assertEquals("The delimiter cannot be a line break", lb.getMessage());
        assertThrows(IllegalArgumentException.class, () -> defaults().setDelimiter('\n'));
    }

    @Test
    void testSetMultiCharDelimiter() {
        final CSVFormat f = defaults().setDelimiter("||").get();
        assertEquals("||", f.getDelimiterString());
        assertEquals('|', f.getDelimiter());
    }

    @Test
    void testSetQuoteEscapeAndCommentRejectLineBreaks() {
        final IllegalArgumentException q = assertThrows(IllegalArgumentException.class, () -> defaults().setQuote('\n'));
        assertEquals("The quoteCharacter cannot be a line break", q.getMessage());
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> defaults().setEscape('\r'));
        assertEquals("The escape character cannot be a line break", e.getMessage());
        final IllegalArgumentException c = assertThrows(IllegalArgumentException.class, () -> defaults().setCommentMarker('\n'));
        assertEquals("The comment start marker character cannot be a line break", c.getMessage());
    }

    @Test
    void testNullQuoteAndEscapeAreAccepted() {
        final CSVFormat f = defaults().setQuote((Character) null).setEscape((Character) null).get();
        assertNull(f.getQuoteCharacter());
        assertNull(f.getEscapeCharacter());
        assertFalse(f.isQuoteCharacterSet());
        assertFalse(f.isEscapeCharacterSet());
    }

    @Test
    void testSetRecordSeparatorFromChar() {
        assertEquals("\r", defaults().setRecordSeparator('\r').get().getRecordSeparator());
    }

    @Test
    void testSetDuplicateHeaderModeRejectsNull() {
        final NullPointerException e = assertThrows(NullPointerException.class, () -> defaults().setDuplicateHeaderMode(null));
        assertEquals("duplicateHeaderMode", e.getMessage());
    }

    @Test
    void testAllowDuplicateHeaderNamesMapsToModes() {
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, defaults().setAllowDuplicateHeaderNames(true).get().getDuplicateHeaderMode());
        final CSVFormat f = defaults().setAllowDuplicateHeaderNames(false).get();
        assertEquals(DuplicateHeaderMode.ALLOW_EMPTY, f.getDuplicateHeaderMode());
        assertFalse(f.getAllowDuplicateHeaderNames());
    }

    @Test
    void testValidationQuoteEqualsDelimiter() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> defaults().setQuote(',').get());
        assertEquals("The quoteChar character and the delimiter cannot be the same (',')", e.getMessage());
    }

    @Test
    void testValidationEscapeEqualsDelimiter() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> defaults().setEscape(',').get());
        assertEquals("The escape character and the delimiter cannot be the same (',')", e.getMessage());
    }

    @Test
    void testValidationCommentEqualsDelimiter() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> defaults().setCommentMarker(',').get());
        assertEquals("The comment start character and the delimiter cannot be the same (',')", e.getMessage());
    }

    @Test
    void testValidationCommentEqualsQuote() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> defaults().setQuote('#').setCommentMarker('#').get());
        assertEquals("The comment start character and the quoteChar cannot be the same ('#')", e.getMessage());
    }

    @Test
    void testValidationCommentEqualsEscape() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> defaults().setEscape('#').setCommentMarker('#').get());
        assertEquals("The comment start and the escape character cannot be the same ('#')", e.getMessage());
    }

    @Test
    void testValidationNoneModeNeedsEscape() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> defaults().setQuoteMode(QuoteMode.NONE).get());
        assertEquals("Quote mode set to NONE but no escape character is set", e.getMessage());
    }

    @Test
    void testValidationDuplicateHeadersDisallowed() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> defaults().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).setHeader("a", "a").get());
        assertEquals("The header contains a duplicate name: \"a\" in [a, a]. If this is valid then use CSVFormat.Builder.setDuplicateHeaderMode().",
                e.getMessage());
    }

    @Test
    void testValidationBlankDuplicatesAllowedOnlyWithAllowEmpty() {
        final CSVFormat f = defaults().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).setHeader("", " ", "a").get();
        assertEquals(3, f.getHeader().length);
        assertThrows(IllegalArgumentException.class,
                () -> defaults().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).setHeader("a", "a").get());
        assertThrows(IllegalArgumentException.class,
                () -> defaults().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).setHeader("", "").get());
    }

    @Test
    void testEqualsAndHashCodeForEqualFormats() {
        final CSVFormat a = CSVFormat.DEFAULT.builder().get();
        assertEquals(CSVFormat.DEFAULT, a);
        assertEquals(CSVFormat.DEFAULT.hashCode(), a.hashCode());
        assertEquals(CSVFormat.DEFAULT, CSVFormat.DEFAULT);
        assertNotEquals(CSVFormat.DEFAULT, null);
        assertNotEquals(CSVFormat.DEFAULT, "CSVFormat");
    }

    @Test
    void testEqualsDistinguishesEachField() {
        final List<Function<CSVFormat.Builder, CSVFormat.Builder>> mutators = Arrays.asList(
                b -> b.setAllowMissingColumnNames(true),
                b -> b.setAutoFlush(true),
                b -> b.setCommentMarker('#'),
                b -> b.setDelimiter(';'),
                b -> b.setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY),
                b -> b.setEscape('\\'),
                b -> b.setHeader("h"),
                b -> b.setHeaderComments("c"),
                b -> b.setIgnoreEmptyLines(false),
                b -> b.setIgnoreHeaderCase(true),
                b -> b.setIgnoreSurroundingSpaces(true),
                b -> b.setLenientEof(true),
                b -> b.setMaxRows(2),
                b -> b.setNullString("N"),
                b -> b.setQuote('\''),
                b -> b.setQuoteMode(QuoteMode.ALL),
                b -> b.setRecordSeparator("\n"),
                b -> b.setSkipHeaderRecord(true),
                b -> b.setTrailingData(true),
                b -> b.setTrailingDelimiter(true),
                b -> b.setTrim(true));
        for (final Function<CSVFormat.Builder, CSVFormat.Builder> mutator : mutators) {
            final CSVFormat changed = mutator.apply(CSVFormat.DEFAULT.builder()).get();
            assertNotEquals(CSVFormat.DEFAULT, changed);
            assertNotEquals(CSVFormat.DEFAULT.hashCode(), changed.hashCode());
        }
    }

    @Test
    void testToStringContainsKeyFields() {
        final String s = CSVFormat.DEFAULT.toString();
        assertTrue(s.contains("Delimiter=<,>"), s);
        assertTrue(s.contains("QuoteChar=<\">"), s);
        assertTrue(s.contains("EmptyLines:ignored"), s);
        assertTrue(s.contains("SkipHeaderRecord:false"), s);
        final String mysql = CSVFormat.MYSQL.toString();
        assertTrue(mysql.contains("Escape=<\\>"), mysql);
        assertTrue(mysql.contains("QuoteMode=<ALL_NON_NULL>"), mysql);
        assertTrue(mysql.contains("NullString=<\\N>"), mysql);
        assertFalse(mysql.contains("QuoteChar"), mysql);
    }

    @Test
    void testFormatMinimalQuoting() {
        assertEquals("a,\"b,c\",\"d\"\"e\",\"f\ng\",\" lead\",\"trail \",",
                CSVFormat.DEFAULT.format("a", "b,c", "d\"e", "f\ng", " lead", "trail ", ""));
    }

    @Test
    void testFormatEmptyAndNullFirstValueAreQuoted() {
        assertEquals("\"\"", CSVFormat.DEFAULT.format(""));
        assertEquals("\"\"", CSVFormat.DEFAULT.format((Object) null));
        assertEquals("a,", CSVFormat.DEFAULT.format("a", ""));
    }

    @Test
    void testFormatNumbersAndObjects() {
        assertEquals("42", CSVFormat.DEFAULT.format(42));
        assertEquals("sb", CSVFormat.DEFAULT.format(new StringBuilder("sb")));
    }

    @Test
    void testFormatQuoteModeAll() {
        assertEquals("\"a\",\"1\"", CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.ALL).get().format("a", 1));
    }

    @Test
    void testFormatQuoteModeAllNonNull() {
        assertEquals("\"a\",", CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.ALL_NON_NULL).get().format("a", null));
    }

    @Test
    void testFormatQuoteModeNonNumeric() {
        assertEquals("\"a\",1,2.5", CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.NON_NUMERIC).get().format("a", 1, 2.5));
    }

    @Test
    void testFormatQuoteModeNoneWithEscape() {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("a\\,b,c\\\"d", f.format("a,b", "c\"d"));
    }

    @Test
    void testFormatEscapeWithoutQuoteEscapesLineBreaks() {
        final CSVFormat f = defaults().setQuote((Character) null).setEscape('\\').get();
        assertEquals("a\\,b\\nc\\r", f.format("a,b\nc\r"));
    }

    @Test
    void testFormatEscapeCharacterAndQuoteWhenQuoting() {
        final CSVFormat f = CSVFormat.DEFAULT.withEscape('\\');
        assertEquals("\"a\\\"b\"", f.format("a\"b"));
    }

    @Test
    void testFormatEscapesCommentMarkerAtStartOfValue() {
        final CSVFormat f = defaults().setQuote((Character) null).setEscape('\\').setCommentMarker('#').get();
        assertEquals("\\#a", f.format("#a"));
    }

    @Test
    void testFormatMinimalQuotesCommentMarkerAtStart() {
        assertEquals("\"#x\"", CSVFormat.DEFAULT.withCommentMarker('#').format("#x"));
    }

    @Test
    void testFormatStraddlingMultiCharDelimiterIsEscaped() {
        final CSVFormat f = defaults().setDelimiter("||").setQuote((Character) null).setEscape('\\').get();
        assertEquals("a\\|\\|b", f.format("a||b"));
    }

    @Test
    void testFormatMultiCharDelimiterForcesQuoting() {
        final CSVFormat f = defaults().setDelimiter("||").get();
        assertEquals("\"a||b\"||c", f.format("a||b", "c"));
    }

    @Test
    void testFormatTrimOption() {
        assertEquals("a,b", CSVFormat.DEFAULT.withTrim().format(" a ", "\tb\n"));
    }

    @Test
    void testFormatNullStringWithQuoteModeAll() {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setNullString("N").setQuoteMode(QuoteMode.ALL).get();
        assertEquals("\"N\"", f.format((Object) null));
    }

    @Test
    void testFormatNullStringWithoutQuoteModeAll() {
        final CSVFormat f = CSVFormat.DEFAULT.withNullString("N");
        assertEquals("N", f.format((Object) null));
    }

    @Test
    void testFormatReaderValueQuotedAndEscapedByDoubling() {
        assertEquals("\"a\"\"b\"", CSVFormat.DEFAULT.format(new StringReader("a\"b")));
    }

    @Test
    void testFormatReaderValueWithoutQuoteIsCopiedRaw() {
        assertEquals("x,y", defaults().setQuote((Character) null).get().format(new StringReader("x,y")));
    }

    @Test
    void testFormatReaderValueWithEscapes() {
        final CSVFormat f = defaults().setQuote((Character) null).setEscape('\\').get();
        assertEquals("a\\,b", f.format(new StringReader("a,b")));
    }

    @Test
    void testFormatInputStreamValueQuotedAndRaw() {
        final byte[] bytes = "abc".getBytes(StandardCharsets.UTF_8);
        assertEquals("\"YWJj\"", CSVFormat.DEFAULT.format(new ByteArrayInputStream(bytes)));
        assertEquals("YWJj", defaults().setQuote((Character) null).get().format(new ByteArrayInputStream(bytes)));
    }

    @Test
    void testFormatPrintsTrailingDelimiter() {
        assertEquals("a,b,", CSVFormat.DEFAULT.withTrailingDelimiter().format("a", "b"));
    }

    @Test
    void testFormatWithoutRecordSeparatorDoesNotStrip() {
        assertEquals("a", CSVFormat.DEFAULT.builder().setRecordSeparator((String) null).get().format("a"));
    }

    @Test
    void testPrintRecordAppendableOverload() throws IOException {
        final StringWriter out = new StringWriter();
        CSVFormat.DEFAULT.printRecord(out, "a", "b");
        assertEquals("a,b\r\n", out.toString());
    }

    @Test
    void testPrintMethodsReturnPrinterAndWriteFiles(@TempDir final Path dir) throws IOException {
        final StringWriter sw = new StringWriter();
        try (CSVPrinter printer = CSVFormat.DEFAULT.print(sw)) {
            assertSame(sw, printer.getOut());
            printer.printRecord("x");
        }
        assertEquals("x\r\n", sw.toString());

        final Path file = dir.resolve("out.csv");
        try (CSVPrinter printer = CSVFormat.DEFAULT.print(file, StandardCharsets.UTF_8)) {
            printer.printRecord("a", "b");
        }
        assertEquals("a,b\r\n", new String(Files.readAllBytes(file), StandardCharsets.UTF_8));

        final Path file2 = dir.resolve("out2.csv");
        try (CSVPrinter printer = CSVFormat.DEFAULT.print(file2.toFile(), StandardCharsets.UTF_8)) {
            printer.printRecord("c");
        }
        assertEquals("c\r\n", new String(Files.readAllBytes(file2), StandardCharsets.UTF_8));
    }

    @Test
    void testParseReturnsParserForReader() throws IOException {
        try (CSVParser parser = CSVFormat.DEFAULT.parse(new StringReader("a,b\n"))) {
            assertEquals(1, parser.getRecords().size());
        }
    }

    @Test
    void testUseRowAndMaxRows() {
        assertEquals(0, CSVFormat.DEFAULT.getMaxRows());
        assertTrue(CSVFormat.DEFAULT.useRow(Long.MAX_VALUE));
        final CSVFormat f = defaults().setMaxRows(2).get();
        assertTrue(f.useRow(2));
        assertFalse(f.useRow(3));
    }

    @Test
    void testStaticTrimOfCharSequence() {
        assertEquals("x", CSVFormat.trim(new StringBuilder("  x\t")).toString());
        assertEquals("", CSVFormat.trim(new StringBuilder("   ")).toString());
        assertEquals("a", CSVFormat.trim((CharSequence) " a ").toString());
        final CharSequence plain = "abc";
        assertSame(plain, CSVFormat.trim(plain));
    }

    @Test
    void testInstanceTrimOfString() {
        assertEquals(" a ", CSVFormat.DEFAULT.trim(" a "));
        assertEquals("a", CSVFormat.DEFAULT.withTrim().trim(" a "));
    }

    @Test
    void testIsBlankAndToStringArrayAndClone() {
        assertTrue(CSVFormat.isBlank(null));
        assertTrue(CSVFormat.isBlank("  "));
        assertFalse(CSVFormat.isBlank("a"));
        assertNull(CSVFormat.toStringArray(null));
        assertArrayEquals(new String[] { "1", null }, CSVFormat.toStringArray(new Object[] { 1, null }));
        assertNull(CSVFormat.clone((String[]) null));
        final String[] original = { "a" };
        final String[] cloned = CSVFormat.clone(original);
        assertArrayEquals(original, cloned);
        assertNotSame(original, cloned);
    }

    @Test
    void testStaticCopy() {
        assertNull(CSVFormat.copy(null));
        final CSVFormat copy = CSVFormat.copy(CSVFormat.DEFAULT);
        assertEquals(CSVFormat.DEFAULT, copy);
        assertNotSame(CSVFormat.DEFAULT, copy);
    }

    @Test
    void testPackagePrivateAccessors() {
        assertArrayEquals(new char[] { ',' }, CSVFormat.DEFAULT.getDelimiterCharArray());
        assertEquals(0, CSVFormat.DEFAULT.getEscapeChar());
        assertEquals('\\', CSVFormat.MYSQL.getEscapeChar());
        assertFalse(CSVFormat.DEFAULT.useMaxRows());
    }

    @Test
    void testHeaderGetterReturnsCopy() {
        final CSVFormat f = CSVFormat.DEFAULT.withHeader("a");
        f.getHeader()[0] = "changed";
        assertArrayEquals(new String[] { "a" }, f.getHeader());
    }

    @Test
    void testWithFirstRecordAsHeader() {
        final CSVFormat f = CSVFormat.DEFAULT.withFirstRecordAsHeader();
        assertArrayEquals(new String[0], f.getHeader());
        assertTrue(f.getSkipHeaderRecord());
    }

    @Test
    void testWithHeaderFromEnum() {
        assertArrayEquals(new String[] { "ID", "NAME" }, CSVFormat.DEFAULT.withHeader(Column.class).getHeader());
    }

    @Test
    void testWithHeaderFromResultSetAndMetaData() throws SQLException {
        final ResultSetMetaData md = mock(ResultSetMetaData.class);
        when(md.getColumnCount()).thenReturn(1);
        when(md.getColumnLabel(1)).thenReturn("label");
        assertArrayEquals(new String[] { "label" }, CSVFormat.DEFAULT.withHeader(md).getHeader());

        final ResultSet rs = mock(ResultSet.class);
        when(rs.getMetaData()).thenReturn(md);
        assertArrayEquals(new String[] { "label" }, CSVFormat.DEFAULT.withHeader(rs).getHeader());

        assertNull(CSVFormat.DEFAULT.withHeader((ResultSet) null).getHeader());
        assertNull(CSVFormat.DEFAULT.withHeader((ResultSetMetaData) null).getHeader());
    }

    @Test
    void testSetHeaderFromNullMetaDataIsNull() throws SQLException {
        assertNull(defaults().setHeader((ResultSetMetaData) null).get().getHeader());
        assertNull(defaults().setHeader((ResultSet) null).get().getHeader());
    }

    @Test
    void testSetHeaderCommentsFromObjects() {
        final CSVFormat f = defaults().setHeaderComments((Object) "a", null).get();
        assertArrayEquals(new String[] { "a", null }, f.getHeaderComments());
    }

    @Test
    void testWithHeaderCommentsAndStrings() {
        assertArrayEquals(new String[] { "x" }, CSVFormat.DEFAULT.withHeaderComments("x").getHeaderComments());
        assertArrayEquals(new String[] { "y" }, defaults().setHeaderComments("y").get().getHeaderComments());
    }

    @Test
    void testWithFluentMethodsSetProperties() {
        final CSVFormat f = CSVFormat.DEFAULT
                .withAllowDuplicateHeaderNames(false)
                .withAllowMissingColumnNames(true)
                .withAutoFlush(true)
                .withCommentMarker('#')
                .withDelimiter(';')
                .withEscape('\\')
                .withIgnoreEmptyLines(false)
                .withIgnoreHeaderCase(true)
                .withIgnoreSurroundingSpaces(true)
                .withNullString("N")
                .withQuote('\'')
                .withQuoteMode(QuoteMode.MINIMAL)
                .withRecordSeparator('\n')
                .withSkipHeaderRecord(true)
                .withTrailingDelimiter(true)
                .withTrim(true);
        assertEquals(DuplicateHeaderMode.ALLOW_EMPTY, f.getDuplicateHeaderMode());
        assertTrue(f.getAllowMissingColumnNames());
        assertTrue(f.getAutoFlush());
        assertEquals(Character.valueOf('#'), f.getCommentMarker());
        assertEquals(';', f.getDelimiter());
        assertEquals(Character.valueOf('\\'), f.getEscapeCharacter());
        assertFalse(f.getIgnoreEmptyLines());
        assertTrue(f.getIgnoreHeaderCase());
        assertTrue(f.getIgnoreSurroundingSpaces());
        assertEquals("N", f.getNullString());
        assertEquals(Character.valueOf('\''), f.getQuoteCharacter());
        assertEquals(QuoteMode.MINIMAL, f.getQuoteMode());
        assertEquals("\n", f.getRecordSeparator());
        assertTrue(f.getSkipHeaderRecord());
        assertTrue(f.getTrailingDelimiter());
        assertTrue(f.getTrim());
    }

    @Test
    void testWithFluentMethodsWithDefaultArgumentsAndLimits() {
        assertTrue(CSVFormat.DEFAULT.withAllowMissingColumnNames().getAllowMissingColumnNames());
        assertTrue(CSVFormat.DEFAULT.withIgnoreEmptyLines().getIgnoreEmptyLines());
        assertTrue(CSVFormat.DEFAULT.withIgnoreHeaderCase().getIgnoreHeaderCase());
        assertTrue(CSVFormat.DEFAULT.withIgnoreSurroundingSpaces().getIgnoreSurroundingSpaces());
        assertTrue(CSVFormat.DEFAULT.withSkipHeaderRecord().getSkipHeaderRecord());
        assertTrue(CSVFormat.DEFAULT.withTrailingDelimiter().getTrailingDelimiter());
        assertTrue(CSVFormat.DEFAULT.withTrim().getTrim());
        assertEquals(Character.valueOf('#'), CSVFormat.DEFAULT.withCommentMarker(Character.valueOf('#')).getCommentMarker());
        assertEquals(Character.valueOf('\\'), CSVFormat.DEFAULT.withEscape(Character.valueOf('\\')).getEscapeCharacter());
        assertEquals(Character.valueOf('|'), CSVFormat.DEFAULT.withQuote(Character.valueOf('|')).getQuoteCharacter());
        assertEquals("\n", CSVFormat.DEFAULT.withRecordSeparator("\n").getRecordSeparator());
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, CSVFormat.DEFAULT.withAllowDuplicateHeaderNames().getDuplicateHeaderMode());
        assertTrue(CSVFormat.DEFAULT.withAllowDuplicateHeaderNames(true).getAllowDuplicateHeaderNames());
        assertTrue(CSVFormat.DEFAULT.withSystemRecordSeparator().getRecordSeparator() != null);
    }

    @ParameterizedTest
    @CsvSource({ "a,b,c", "x|y|z" })
    void testWithDelimiterParsesSameAsBuilder(final String input) throws IOException {
        final char d = input.contains("|") ? '|' : ',';
        final List<String> values = new ArrayList<>();
        try (CSVParser parser = CSVFormat.DEFAULT.withDelimiter(d).parse(new StringReader(input))) {
            values.addAll(parser.iterator().next().toList());
        }
        assertEquals(Arrays.asList(input.split(String.valueOf(d == '|' ? "\\|" : ","))), values);
    }

    @Test
    void testSerializationRoundTripKeepsFormat() throws Exception {
        final CSVFormat original = CSVFormat.EXCEL.withHeader("h1", "h2").withCommentMarker('#');
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(original);
        }
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            final CSVFormat restored = (CSVFormat) in.readObject();
            assertEquals(original, restored);
            assertEquals(original.hashCode(), restored.hashCode());
            assertEquals(original.toString(), restored.toString());
        }
    }

    @Test
    void testBuilderHeaderFromEnumAndNullHeaderClass() {
        assertArrayEquals(new String[] { "ID", "NAME" }, defaults().setHeader(Column.class).get().getHeader());
        assertNull(defaults().setHeader((Class<? extends Enum<?>>) null).get().getHeader());
    }

    @Test
    void testBuilderHeaderFromNullStringsRemainNull() {
        assertNull(defaults().setHeader((String[]) null).get().getHeader());
    }

    @Test
    void testToStringWithAllOptionsSet() {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').setQuoteMode(QuoteMode.ALL)
                .setCommentMarker('#').setNullString("N").setRecordSeparator((String) null)
                .setIgnoreSurroundingSpaces(true).setIgnoreHeaderCase(true)
                .setHeaderComments("hc").setHeader("h1").setSkipHeaderRecord(true).get();
        assertEquals("Delimiter=<,> Escape=<\\> QuoteChar=<\"> QuoteMode=<ALL> CommentStart=<#> NullString=<N> "
                + "EmptyLines:ignored SurroundingSpaces:ignored IgnoreHeaderCase:ignored SkipHeaderRecord:true "
                + "HeaderComments:[hc] Header:[h1]", f.toString());
    }

    @Test
    void testQuotedNullStringUsesDefaultOrConfiguredQuote() {
        final CSVFormat noQuote = defaults().setQuote((Character) null).setNullString("N").setQuoteMode(QuoteMode.ALL).get();
        assertEquals("\"N\"", noQuote.format((Object) null));
        final CSVFormat singleQuote = defaults().setQuote('\'').setNullString("N").setQuoteMode(QuoteMode.ALL).get();
        assertEquals("'N'", singleQuote.format((Object) null));
    }

    @Test
    void testMinimalQuotingCharacterBoundary() {
        assertEquals("$a", CSVFormat.DEFAULT.format("$a"));
        assertEquals("\"!a\"", CSVFormat.DEFAULT.format("!a"));
        assertEquals("\"#a\"", CSVFormat.DEFAULT.format("#a"));
    }

    @Test
    void testTrimReturnsSameInstanceWhenNothingToTrim() {
        final StringBuilder sb = new StringBuilder("abc");
        assertSame(sb, CSVFormat.trim((CharSequence) sb));
        assertEquals("b", CSVFormat.trim((CharSequence) new StringBuilder(" b ")).toString());
    }


    @Test
    void testReaderValueWithStraddlingMultiCharDelimiterIsEscaped() {
        final CSVFormat f = defaults().setDelimiter("||").setQuote((Character) null).setEscape('\\').get();
        assertEquals("a\\|\\|b", f.format(new StringReader("a||b")));
    }

    @Test
    void testReaderValueWithCommentMarkerAndLineBreaks() {
        final CSVFormat f = defaults().setQuote((Character) null).setEscape('\\').setCommentMarker('#').get();
        assertEquals("\\#a", f.format(new StringReader("#a")));
        assertEquals("x\\r\\ny", f.format(new StringReader("x\r\ny")));
    }

    @Test
    void testReaderValueWithQuoteModeNoneUsesEscapes() {
        final CSVFormat f = defaults().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("a\\,b", f.format(new StringReader("a,b")));
    }

    @Test
    void testQuotedReaderValueDoublesEscapeAndQuoteCharacters() {
        assertEquals("\"a\\\\b\"\"c\"", CSVFormat.DEFAULT.withEscape('\\').format(new StringReader("a\\b\"c")));
    }

    @Test
    void testStraddleEscapeAtEndOfValueForMultiCharDelimiter() {
        final CSVFormat f = defaults().setDelimiter("||").setQuote((Character) null).setEscape('\\').get();
        assertEquals("a\\|", f.format("a|"));
        assertEquals("a|x", f.format("a|x"));
        assertEquals("a\\|\\|", f.format("a||"));
    }

    @Test
    void testStraddleEscapingIsDisabledForControlLetterDelimiters() {
        for (final char letter : new char[] { 'r', 'n', 't', 'b', 'f' }) {
            final String delimiter = String.valueOf(letter) + letter;
            final CSVFormat f = defaults().setDelimiter(delimiter).setQuote((Character) null).setEscape('\\').get();
            final String value = "a" + letter;
            assertEquals(value, f.format(value), delimiter);
        }
    }

    @Test
    void testMinimalQuotingOfValueThatIsDelimiterPrefix() {
        assertEquals("\"|\"", defaults().setDelimiter("||").get().format("|"));
    }

    @Test
    void testEscapeCharacterForLineBreaksAndDelimiterAtValueEnd() {
        final CSVFormat f = defaults().setQuote((Character) null).setEscape('\\').get();
        assertEquals("\\n", f.format("\n"));
        assertEquals("x\\n", f.format("x\n"));
        assertEquals("a\\,", f.format("a,"));
        assertEquals("a", f.format("a"));
    }

    @Test
    void testDelimiterInsideValueEscapedOnlyWhenFullyMatched() {
        final CSVFormat f = defaults().setDelimiter("||").setQuote((Character) null).setEscape('\\').get();
        assertEquals("a|b", f.format("a|b"));
    }

    @Test
    void testNullFirstValueWithQuoteModeAllIsNotQuotedEmpty() {
        assertEquals("", CSVFormat.DEFAULT.builder().setQuoteMode(QuoteMode.ALL).get().format((Object) null));
    }

    @Test
    void testPrinterFactoryWritesToSystemOut() throws IOException {
        final PrintStream original = System.out;
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        final PrintStream capture = new PrintStream(bytes, true);
        System.setOut(capture);
        try {
            final CSVPrinter printer = CSVFormat.DEFAULT.printer();
            assertSame(capture, printer.getOut());
            printer.printRecord("x");
        } finally {
            System.setOut(original);
        }
        assertEquals("x\r\n", new String(bytes.toByteArray(), StandardCharsets.UTF_8));
    }

    @Test
    void testStraddleEscapingWhenValueIsOnlyDelimiterPrefix() {
        final CSVFormat f = defaults().setDelimiter("||").setQuote((Character) null).setEscape('\\').get();
        assertEquals("\\|", f.format("|"));
    }

    @Test
    void testReaderValueStraddlingDelimiterAtEnd() {
        final CSVFormat f = defaults().setDelimiter("||").setQuote((Character) null).setEscape('\\').get();
        assertEquals("\\|", f.format(new StringReader("|")));
        assertEquals("a\\|", f.format(new StringReader("a|")));
        assertEquals("a|x", f.format(new StringReader("a|x")));
        assertEquals("a\\|\\|", f.format(new StringReader("a||")));
    }
}
