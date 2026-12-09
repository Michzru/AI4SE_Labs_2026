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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.StringReader;

import org.junit.jupiter.api.Test;

public class LexerTest {

    private static Lexer lexer(final String input, final CSVFormat format) {
        return new Lexer(format, new ExtendedBufferedReader(new StringReader(input)));
    }

    private static Token next(final Lexer l) throws IOException {
        final Token t = new Token();
        final Token returned = l.nextToken(t);
        assertSame(t, returned);
        return returned;
    }

    private static void assertToken(final Token.Type type, final String content, final Token t) {
        assertEquals(type, t.type);
        assertEquals(content, t.content.toString());
    }

    @Test
    public void testSimpleTokens() throws IOException {
        final Lexer l = lexer("a,b\nc", CSVFormat.DEFAULT);
        assertToken(Token.Type.TOKEN, "a", next(l));
        assertToken(Token.Type.EORECORD, "b", next(l));
        final Token last = next(l);
        assertToken(Token.Type.EOF, "c", last);
        assertTrue(last.isReady);
        assertToken(Token.Type.EOF, "", next(l));
    }

    @Test
    public void testEmptyInputIsEof() throws IOException {
        final Token t = next(lexer("", CSVFormat.DEFAULT));
        assertToken(Token.Type.EOF, "", t);
        assertFalse(t.isReady);
    }

    @Test
    public void testEmptyFieldBetweenDelimiters() throws IOException {
        final Lexer l = lexer("a,,b\n", CSVFormat.DEFAULT);
        assertToken(Token.Type.TOKEN, "a", next(l));
        assertToken(Token.Type.TOKEN, "", next(l));
        assertToken(Token.Type.EORECORD, "b", next(l));
    }

    @Test
    public void testTrailingDelimiterAtEof() throws IOException {
        final Lexer l = lexer("a,", CSVFormat.DEFAULT);
        assertToken(Token.Type.TOKEN, "a", next(l));
        final Token t = next(l);
        assertToken(Token.Type.EOF, "", t);
        assertTrue(t.isReady);
    }

    @Test
    public void testQuotedToken() throws IOException {
        final Lexer l = lexer("\"a,b\",\"c\"\"d\"\n", CSVFormat.DEFAULT);
        final Token t1 = next(l);
        assertToken(Token.Type.TOKEN, "a,b", t1);
        assertTrue(t1.isQuoted);
        final Token t2 = next(l);
        assertToken(Token.Type.EORECORD, "c\"d", t2);
        assertTrue(t2.isQuoted);
    }

    @Test
    public void testQuotedAtEof() throws IOException {
        final Token t = next(lexer("\"abc\"", CSVFormat.DEFAULT));
        assertToken(Token.Type.EOF, "abc", t);
        assertTrue(t.isReady);
        assertTrue(t.isQuoted);
    }

    @Test
    public void testQuotedFollowedBySpacesThenDelimiter() throws IOException {
        final Lexer l = lexer("\"a\"  ,b", CSVFormat.DEFAULT);
        assertToken(Token.Type.TOKEN, "a", next(l));
    }

    @Test
    public void testQuotedFollowedByGarbageThrows() {
        final Lexer l = lexer("\"a\"x,b", CSVFormat.DEFAULT);
        final CSVException e = assertThrows(CSVException.class, () -> next(l));
        assertTrue(e.getMessage().startsWith("Invalid character between encapsulated token and delimiter at line: 1, position: "), e.getMessage());
    }

    @Test
    public void testTrailingDataAppended() throws IOException {
        final Lexer l = lexer("\"a\"xy,b", CSVFormat.DEFAULT.builder().setTrailingData(true).get());
        assertToken(Token.Type.TOKEN, "axy", next(l));
    }

    @Test
    public void testQuotedEorecord() throws IOException {
        final Lexer l = lexer("\"a\"\r\nb", CSVFormat.DEFAULT);
        assertToken(Token.Type.EORECORD, "a", next(l));
        assertEquals("\r\n", l.getFirstEol());
    }

