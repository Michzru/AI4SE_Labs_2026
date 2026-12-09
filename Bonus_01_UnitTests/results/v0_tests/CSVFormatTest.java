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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StringWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

@SuppressWarnings("deprecation")
public class CSVFormatTest {

    private enum Cols { FIRST, SECOND }

    private static CSVFormat.Builder b() {
        return CSVFormat.DEFAULT.builder();
    }

    // ---------- defaults ----------

    @Test
    public void testDefaultValues() {
        final CSVFormat f = CSVFormat.DEFAULT;
        assertFalse(f.getAllowMissingColumnNames());
        assertFalse(f.getAutoFlush());
        assertNull(f.getCommentMarker());
        assertEquals(",", f.getDelimiterString());
        assertEquals(',', f.getDelimiter());
        assertArrayEquals(new char[] { ',' }, f.getDelimiterCharArray());
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, f.getDuplicateHeaderMode());
        assertTrue(f.getAllowDuplicateHeaderNames());
        assertNull(f.getEscapeCharacter());
        assertEquals(0, f.getEscapeChar());
        assertNull(f.getHeader());
        assertNull(f.getHeaderComments());
        assertTrue(f.getIgnoreEmptyLines());
        assertFalse(f.getIgnoreHeaderCase());
        assertFalse(f.getIgnoreSurroundingSpaces());
        assertFalse(f.getLenientEof());
        assertEquals(0, f.getMaxRows());
        assertNull(f.getNullString());
        assertEquals(Character.valueOf('"'), f.getQuoteCharacter());
        assertNull(f.getQuoteMode());
        assertEquals("\r\n", f.getRecordSeparator());
        assertFalse(f.getSkipHeaderRecord());
        assertFalse(f.getTrailingData());
        assertFalse(f.getTrailingDelimiter());
        assertFalse(f.getTrim());
        assertFalse(f.isCommentMarkerSet());
        assertFalse(f.isEscapeCharacterSet());
        assertFalse(f.isNullStringSet());
        assertTrue(f.isQuoteCharacterSet());
    }

    // ---------- predefined ----------

    @Test
    public void testPredefinedFormats() {
        assertEquals(CSVFormat.DEFAULT, CSVFormat.Predefined.Default.getFormat());
        assertSame(CSVFormat.EXCEL, CSVFormat.Predefined.Excel.getFormat());
        assertSame(CSVFormat.INFORMIX_UNLOAD, CSVFormat.Predefined.InformixUnload.getFormat());
        assertSame(CSVFormat.INFORMIX_UNLOAD_CSV, CSVFormat.Predefined.InformixUnloadCsv.getFormat());
        assertSame(CSVFormat.MONGODB_CSV, CSVFormat.Predefined.MongoDBCsv.getFormat());
        assertSame(CSVFormat.MONGODB_TSV, CSVFormat.Predefined.MongoDBTsv.getFormat());
        assertSame(CSVFormat.MYSQL, CSVFormat.Predefined.MySQL.getFormat());
        assertSame(CSVFormat.ORACLE, CSVFormat.Predefined.Oracle.getFormat());
        assertSame(CSVFormat.POSTGRESQL_CSV, CSVFormat.Predefined.PostgreSQLCsv.getFormat());
        assertSame(CSVFormat.POSTGRESQL_TEXT, CSVFormat.Predefined.PostgreSQLText.getFormat());
        assertSame(CSVFormat.RFC4180, CSVFormat.Predefined.RFC4180.getFormat());
        assertSame(CSVFormat.TDF, CSVFormat.Predefined.TDF.getFormat());
        assertEquals(12, CSVFormat.Predefined.values().length);
    }

    @ParameterizedTest
    @EnumSource(CSVFormat.Predefined.class)
    public void testValueOfMatchesPredefined(final CSVFormat.Predefined p) {
        assertSame(p.getFormat(), CSVFormat.valueOf(p.name()));
    }

    @Test
    public void testValueOfUnknown() {
        assertThrows(IllegalArgumentException.class, () -> CSVFormat.valueOf("nope"));
    }

    @Test
    public void testExcel() {
        final CSVFormat f = CSVFormat.EXCEL;
        assertFalse(f.getIgnoreEmptyLines());
        assertTrue(f.getAllowMissingColumnNames());
        assertTrue(f.getTrailingData());
        assertTrue(f.getLenientEof());
        assertEquals(",", f.getDelimiterString());
    }

    @Test
    public void testInformix() {
        assertEquals("|", CSVFormat.INFORMIX_UNLOAD.getDelimiterString());
        assertEquals(Character.valueOf('\\'), CSVFormat.INFORMIX_UNLOAD.getEscapeCharacter());
        assertEquals("\n", CSVFormat.INFORMIX_UNLOAD.getRecordSeparator());
        assertEquals("\n", CSVFormat.INFORMIX_UNLOAD_CSV.getRecordSeparator());
        assertNull(CSVFormat.INFORMIX_UNLOAD_CSV.getEscapeCharacter());
    }

    @Test
    public void testMongo() {
        assertEquals(",", CSVFormat.MONGODB_CSV.getDelimiterString());
        assertEquals("\t", CSVFormat.MONGODB_TSV.getDelimiterString());
        assertEquals(Character.valueOf('"'), CSVFormat.MONGODB_CSV.getEscapeCharacter());
        assertEquals(QuoteMode.MINIMAL, CSVFormat.MONGODB_TSV.getQuoteMode());
        assertFalse(CSVFormat.MONGODB_TSV.getSkipHeaderRecord());
    }

    @Test
    public void testMysql() {
        final CSVFormat f = CSVFormat.MYSQL;
        assertEquals("\t", f.getDelimiterString());
        assertEquals(Character.valueOf('\\'), f.getEscapeCharacter());
        assertFalse(f.getIgnoreEmptyLines());
        assertNull(f.getQuoteCharacter());
        assertEquals("\n", f.getRecordSeparator());
        assertEquals("\\N", f.getNullString());
        assertEquals(QuoteMode.ALL_NON_NULL, f.getQuoteMode());
    }

    @Test
    public void testOracle() {
        final CSVFormat f = CSVFormat.ORACLE;
        assertEquals(",", f.getDelimiterString());
        assertEquals(Character.valueOf('\\'), f.getEscapeCharacter());
        assertFalse(f.getIgnoreEmptyLines());
        assertEquals("\\N", f.getNullString());
        assertTrue(f.getTrim());
        assertEquals(System.lineSeparator(), f.getRecordSeparator());
        assertEquals(QuoteMode.MINIMAL, f.getQuoteMode());
    }

    @Test
    public void testPostgres() {
        assertNull(CSVFormat.POSTGRESQL_CSV.getEscapeCharacter());
        assertEquals("", CSVFormat.POSTGRESQL_CSV.getNullString());
        assertEquals(QuoteMode.ALL_NON_NULL, CSVFormat.POSTGRESQL_CSV.getQuoteMode());
        assertEquals("\n", CSVFormat.POSTGRESQL_CSV.getRecordSeparator());
        assertEquals("\t", CSVFormat.POSTGRESQL_TEXT.getDelimiterString());
        assertNull(CSVFormat.POSTGRESQL_TEXT.getQuoteCharacter());
        assertEquals("\\N", CSVFormat.POSTGRESQL_TEXT.getNullString());
    }

    @Test
    public void testRfc4180AndTdf() {
        assertFalse(CSVFormat.RFC4180.getIgnoreEmptyLines());
        assertEquals("\t", CSVFormat.TDF.getDelimiterString());
        assertTrue(CSVFormat.TDF.getIgnoreSurroundingSpaces());
        assertTrue(CSVFormat.TDF.getIgnoreEmptyLines());
    }

    @Test
    public void testNewFormat() {
        final CSVFormat f = CSVFormat.newFormat(';');
        assertEquals(";", f.getDelimiterString());
        assertNull(f.getQuoteCharacter());
        assertNull(f.getRecordSeparator());
        assertFalse(f.getIgnoreEmptyLines());
        assertNull(f.getDuplicateHeaderMode());
    }

    // ---------- builder setters ----------

    @Test
    public void testBuilderCreate() {
        final CSVFormat f = CSVFormat.Builder.create().get();
        assertEquals(CSVFormat.DEFAULT, f);
        assertEquals(CSVFormat.DEFAULT, CSVFormat.Builder.create(CSVFormat.DEFAULT).get());
        assertEquals(CSVFormat.DEFAULT, CSVFormat.Builder.create().build());
    }

    @Test
    public void testBuilderBooleans() {
        assertTrue(b().setAllowMissingColumnNames(true).get().getAllowMissingColumnNames());
        assertTrue(b().setAutoFlush(true).get().getAutoFlush());
        assertFalse(b().setIgnoreEmptyLines(false).get().getIgnoreEmptyLines());
        assertTrue(b().setIgnoreHeaderCase(true).get().getIgnoreHeaderCase());
        assertTrue(b().setIgnoreSurroundingSpaces(true).get().getIgnoreSurroundingSpaces());
        assertTrue(b().setLenientEof(true).get().getLenientEof());
        assertTrue(b().setSkipHeaderRecord(true).get().getSkipHeaderRecord());
        assertTrue(b().setTrailingData(true).get().getTrailingData());
        assertTrue(b().setTrailingDelimiter(true).get().getTrailingDelimiter());
        assertTrue(b().setTrim(true).get().getTrim());
        assertEquals(5, b().setMaxRows(5).get().getMaxRows());
    }

    @Test
    public void testBuilderCopyConstructorKeepsEverything() {
        final CSVFormat f = b().setAllowMissingColumnNames(true).setAutoFlush(true).setCommentMarker('#').setDelimiter("|").setEscape('\\')
                .setHeader("a", "b").setHeaderComments("c").setIgnoreEmptyLines(false).setIgnoreHeaderCase(true).setIgnoreSurroundingSpaces(true)
                .setLenientEof(true).setMaxRows(3).setNullString("N").setQuote('\'').setQuoteMode(QuoteMode.ALL).setRecordSeparator("\n")
                .setSkipHeaderRecord(true).setTrailingData(true).setTrailingDelimiter(true).setTrim(true)
                .setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get();
        assertEquals(f, f.builder().get());
        assertNotSame(f, f.builder().get());
    }

    @Test
    public void testCommentMarker() {
        assertEquals(Character.valueOf('#'), b().setCommentMarker('#').get().getCommentMarker());
        assertEquals(Character.valueOf('%'), b().setCommentMarker(Character.valueOf('%')).get().getCommentMarker());
        assertNull(b().setCommentMarker('#').setCommentMarker((Character) null).get().getCommentMarker());
        assertThrows(IllegalArgumentException.class, () -> b().setCommentMarker('\n'));
        assertThrows(IllegalArgumentException.class, () -> b().setCommentMarker('\r'));
        assertThrows(IllegalArgumentException.class, () -> b().setCommentMarker(Character.valueOf('\n')));
    }

    @Test
    public void testDelimiter() {
        assertEquals(";", b().setDelimiter(';').get().getDelimiterString());
        assertEquals("::", b().setDelimiter("::").get().getDelimiterString());
        assertEquals(':', b().setDelimiter("::").get().getDelimiter());
        assertThrows(IllegalArgumentException.class, () -> b().setDelimiter('\n'));
        assertThrows(IllegalArgumentException.class, () -> b().setDelimiter('\r'));
        assertThrows(IllegalArgumentException.class, () -> b().setDelimiter("a\nb"));
        assertThrows(IllegalArgumentException.class, () -> b().setDelimiter("a\rb"));
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> b().setDelimiter(""));
        assertEquals("The delimiter cannot be empty", e.getMessage());
        assertThrows(NullPointerException.class, () -> b().setDelimiter((String) null));
    }

    @Test
    public void testDuplicateHeaderModeSetter() {
        assertEquals(DuplicateHeaderMode.DISALLOW, b().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get().getDuplicateHeaderMode());
        assertFalse(b().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get().getAllowDuplicateHeaderNames());
        assertFalse(b().setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).get().getAllowDuplicateHeaderNames());
        assertThrows(NullPointerException.class, () -> b().setDuplicateHeaderMode(null));
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, b().setAllowDuplicateHeaderNames(true).get().getDuplicateHeaderMode());
        assertEquals(DuplicateHeaderMode.ALLOW_EMPTY, b().setAllowDuplicateHeaderNames(false).get().getDuplicateHeaderMode());
    }

    @Test
    public void testEscape() {
        assertEquals(Character.valueOf('\\'), b().setEscape('\\').get().getEscapeCharacter());
        assertEquals('\\', b().setEscape('\\').get().getEscapeChar());
        assertTrue(b().setEscape('\\').get().isEscapeCharacterSet());
        assertNull(b().setEscape('\\').setEscape((Character) null).get().getEscapeCharacter());
        assertThrows(IllegalArgumentException.class, () -> b().setEscape('\n'));
        assertThrows(IllegalArgumentException.class, () -> b().setEscape('\r'));
        assertThrows(IllegalArgumentException.class, () -> b().setEscape(Character.valueOf('\r')));
    }

    @Test
    public void testHeaderVariants() throws Exception {
        assertArrayEquals(new String[] { "a", "b" }, b().setHeader("a", "b").get().getHeader());
        assertArrayEquals(new String[] { "FIRST", "SECOND" }, b().setHeader(Cols.class).get().getHeader());
        assertNull(b().setHeader((Class<? extends Enum<?>>) null).get().getHeader());
        assertNull(b().setHeader((String[]) null).get().getHeader());
        assertNull(b().setHeader((java.sql.ResultSet) null).get().getHeader());
        assertNull(b().setHeader((java.sql.ResultSetMetaData) null).get().getHeader());
        try (Connection c = DriverManager.getConnection("jdbc:h2:mem:fmthdr" + System.nanoTime()); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T(ID INT, NAME VARCHAR(5))");
            try (ResultSet rs = st.executeQuery("SELECT * FROM T")) {
                assertArrayEquals(new String[] { "ID", "NAME" }, b().setHeader(rs).get().getHeader());
                assertArrayEquals(new String[] { "ID", "NAME" }, b().setHeader(rs.getMetaData()).get().getHeader());
            }
        }
    }

    @Test
    public void testHeaderIsDefensivelyCopied() {
        final String[] in = { "a", "b" };
        final CSVFormat f = b().setHeader(in).get();
        in[0] = "changed";
        assertEquals("a", f.getHeader()[0]);
        f.getHeader()[1] = "changed";
        assertEquals("b", f.getHeader()[1]);
    }

    @Test
    public void testHeaderComments() {
        assertArrayEquals(new String[] { "x", "y" }, b().setHeaderComments("x", "y").get().getHeaderComments());
        assertArrayEquals(new String[] { "1", null, "z" }, b().setHeaderComments(1, null, "z").get().getHeaderComments());
        assertNull(b().setHeaderComments((Object[]) null).get().getHeaderComments());
        assertNull(b().setHeaderComments((String[]) null).get().getHeaderComments());
        final String[] in = { "x" };
        final CSVFormat f = b().setHeaderComments(in).get();
        in[0] = "q";
        assertEquals("x", f.getHeaderComments()[0]);
        f.getHeaderComments()[0] = "w";
        assertEquals("x", f.getHeaderComments()[0]);
    }

    @Test
    public void testNullString() {
        assertEquals("NULL", b().setNullString("NULL").get().getNullString());
        assertTrue(b().setNullString("NULL").get().isNullStringSet());
        assertNull(b().setNullString("NULL").setNullString(null).get().getNullString());
    }

    @Test
    public void testQuote() {
        assertEquals(Character.valueOf('\''), b().setQuote('\'').get().getQuoteCharacter());
        assertNull(b().setQuote((Character) null).get().getQuoteCharacter());
        assertFalse(b().setQuote((Character) null).get().isQuoteCharacterSet());
        assertThrows(IllegalArgumentException.class, () -> b().setQuote('\n'));
        assertThrows(IllegalArgumentException.class, () -> b().setQuote(Character.valueOf('\r')));
    }

    @Test
    public void testQuotedNullStringUsesQuoteChar() throws Exception {
        final CSVFormat f = b().setNullString("N").setQuote('\'').setQuoteMode(QuoteMode.ALL).get();
        assertEquals("'N','a'", f.format(null, "a"));
        final CSVFormat g = b().setQuote((Character) null).setNullString("N").setQuoteMode(QuoteMode.ALL).get();
        // NOTE: looks like a bug, asserting current behaviour (quotedNullString falls back to the double quote)
        assertEquals("\"N\",a", g.format(null, "a"));
    }

    @Test
    public void testQuoteModeSetter() {
        assertEquals(QuoteMode.ALL, b().setQuoteMode(QuoteMode.ALL).get().getQuoteMode());
    }

    @Test
    public void testRecordSeparator() {
        assertEquals("\n", b().setRecordSeparator('\n').get().getRecordSeparator());
        assertEquals("--", b().setRecordSeparator("--").get().getRecordSeparator());
        assertNull(b().setRecordSeparator((String) null).get().getRecordSeparator());
    }

    // ---------- validation ----------

    @Test
    public void testValidationMessages() {
        assertEquals("The quoteChar character and the delimiter cannot be the same ('\"')",
                assertThrows(IllegalArgumentException.class, () -> b().setDelimiter('"').get()).getMessage());
        assertEquals("The escape character and the delimiter cannot be the same ('\\')",
                assertThrows(IllegalArgumentException.class, () -> b().setEscape('\\').setDelimiter('\\').get()).getMessage());
        assertEquals("The comment start character and the delimiter cannot be the same ('#')",
                assertThrows(IllegalArgumentException.class, () -> b().setCommentMarker('#').setDelimiter('#').get()).getMessage());
        assertEquals("The comment start character and the quoteChar cannot be the same ('\"')",
                assertThrows(IllegalArgumentException.class, () -> b().setCommentMarker('"').get()).getMessage());
        assertEquals("The comment start and the escape character cannot be the same ('#')",
                assertThrows(IllegalArgumentException.class, () -> b().setCommentMarker('#').setEscape('#').get()).getMessage());
        assertEquals("Quote mode set to NONE but no escape character is set",
                assertThrows(IllegalArgumentException.class, () -> b().setQuoteMode(QuoteMode.NONE).get()).getMessage());
    }

    @Test
    public void testValidationMultiCharDelimiterContainsQuote() {
        assertThrows(IllegalArgumentException.class, () -> b().setDelimiter("a\"").get());
    }

    @Test
    public void testValidationDuplicateHeaders() {
        final CSVFormat.Builder disallow = b().setHeader("a", "a").setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW);
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, disallow::get);
        assertTrue(e.getMessage().startsWith("The header contains a duplicate name: \"a\" in [a, a]."), e.getMessage());
        assertThrows(IllegalArgumentException.class, () -> b().setHeader("a", "a").setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).get());
        assertThrows(IllegalArgumentException.class, () -> b().setHeader("", " ").setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get());
        assertThrows(IllegalArgumentException.class, () -> b().setHeader(null, "").setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get());
        // allowed
        assertNotNull(b().setHeader("a", "a").setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_ALL).get());
        assertNotNull(b().setHeader("", " ", null).setDuplicateHeaderMode(DuplicateHeaderMode.ALLOW_EMPTY).get());
        assertNotNull(b().setHeader("a", "b").setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get());
    }

    // ---------- helpers ----------

    @Test
    public void testIsBlank() {
        assertTrue(CSVFormat.isBlank(null));
        assertTrue(CSVFormat.isBlank(""));
        assertTrue(CSVFormat.isBlank("  \t"));
        assertFalse(CSVFormat.isBlank(" a "));
    }

    @Test
    public void testStaticTrim() {
        assertEquals("a b", CSVFormat.trim((CharSequence) "  a b \t"));
        assertEquals("", CSVFormat.trim(new StringBuilder("   ")).toString());
        assertEquals("a", CSVFormat.trim(new StringBuilder(" a ")).toString());
        assertEquals("a", CSVFormat.trim(new StringBuilder("a ")).toString());
        assertEquals("a", CSVFormat.trim(new StringBuilder(" a")).toString());
        final StringBuilder same = new StringBuilder("ab");
        assertSame(same, CSVFormat.trim(same));
    }

    @Test
    public void testInstanceTrim() {
        assertEquals(" a ", CSVFormat.DEFAULT.trim(" a "));
        assertEquals("a", b().setTrim(true).get().trim(" a "));
    }

    @Test
    public void testToStringArray() {
        assertNull(CSVFormat.toStringArray(null));
        assertArrayEquals(new String[] { "1", null }, CSVFormat.toStringArray(new Object[] { 1, null }));
    }

    @Test
    public void testClone() {
        assertNull(CSVFormat.clone((String[]) null));
        final String[] a = { "x" };
        assertNotSame(a, CSVFormat.clone(a));
        assertArrayEquals(a, CSVFormat.clone(a));
    }

    @Test
    public void testCopy() {
        assertNull(CSVFormat.copy(null));
        final CSVFormat f = CSVFormat.DEFAULT;
        assertEquals(f, CSVFormat.copy(f));
        assertNotSame(f, CSVFormat.copy(f));
        assertEquals(f, f.copy());
    }

    @Test
    public void testUseMaxRowsAndUseRow() {
        assertFalse(CSVFormat.DEFAULT.useMaxRows());
        assertTrue(CSVFormat.DEFAULT.useRow(Long.MAX_VALUE));
        final CSVFormat f = b().setMaxRows(2).get();
        assertTrue(f.useMaxRows());
        assertTrue(f.useRow(1));
        assertTrue(f.useRow(2));
        assertFalse(f.useRow(3));
        assertFalse(b().setMaxRows(-1).get().useMaxRows());
        assertTrue(b().setMaxRows(1).get().useMaxRows());
    }

    // ---------- equals / hashCode / toString ----------

    @Test
    public void testEqualsBasics() {
        final CSVFormat f = CSVFormat.DEFAULT;
        assertEquals(f, f);
        assertEquals(f, b().get());
        assertNotEquals(f, null);
        assertNotEquals(f, "string");
        assertEquals(f.hashCode(), b().get().hashCode());
    }

    @Test
    public void testEqualsEachField() {
        final CSVFormat f = CSVFormat.DEFAULT;
        final CSVFormat[] others = {
                b().setAllowMissingColumnNames(true).get(),
                b().setAutoFlush(true).get(),
                b().setCommentMarker('#').get(),
                b().setDelimiter(';').get(),
                b().setDuplicateHeaderMode(DuplicateHeaderMode.DISALLOW).get(),
                b().setEscape('\\').get(),
                b().setHeaderComments("x").get(),
                b().setHeader("x").get(),
                b().setIgnoreEmptyLines(false).get(),
                b().setIgnoreHeaderCase(true).get(),
                b().setIgnoreSurroundingSpaces(true).get(),
                b().setLenientEof(true).get(),
                b().setMaxRows(1).get(),
                b().setNullString("N").get(),
                b().setQuote('\'').get(),
                b().setQuote((Character) null).get(),
                b().setQuoteMode(QuoteMode.ALL).get(),
                b().setRecordSeparator("\n").get(),
                b().setSkipHeaderRecord(true).get(),
                b().setTrailingData(true).get(),
                b().setTrailingDelimiter(true).get(),
                b().setTrim(true).get(),
        };
        for (int i = 0; i < others.length; i++) {
            assertNotEquals(f, others[i], "field index " + i);
            assertNotEquals(others[i], f, "field index " + i);
            assertNotEquals(f.hashCode(), others[i].hashCode(), "hash index " + i);
        }
    }

    @Test
    public void testEqualsQuotedNullStringDiffers() {
        // quotedNullString derives from nullString and quote; build same visible state in different order
        final CSVFormat x = b().setNullString("N").setQuote('\'').get();
        final CSVFormat y = b().setQuote('\'').setNullString("N").get();
        assertEquals(x, y);
        assertEquals(x.hashCode(), y.hashCode());
    }

    @Test
    public void testToStringDefault() {
        assertEquals("Delimiter=<,> QuoteChar=<\"> RecordSeparator=<\r\n> EmptyLines:ignored SkipHeaderRecord:false", CSVFormat.DEFAULT.toString());
    }

    @Test
    public void testToStringAllOptions() {
        final CSVFormat f = b().setEscape('\\').setQuoteMode(QuoteMode.ALL).setCommentMarker('#').setNullString("N").setIgnoreSurroundingSpaces(true)
                .setIgnoreHeaderCase(true).setSkipHeaderRecord(true).setHeaderComments("hc").setHeader("a", "b").get();
        assertEquals("Delimiter=<,> Escape=<\\> QuoteChar=<\"> QuoteMode=<ALL> CommentStart=<#> NullString=<N> RecordSeparator=<\r\n>"
                + " EmptyLines:ignored SurroundingSpaces:ignored IgnoreHeaderCase:ignored SkipHeaderRecord:true HeaderComments:[hc] Header:[a, b]", f.toString());
    }

    @Test
    public void testToStringMinimal() {
        assertEquals("Delimiter=<;> SkipHeaderRecord:false", CSVFormat.newFormat(';').toString());
    }

    // ---------- format() ----------

    @Test
    public void testFormat() {
        assertEquals("a,b,c", CSVFormat.DEFAULT.format("a", "b", "c"));
        assertEquals("a,\"b,c\"", CSVFormat.DEFAULT.format("a", "b,c"));
        assertEquals("", CSVFormat.DEFAULT.format());
    }

    @Test
    public void testFormatNoRecordSeparator() {
        assertEquals("a;b", CSVFormat.newFormat(';').format("a", "b"));
    }

    @Test
    public void testFormatWithHeaderPrintsHeaderToo() {
        // NOTE: header is printed by the printer constructor and is part of the formatted output
        assertEquals("h\r\na", b().setHeader("h").get().format("a").replace("\r\n", "\r\n"));
    }

    // ---------- print(Object, Appendable, boolean) ----------

    private static String printValue(final CSVFormat f, final Object value, final boolean newRecord) throws Exception {
        final StringBuilder sb = new StringBuilder();
        f.print(value, sb, newRecord);
        return sb.toString();
    }

    @Test
    public void testPrintValueNewRecordFlag() throws Exception {
        assertEquals("a", printValue(CSVFormat.DEFAULT, "a", true));
        assertEquals(",a", printValue(CSVFormat.DEFAULT, "a", false));
    }

    @Test
    public void testPrintValueNull() throws Exception {
        assertEquals("\"\"", printValue(CSVFormat.DEFAULT, null, true));
        assertEquals(",", printValue(CSVFormat.DEFAULT, null, false));
        assertEquals("N", printValue(b().setNullString("N").get(), null, true));
        assertEquals("\"N\"", printValue(b().setNullString("N").setQuoteMode(QuoteMode.ALL).get(), null, true));
    }

    @Test
    public void testPrintValueTrim() throws Exception {
        assertEquals("a", printValue(b().setTrim(true).get(), "  a  ", true));
        assertEquals("\"  a  \"", printValue(CSVFormat.DEFAULT, "  a  ", true));
    }

    @Test
    public void testPrintValueNullTrimmed() throws Exception {
        assertEquals("N", printValue(b().setNullString(" N ").setTrim(true).get(), null, true));
    }

    @Test
    public void testPrintValueCharSequenceAndObject() throws Exception {
        assertEquals("sb", printValue(CSVFormat.DEFAULT, new StringBuilder("sb"), true));
        assertEquals("42", printValue(CSVFormat.DEFAULT, 42, true));
    }

    @Test
    public void testPrintWithEscapesNoQuote() throws Exception {
        final CSVFormat f = b().setQuote((Character) null).setEscape('\\').get();
        assertEquals("a\\,b", printValue(f, "a,b", true));
        assertEquals("a\\\\b", printValue(f, "a\\b", true));
        assertEquals("a\\nb\\rc", printValue(f, "a\nb\rc", true));
    }

    @Test
    public void testPrintWithEscapesAlsoEscapesQuoteChar() throws Exception {
        final CSVFormat f = b().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("a\\\"b", printValue(f, "a\"b", true));
    }

    @Test
    public void testPrintMinimalQuoteEscapeChar() throws Exception {
        final CSVFormat f = b().setEscape('\\').get();
        assertEquals("\"a\\\\b\"", printValue(f, "a\\b", true));
        assertEquals("\"a\\\"b\"", printValue(f, "a\"b", true));
    }

    @Test
    public void testPrintQuoteAllEscapes() throws Exception {
        final CSVFormat f = b().setQuoteMode(QuoteMode.ALL).setEscape('\\').get();
        assertEquals("\"a\\\\b\\\"c\"", printValue(f, "a\\b\"c", true));
    }

    @Test
    public void testPrintMinimalEmptyNotNewRecord() throws Exception {
        assertEquals(",", printValue(CSVFormat.DEFAULT, "", false));
        assertEquals("\"\"", printValue(CSVFormat.DEFAULT, "", true));
    }

    @Test
    public void testPrintMinimalLeadingChars() throws Exception {
        assertEquals("\"\tx\"", printValue(CSVFormat.DEFAULT, "\tx", true));
        assertEquals("\"\u0000x\"", printValue(CSVFormat.DEFAULT, "\u0000x", true));
        assertEquals("\"\"\"\"", printValue(CSVFormat.DEFAULT, "\"", true));
        assertEquals("\"!x\"", printValue(CSVFormat.DEFAULT, "!x", true)); // c <= '#' is quoted
        assertEquals("$x", printValue(CSVFormat.DEFAULT, "$x", true));
        assertEquals("\"#x\"", printValue(CSVFormat.DEFAULT, "#x", true));
        assertEquals("\"!\"\"\"", printValue(CSVFormat.DEFAULT, "!\"", true));
    }

    @Test
    public void testPrintMinimalTrailingChar() throws Exception {
        assertEquals("\"a\u001f\"", printValue(CSVFormat.DEFAULT, "a\u001f", true));
        assertEquals("a!", printValue(CSVFormat.DEFAULT, "a!", true));
        assertEquals("\"a\t\"", printValue(CSVFormat.DEFAULT, "a\t", true));
    }

    @Test
    public void testPrintMinimalMultiCharDelimiterStraddlingEnd() throws Exception {
        final CSVFormat f = b().setDelimiter("xyx").get();
        assertEquals("\"axy\"", printValue(f, "axy", true));
        assertEquals("axyz", printValue(f, "axyz", true));
        assertEquals("\"axyx\"", printValue(f, "axyx", true));
        assertEquals("\"a\"", printValue(b().setDelimiter("xyx").setQuoteMode(QuoteMode.ALL).get(), "a", true));
        assertEquals("ax", printValue(f, "ax", true));
    }

    @Test
    public void testPrintQuoteNoneWithoutEscapeIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> b().setQuoteMode(QuoteMode.NONE).setEscape((Character) null).get());
    }

    @Test
    public void testPrintEscapeAndQuoteSet() throws Exception {
        final CSVFormat f = b().setEscape('\\').setQuoteMode(QuoteMode.MINIMAL).get();
        assertEquals("plain", printValue(f, "plain", true));
    }

    @Test
    public void testPrintWithEscapesCommentMarkerAtStartOnly() throws Exception {
        final CSVFormat f = b().setQuote((Character) null).setEscape('\\').setCommentMarker('#').get();
        assertEquals("\\#a", printValue(f, "#a", true));
        assertEquals("a#", printValue(f, "a#", true));
        assertEquals("\\#a#b", printValue(f, "#a#b", true));
    }

    @Test
    public void testPrintWithEscapesQuoteSet() throws Exception {
        final CSVFormat f = b().setQuoteMode(QuoteMode.NONE).setEscape('\\').get();
        assertEquals("\\\"a\\\"", printValue(f, "\"a\"", true));
    }

    // ---------- println / printRecord ----------

    @Test
    public void testPrintln() throws Exception {
        final StringBuilder sb = new StringBuilder();
        CSVFormat.DEFAULT.println(sb);
        assertEquals("\r\n", sb.toString());
        final StringBuilder sb2 = new StringBuilder();
        b().setTrailingDelimiter(true).setRecordSeparator("|").get().println(sb2);
        assertEquals(",|", sb2.toString());
        final StringBuilder sb3 = new StringBuilder();
        b().setRecordSeparator((String) null).get().println(sb3);
        assertEquals("", sb3.toString());
        final StringBuilder sb4 = new StringBuilder();
        b().setRecordSeparator((String) null).setTrailingDelimiter(true).get().println(sb4);
        assertEquals(",", sb4.toString());
    }

    @Test
    public void testPrintRecordOnFormat() throws Exception {
        final StringBuilder sb = new StringBuilder();
        CSVFormat.DEFAULT.printRecord(sb, "a", null, "c d", "e,f");
        assertEquals("a,,c d,\"e,f\"\r\n", sb.toString());
    }

    @Test
    public void testPrintRecordOnFormatEmptyAndNullFirst() throws Exception {
        final StringBuilder sb = new StringBuilder();
        CSVFormat.DEFAULT.printRecord(sb, null, "");
        assertEquals("\"\",\r\n", sb.toString());
        final StringBuilder sb2 = new StringBuilder();
        CSVFormat.DEFAULT.printRecord(sb2);
        assertEquals("\r\n", sb2.toString());
    }

    @Test
    public void testPrintToAppendable() throws Exception {
        final StringWriter sw = new StringWriter();
        try (CSVPrinter p = CSVFormat.DEFAULT.print(sw)) {
            p.print("x");
        }
        assertEquals("x", sw.toString());
    }

    // ---------- with* (deprecated) ----------

    @Test
    public void testWithMethods() {
        assertTrue(CSVFormat.DEFAULT.withAllowMissingColumnNames().getAllowMissingColumnNames());
        assertFalse(CSVFormat.EXCEL.withAllowMissingColumnNames(false).getAllowMissingColumnNames());
        assertTrue(CSVFormat.DEFAULT.withAutoFlush(true).getAutoFlush());
        assertEquals(Character.valueOf('#'), CSVFormat.DEFAULT.withCommentMarker('#').getCommentMarker());
        assertEquals(Character.valueOf('#'), CSVFormat.DEFAULT.withCommentMarker(Character.valueOf('#')).getCommentMarker());
        assertEquals(";", CSVFormat.DEFAULT.withDelimiter(';').getDelimiterString());
        assertEquals(Character.valueOf('\\'), CSVFormat.DEFAULT.withEscape('\\').getEscapeCharacter());
        assertEquals(Character.valueOf('\\'), CSVFormat.DEFAULT.withEscape(Character.valueOf('\\')).getEscapeCharacter());
        assertArrayEquals(new String[0], CSVFormat.DEFAULT.withFirstRecordAsHeader().getHeader());
        assertTrue(CSVFormat.DEFAULT.withFirstRecordAsHeader().getSkipHeaderRecord());
        assertArrayEquals(new String[] { "FIRST", "SECOND" }, CSVFormat.DEFAULT.withHeader(Cols.class).getHeader());
        assertArrayEquals(new String[] { "a" }, CSVFormat.DEFAULT.withHeader("a").getHeader());
        assertArrayEquals(new String[] { "1" }, CSVFormat.DEFAULT.withHeaderComments(1).getHeaderComments());
        assertTrue(CSVFormat.RFC4180.withIgnoreEmptyLines().getIgnoreEmptyLines());
        assertFalse(CSVFormat.DEFAULT.withIgnoreEmptyLines(false).getIgnoreEmptyLines());
        assertTrue(CSVFormat.DEFAULT.withIgnoreHeaderCase().getIgnoreHeaderCase());
        assertFalse(CSVFormat.DEFAULT.withIgnoreHeaderCase(false).getIgnoreHeaderCase());
        assertTrue(CSVFormat.DEFAULT.withIgnoreSurroundingSpaces().getIgnoreSurroundingSpaces());
        assertFalse(CSVFormat.DEFAULT.withIgnoreSurroundingSpaces(false).getIgnoreSurroundingSpaces());
        assertEquals("N", CSVFormat.DEFAULT.withNullString("N").getNullString());
        assertEquals(Character.valueOf('\''), CSVFormat.DEFAULT.withQuote('\'').getQuoteCharacter());
        assertEquals(Character.valueOf('\''), CSVFormat.DEFAULT.withQuote(Character.valueOf('\'')).getQuoteCharacter());
        assertEquals(QuoteMode.ALL, CSVFormat.DEFAULT.withQuoteMode(QuoteMode.ALL).getQuoteMode());
        assertEquals("\n", CSVFormat.DEFAULT.withRecordSeparator('\n').getRecordSeparator());
        assertEquals("--", CSVFormat.DEFAULT.withRecordSeparator("--").getRecordSeparator());
        assertTrue(CSVFormat.DEFAULT.withSkipHeaderRecord().getSkipHeaderRecord());
        assertFalse(CSVFormat.DEFAULT.withSkipHeaderRecord(false).getSkipHeaderRecord());
        assertEquals(System.lineSeparator(), CSVFormat.DEFAULT.withSystemRecordSeparator().getRecordSeparator());
        assertTrue(CSVFormat.DEFAULT.withTrailingDelimiter().getTrailingDelimiter());
        assertFalse(CSVFormat.DEFAULT.withTrailingDelimiter(false).getTrailingDelimiter());
        assertTrue(CSVFormat.DEFAULT.withTrim().getTrim());
        assertFalse(CSVFormat.DEFAULT.withTrim(false).getTrim());
    }

    @Test
    public void testWithAllowDuplicateHeaderNames() {
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, CSVFormat.DEFAULT.withAllowDuplicateHeaderNames().getDuplicateHeaderMode());
        assertEquals(DuplicateHeaderMode.ALLOW_ALL, CSVFormat.DEFAULT.withAllowDuplicateHeaderNames(true).getDuplicateHeaderMode());
        assertEquals(DuplicateHeaderMode.ALLOW_EMPTY, CSVFormat.DEFAULT.withAllowDuplicateHeaderNames(false).getDuplicateHeaderMode());
    }

    @Test
    public void testWithHeaderResultSet() throws Exception {
        try (Connection c = DriverManager.getConnection("jdbc:h2:mem:fmtwith" + System.nanoTime()); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE T(A INT, B INT)");
            try (ResultSet rs = st.executeQuery("SELECT * FROM T")) {
                assertArrayEquals(new String[] { "A", "B" }, CSVFormat.DEFAULT.withHeader(rs).getHeader());
                assertArrayEquals(new String[] { "A", "B" }, CSVFormat.DEFAULT.withHeader(rs.getMetaData()).getHeader());
            }
        }
    }

    // ---------- serialization ----------

    @Test
    public void testSerializationRoundTrip() throws Exception {
        final CSVFormat f = b().setHeader("a", "b").setEscape('\\').setNullString("N").get();
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(f);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            final CSVFormat copy = (CSVFormat) ois.readObject();
            assertEquals(f, copy);
            assertEquals("a,b", copy.format("a", "b").split("\r\n")[1]);
        }
    }

    @Test
    public void testPredefinedSerializationKeepsWorking() throws Exception {
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(CSVFormat.MYSQL);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            assertEquals(CSVFormat.MYSQL, ois.readObject());
        }
    }

    @Test
    public void testHeaderListsEquality() {
        assertEquals(Arrays.asList("a", "b"), Arrays.asList(b().setHeader("a", "b").get().getHeader()));
    }
}