    @Test
    public void testUnterminatedQuoteThrows() {
        final Lexer l = lexer("x\n\"abc", CSVFormat.DEFAULT);
        assertThrows(CSVException.class, () -> {
            next(l);
            next(l);
        });
    }

    @Test
    public void testUnterminatedQuoteMessage() {
        final Lexer l = lexer("\"abc", CSVFormat.DEFAULT);
        final CSVException e = assertThrows(CSVException.class, () -> next(l));
        assertEquals("(startline 1) EOF reached before encapsulated token finished", e.getMessage());
    }

    @Test
    public void testLenientEof() throws IOException {
        final Token t = next(lexer("\"abc", CSVFormat.DEFAULT.builder().setLenientEof(true).get()));
        assertToken(Token.Type.EOF, "abc", t);
        assertTrue(t.isReady);
    }

    @Test
    public void testEscapeInSimpleToken() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').get();
        final Lexer l = lexer("a\\,b,c\\nd\\te\\rf\\bg\\fh\\\\i", f);
        final Token t1 = next(l);
        assertToken(Token.Type.TOKEN, "a,b", t1);
        assertTrue(t1.isEscaped);
        final Token t2 = next(l);
        assertToken(Token.Type.EOF, "c\nd\te\rf\bg\fh\\i", t2);
    }

    @Test
    public void testEscapeUnknownCharKeepsBoth() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').get();
        final Token t = next(lexer("a\\xb", f));
        assertToken(Token.Type.EOF, "a\\xb", t);
        assertFalse(t.isEscaped);
    }

    @Test
    public void testEscapeAtEofThrows() {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').get();
        final Lexer l = lexer("a\\", f);
        final CSVException e = assertThrows(CSVException.class, () -> next(l));
        assertEquals("EOF while processing escape sequence", e.getMessage());
    }

    @Test
    public void testEscapeLiteralControlChars() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').get();
        assertToken(Token.Type.EOF, "a\nb", next(lexer("a\\\nb", f)));
        assertToken(Token.Type.EOF, "a\rb", next(lexer("a\\\rb", f)));
        assertToken(Token.Type.EOF, "a\tb", next(lexer("a\\\tb", f)));
        assertToken(Token.Type.EOF, "a\fb", next(lexer("a\\\fb", f)));
        assertToken(Token.Type.EOF, "a\bb", next(lexer("a\\\bb", f)));
    }

    @Test
    public void testEscapeMetaChars() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').setCommentMarker('#').get();
        assertToken(Token.Type.EOF, "a\"b", next(lexer("a\\\"b", f)));
        assertToken(Token.Type.EOF, "a#b", next(lexer("a\\#b", f)));
    }

    @Test
    public void testEscapeInQuoted() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').get();
        final Token t = next(lexer("\"a\\\"b\\nc\"", f));
        assertToken(Token.Type.EOF, "a\"b\nc", t);
        assertTrue(t.isEscaped);
    }

    @Test
    public void testMultiCharDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("||").get();
        final Lexer l = lexer("a||b|c||d", f);
        assertToken(Token.Type.TOKEN, "a", next(l));
        assertToken(Token.Type.TOKEN, "b|c", next(l));
        assertToken(Token.Type.EOF, "d", next(l));
    }

    @Test
    public void testMultiCharDelimiterIsDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("::").get();
        final Lexer l = lexer(":::x", f);
        assertTrue(l.isDelimiter(':'));
        assertFalse(l.isDelimiter('x'));
        assertTrue(l.isDelimiter(':'));
    }

    @Test
    public void testIsDelimiterSingleChar() throws IOException {
        final Lexer l = lexer("", CSVFormat.DEFAULT);
        assertTrue(l.isDelimiter(','));
        assertFalse(l.isDelimiter(';'));
    }

    @Test
    public void testIsDelimiterMultiMismatch() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("ab").get();
        final Lexer l = lexer("c", f);
        assertFalse(l.isDelimiter('a'));
    }

    @Test
    public void testIsDelimiterMultiAtEof() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("ab").get();
        final Lexer l = lexer("", f);
        assertFalse(l.isDelimiter('a'));
    }

    @Test
    public void testEscapedMultiCharDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("[|]").setEscape('\\').get();
        final Lexer l = lexer("a\\[\\|\\]b[|]c", f);
        assertToken(Token.Type.TOKEN, "a[|]b", next(l));
        assertToken(Token.Type.EOF, "c", next(l));
    }

    @Test
    public void testIsEscapeDelimiterFalse() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("[|]").setEscape('\\').get();
        assertFalse(lexer("xyz", f).isEscapeDelimiter());
        assertFalse(lexer("[x\\]", f).isEscapeDelimiter());
        assertFalse(lexer("[\\|x", f).isEscapeDelimiter());
    }

    @Test
    public void testIsEscapeDelimiterTrue() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setDelimiter("[|]").setEscape('\\').get();
        assertTrue(lexer("[\\|\\]", f).isEscapeDelimiter());
    }

    @Test
    public void testComment() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        final Lexer l = lexer("# hello  \na,b", f);
        assertToken(Token.Type.COMMENT, "hello", next(l));
        assertToken(Token.Type.TOKEN, "a", next(l));
    }

    @Test
    public void testCommentNotAtLineStartIsData() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        final Lexer l = lexer("a,#b\n", f);
        assertToken(Token.Type.TOKEN, "a", next(l));
        assertToken(Token.Type.EORECORD, "#b", next(l));
    }

    @Test
    public void testCommentAtEofWithoutNewline() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        assertToken(Token.Type.COMMENT, "c", next(lexer("# c", f)));
    }

    @Test
    public void testIgnoreEmptyLines() throws IOException {
        final Lexer l = lexer("\n\na\n\n", CSVFormat.DEFAULT);
        assertToken(Token.Type.EORECORD, "a", next(l));
        assertToken(Token.Type.EOF, "", next(l));
    }

    @Test
    public void testEmptyLinesNotIgnored() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setIgnoreEmptyLines(false).get();
        final Lexer l = lexer("\na", f);
        assertToken(Token.Type.EORECORD, "", next(l));
        assertToken(Token.Type.EOF, "a", next(l));
    }

    @Test
    public void testIgnoreSurroundingSpaces() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setIgnoreSurroundingSpaces(true).get();
        final Lexer l = lexer("  a b  ,  \"q\"  ,\t,x  \n", f);
        assertToken(Token.Type.TOKEN, "a b", next(l));
        assertToken(Token.Type.TOKEN, "q", next(l));
        assertToken(Token.Type.TOKEN, "", next(l));
        assertToken(Token.Type.EORECORD, "x", next(l));
    }

    @Test
    public void testIgnoreSurroundingSpacesWhitespaceDelimiter() throws IOException {
        final CSVFormat f = CSVFormat.TDF;
        final Lexer l = lexer("a\t \tb", f);
        assertToken(Token.Type.TOKEN, "a", next(l));
        assertToken(Token.Type.TOKEN, "", next(l));
        assertToken(Token.Type.EOF, "b", next(l));
    }

    @Test
    public void testFirstEol() throws IOException {
        Lexer l = lexer("a\nb\r\n", CSVFormat.DEFAULT);
        assertNull(l.getFirstEol());
        next(l);
        assertEquals("\n", l.getFirstEol());
        next(l);
        assertEquals("\n", l.getFirstEol());

        l = lexer("a\r\nb\n", CSVFormat.DEFAULT);
        next(l);
        assertEquals("\r\n", l.getFirstEol());

        l = lexer("a\rb\n", CSVFormat.DEFAULT);
        next(l);
        assertEquals("\r", l.getFirstEol());
    }

    @Test
    public void testReadEndOfLine() throws IOException {
        final Lexer l = lexer("\nx", CSVFormat.DEFAULT);
        assertTrue(l.readEndOfLine('\n'));
        assertFalse(l.readEndOfLine('x'));
        assertTrue(l.readEndOfLine('\r'));
    }

    @Test
    public void testReadEndOfLineCrLf() throws IOException {
        final Lexer l = lexer("\n", CSVFormat.DEFAULT);
        assertTrue(l.readEndOfLine('\r'));
        assertEquals("\r\n", l.getFirstEol());
    }

    @Test
    public void testPredicates() {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setCommentMarker('#').setEscape('\\').get();
        final Lexer l = lexer("", f);
        assertTrue(l.isCommentStart('#'));
        assertFalse(l.isCommentStart('x'));
        assertTrue(l.isEscape('\\'));
        assertFalse(l.isEscape('x'));
        assertTrue(l.isQuoteChar('"'));
        assertFalse(l.isQuoteChar('x'));
        assertTrue(l.isEndOfFile(-1));
        assertFalse(l.isEndOfFile(0));
        assertTrue(l.isStartOfLine('\n'));
        assertTrue(l.isStartOfLine('\r'));
        assertTrue(l.isStartOfLine(Constants.UNDEFINED));
        assertFalse(l.isStartOfLine('a'));
        assertFalse(l.isStartOfLine(-1));
    }

    @Test
    public void testDisabledMetaCharsNotMatched() {
        final Lexer l = lexer("", CSVFormat.newFormat(',').builder().setQuote((Character) null).get());
        assertFalse(l.isEscape('a'));
        assertFalse(l.isCommentStart('#'));
        assertFalse(l.isQuoteChar('"'));
        assertFalse(l.isQuoteChar(-1));
        assertFalse(l.isEscape(Constants.UNDEFINED + 1));
    }

    @Test
    public void testReadEscape() throws IOException {
        final CSVFormat f = CSVFormat.DEFAULT.builder().setEscape('\\').setDelimiter(';').get();
        assertEquals('\r', lexer("r", f).readEscape());
        assertEquals('\n', lexer("n", f).readEscape());
        assertEquals('\t', lexer("t", f).readEscape());
        assertEquals('\b', lexer("b", f).readEscape());
        assertEquals('\f', lexer("f", f).readEscape());
        assertEquals(';', lexer(";", f).readEscape());
        assertEquals('\\', lexer("\\", f).readEscape());
        assertEquals(-1, lexer("z", f).readEscape());
        assertThrows(CSVException.class, () -> lexer("", f).readEscape());
    }

    @Test
    public void testTrimTrailingSpaces() {
        final Lexer l = lexer("", CSVFormat.DEFAULT);
        StringBuilder sb = new StringBuilder("ab \t\n");
        l.trimTrailingSpaces(sb);
        assertEquals("ab", sb.toString());
        sb = new StringBuilder("   ");
        l.trimTrailingSpaces(sb);
        assertEquals("", sb.toString());
        sb = new StringBuilder("a b");
        l.trimTrailingSpaces(sb);
        assertEquals("a b", sb.toString());
        sb = new StringBuilder();
        l.trimTrailingSpaces(sb);
        assertEquals("", sb.toString());
    }

    @Test
    public void testCountersAndClose() throws IOException {
        final Lexer l = new Lexer(CSVFormat.DEFAULT,
                new ExtendedBufferedReader(new StringReader("ab,c\nd"), java.nio.charset.StandardCharsets.UTF_8, true));
        assertFalse(l.isClosed());
        assertEquals(0, l.getCharacterPosition());
        assertEquals(0, l.getBytesRead());
        assertEquals(0, l.getCurrentLineNumber());
        next(l);
        assertEquals(3, l.getCharacterPosition());
        assertEquals(3, l.getBytesRead());
        assertEquals(1, l.getCurrentLineNumber());
        l.close();
        assertTrue(l.isClosed());
    }

    @Test
    public void testNextTokenEmptyLineAtEndIgnored() throws IOException {
        final Lexer l = lexer("a\n\n", CSVFormat.DEFAULT);
        assertToken(Token.Type.EORECORD, "a", next(l));
        assertToken(Token.Type.EOF, "", next(l));
    }
}
