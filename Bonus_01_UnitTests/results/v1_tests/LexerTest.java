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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link Lexer}.
 */
class LexerTest {

    private static final CSVFormat ESCAPE = CSVFormat.DEFAULT.builder().setEscape('\\').get();
    private static final CSVFormat COMMENT = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();

    private static Lexer lexer(final CSVFormat format, final String input) {
        return new Lexer(format, new ExtendedBufferedReader(new StringReader(input)));
    }

    /** Lexes everything and returns "TYPE:content" per token, with a trailing '!' when the token is ready (data at EOF). */
    private static List<String> lex(final CSVFormat format, final String input) throws IOException {
        final Lexer lexer = lexer(format, input);
        final List<String> result = new ArrayList<>();
        final Token token = new Token();
        do {
            token.reset();
            lexer.nextToken(token);
            result.add(token.type + ":" + token.content + (token.isReady ? "!" : ""));
        } while (token.type != Token.Type.EOF && result.size() < 50);
        return result;
    }

    private static List<String> list(final String... values) {
        return Arrays.asList(values);
    }

    @Test
    void testSimpleTokens() throws IOException {
        assertEquals(list("TOKEN:a", "EORECORD:b", "EOF:"), lex(CSVFormat.DEFAULT, "a,b\n"));
    }

    @Test
    void testDataAtEof() throws IOException {
        assertEquals(list("TOKEN:a", "EOF:b!"), lex(CSVFormat.DEFAULT, "a,b"));
    }

    @Test
    void testEmptyInput() throws IOException {
        assertEquals(list("EOF:"), lex(CSVFormat.DEFAULT, ""));
    }

    @Test
    void testTrailingDelimiterAtEof() throws IOException {
        assertEquals(list("TOKEN:a", "EOF:!"), lex(CSVFormat.DEFAULT, "a,"));
    }

    @Test
    void testEmptyTokens() throws IOException {
        assertEquals(list("TOKEN:", "TOKEN:", "EORECORD:", "EOF:"), lex(CSVFormat.DEFAULT, ",,\n"));
    }

    @Test
    void testQuotedToken() throws IOException {
        assertEquals(list("TOKEN:a,b", "EORECORD:c", "EOF:"), lex(CSVFormat.DEFAULT, "\"a,b\",c\n"));
    }

    @Test
    void testQuotedTokenFlags() throws IOException {
        final Lexer lexer = lexer(CSVFormat.DEFAULT, "\"a\"");
        final Token token = new Token();
        lexer.nextToken(token);
        assertTrue(token.isQuoted);
        assertTrue(token.isReady);
        assertFalse(token.isEscaped);
        assertEquals(Token.Type.EOF, token.type);
    }

    @Test
    void testQuotedTokenEndsWithEol() throws IOException {
        assertEquals(list("EORECORD:a", "EOF:"), lex(CSVFormat.DEFAULT, "\"a\"\n"));
        assertEquals(list("EORECORD:a", "EOF:"), lex(CSVFormat.DEFAULT, "\"a\"\r\n"));
    }

    @Test
    void testDoubledQuoteInsideQuotedToken() throws IOException {
        assertEquals(list("EOF:a\"b!"), lex(CSVFormat.DEFAULT, "\"a\"\"b\""));
        assertEquals(list("EOF:\"!"), lex(CSVFormat.DEFAULT, "\"\"\"\""));
    }

    @Test
    void testEmbeddedNewlineInQuotedToken() throws IOException {
        assertEquals(list("EORECORD:a\nb", "EOF:"), lex(CSVFormat.DEFAULT, "\"a\nb\"\n"));
    }

    @Test
    void testWhitespaceAfterClosingQuoteIsSkipped() throws IOException {
        assertEquals(list("TOKEN:a", "EOF:b!"), lex(CSVFormat.DEFAULT, "\"a\" \t ,b"));
    }

    @Test
    void testInvalidCharacterAfterClosingQuote() {
        final CSVException e = assertThrows(CSVException.class, () -> lex(CSVFormat.DEFAULT, "\"a\"x,b"));
        assertEquals("Invalid character between encapsulated token and delimiter at line: 1, position: 4", e.getMessage());
    }

    @Test
    void testTrailingDataIsAppended() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setTrailingData(true).get();
        assertEquals(list("TOKEN:axy", "EOF:b!"), lex(format, "\"a\"xy,b"));
    }

    @Test
    void testUnterminatedQuoteFails() {
        final CSVException e = assertThrows(CSVException.class, () -> lex(CSVFormat.DEFAULT, "a\n\"abc"));
        assertEquals("(startline 2) EOF reached before encapsulated token finished", e.getMessage());
    }

    @Test
    void testUnterminatedQuoteLenientEof() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setLenientEof(true).get();
        assertEquals(list("EOF:abc!"), lex(format, "\"abc"));
    }

    @Test
    void testQuoteInsideSimpleTokenIsLiteral() throws IOException {
        assertEquals(list("EOF:a\"b!"), lex(CSVFormat.DEFAULT, "a\"b"));
    }

    @Test
    void testEscapedDelimiterAndSequences() throws IOException {
        assertEquals(list("EOF:a,b!"), lex(ESCAPE, "a\\,b"));
        assertEquals(list("EOF:a\nb!"), lex(ESCAPE, "a\\nb"));
        assertEquals(list("EOF:a\rb!"), lex(ESCAPE, "a\\rb"));
        assertEquals(list("EOF:a\tb!"), lex(ESCAPE, "a\\tb"));
        assertEquals(list("EOF:a\bb!"), lex(ESCAPE, "a\\bb"));
        assertEquals(list("EOF:a\fb!"), lex(ESCAPE, "a\\fb"));
        assertEquals(list("EOF:a\\b!"), lex(ESCAPE, "a\\\\b"));
        assertEquals(list("EOF:a\"b!"), lex(ESCAPE, "a\\\"b"));
    }

    @Test
    void testEscapedLiteralControlCharacters() throws IOException {
        assertEquals(list("EOF:a\nb!"), lex(ESCAPE, "a\\\nb"));
        assertEquals(list("EOF:a\rb!"), lex(ESCAPE, "a\\\rb"));
        assertEquals(list("EOF:a\fb!"), lex(ESCAPE, "a\\\fb"));
        assertEquals(list("EOF:a\tb!"), lex(ESCAPE, "a\\\tb"));
        assertEquals(list("EOF:a\bb!"), lex(ESCAPE, "a\\\bb"));
    }

    @Test
    void testEscapeBeforeOrdinaryCharacterIsKept() throws IOException {
        assertEquals(list("EOF:a\\xb!"), lex(ESCAPE, "a\\xb"));
    }

    @Test
    void testEscapeAtEofFails() {
        final CSVException e = assertThrows(CSVException.class, () -> lex(ESCAPE, "a\\"));
        assertEquals("EOF while processing escape sequence", e.getMessage());
    }

    @Test
    void testEscapeMarksTokenAsEscaped() throws IOException {
        final Lexer lexer = lexer(ESCAPE, "a\\,b");
        final Token token = new Token();
        lexer.nextToken(token);
        assertTrue(token.isEscaped);
        final Lexer plain = lexer(ESCAPE, "a\\xb");
        final Token plainToken = new Token();
        plain.nextToken(plainToken);
        assertFalse(plainToken.isEscaped);
    }

    @Test
    void testEscapeInsideQuotedToken() throws IOException {
        assertEquals(list("EOF:a\"b!"), lex(ESCAPE, "\"a\\\"b\""));
        assertEquals(list("EOF:a\nb!"), lex(ESCAPE, "\"a\\nb\""));
    }

    @Test
    void testEscapeEqualToQuoteUsesQuoteSemantics() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setEscape('"').get();
        assertEquals(list("EOF:a\"b!"), lex(format, "\"a\"\"b\""));
    }

    @Test
    void testComments() throws IOException {
        assertEquals(list("COMMENT:hello", "EORECORD:a", "EOF:"), lex(COMMENT, "# hello \na\n"));
    }

    @Test
    void testCommentAtEndOfInputWithoutNewline() throws IOException {
        assertEquals(list("COMMENT:tail", "EOF:"), lex(COMMENT, "#tail"));
    }

    @Test
    void testCommentMarkerOnly() throws IOException {
        assertEquals(list("EOF:"), lex(COMMENT, "#"));
    }

    @Test
    void testCommentMarkerNotAtLineStartIsData() throws IOException {
        assertEquals(list("EOF:a#b!"), lex(COMMENT, "a#b"));
        assertEquals(list("TOKEN:a", "EOF:#b!"), lex(COMMENT, "a,#b"));
    }

    @Test
    void testNoCommentMarkerTreatsHashAsData() throws IOException {
        assertEquals(list("EOF:#a!"), lex(CSVFormat.DEFAULT, "#a"));
    }

    @Test
    void testIgnoreEmptyLines() throws IOException {
        assertEquals(list("EORECORD:a", "EORECORD:b", "EOF:"), lex(CSVFormat.DEFAULT, "a\n\n\nb\n"));
        assertEquals(list("EORECORD:a", "EOF:"), lex(CSVFormat.DEFAULT, "a\n\n"));
    }

    @Test
    void testKeepEmptyLines() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setIgnoreEmptyLines(false).get();
        assertEquals(list("EORECORD:a", "EORECORD:", "EORECORD:b", "EOF:"), lex(format, "a\n\nb\n"));
    }

    @Test
    void testIgnoreSurroundingSpaces() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setIgnoreSurroundingSpaces(true).get();
        assertEquals(list("TOKEN:a b", "EOF:c!"), lex(format, "  a b  ,  c  "));
        assertEquals(list("TOKEN:", "EOF:b!"), lex(format, "   ,b"));
        assertEquals(list("TOKEN:a", "EOF:b!"), lex(format, " \"a\" , b"));
        assertEquals(list("EORECORD:a", "EOF:"), lex(format, "a  \n"));
    }

    @Test
    void testIgnoreSurroundingSpacesWithWhitespaceDelimiter() throws IOException {
        assertEquals(list("TOKEN:", "TOKEN:", "EOF:a!"), lex(CSVFormat.TDF, " \t\ta"));
    }

    @Test
    void testKeepSurroundingSpaces() throws IOException {
        assertEquals(list("TOKEN: a ", "EOF: b !"), lex(CSVFormat.DEFAULT, " a , b "));
    }

    @Test
    void testMultiCharacterDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").get();
        assertEquals(list("TOKEN:a", "TOKEN:b", "EOF:c!"), lex(format, "a||b||c"));
        assertEquals(list("EOF:a|b!"), lex(format, "a|b"));
        assertEquals(list("EOF:a|!"), lex(format, "a|"));
        assertEquals(list("EORECORD:a|", "EOF:"), lex(format, "a|\n"));
        assertEquals(list("TOKEN:a", "EOF:!"), lex(format, "a||"));
    }

    @Test
    void testMultiCharacterDelimiterInsideQuotes() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").get();
        assertEquals(list("TOKEN:a||b", "EOF:c!"), lex(format, "\"a||b\"||c"));
    }

    @Test
    void testEscapedMultiCharacterDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").setEscape('\\').get();
        assertEquals(list("EOF:a||b!"), lex(format, "a\\|\\|b"));
        assertEquals(list("EOF:a|x!"), lex(format, "a\\|x"));
        assertEquals(list("TOKEN:a||b", "EOF:c!"), lex(format, "a\\|\\|b||c"));
    }

    @Test
    void testFirstEol() throws IOException {
        for (final String[] c : new String[][] { { "a\r\nb\n", "\r\n" }, { "a\nb\r\n", "\n" }, { "a\rb\n", "\r" } }) {
            final Lexer lexer = lexer(CSVFormat.DEFAULT, c[0]);
            assertNull(lexer.getFirstEol());
            final Token token = new Token();
            while (token.type != Token.Type.EOF) {
                token.reset();
                lexer.nextToken(token);
            }
            assertEquals(c[1], lexer.getFirstEol());
        }
    }

    @Test
    void testReadEndOfLine() throws IOException {
        final Lexer lexer = lexer(CSVFormat.DEFAULT, "x\r\n\n");
        assertFalse(lexer.readEndOfLine('x'));
        assertNull(lexer.getFirstEol());
        final ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader("\r\n\n"));
        final Lexer lexer2 = new Lexer(CSVFormat.DEFAULT, reader);
        assertTrue(lexer2.readEndOfLine(reader.read()));
        assertEquals("\r\n", lexer2.getFirstEol());
        assertEquals('\n', reader.getLastChar());
        assertTrue(lexer2.readEndOfLine(reader.read()));
        assertEquals("\r\n", lexer2.getFirstEol());
    }

    @Test
    void testReadEndOfLineLoneCrAndLf() throws IOException {
        final ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader("\rx"));
        final Lexer lexer = new Lexer(CSVFormat.DEFAULT, reader);
        assertTrue(lexer.readEndOfLine(reader.read()));
        assertEquals("\r", lexer.getFirstEol());
        final Lexer lexer2 = lexer(CSVFormat.DEFAULT, "");
        assertTrue(lexer2.readEndOfLine('\n'));
        assertEquals("\n", lexer2.getFirstEol());
        assertFalse(lexer2.readEndOfLine(-1));
        assertFalse(lexer2.readEndOfLine('\t'));
    }

    @Test
    void testReadEscape() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setEscape('\\').setCommentMarker('#').setDelimiter(";").get();
        final String chars = "rntbf\r\n\f\t\b\\\"#;xQ";
        final int[] expected = { '\r', '\n', '\t', '\b', '\f', '\r', '\n', '\f', '\t', '\b', '\\', '"', '#', ';', -1, -1 };
        final Lexer lexer = lexer(format, chars);
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], lexer.readEscape(), "index " + i);
        }
    }

    @Test
    void testReadEscapeEof() {
        final Lexer lexer = lexer(ESCAPE, "");
        assertThrows(CSVException.class, lexer::readEscape);
    }

    @Test
    void testIsEscapeDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").setEscape('\\').get();
        assertTrue(lexer(format, "|\\|x").isEscapeDelimiter());
        assertFalse(lexer(format, "|x|").isEscapeDelimiter());
        assertFalse(lexer(format, "x\\|").isEscapeDelimiter());
        assertFalse(lexer(format, "|\\x").isEscapeDelimiter());
        assertFalse(lexer(format, "").isEscapeDelimiter());
        final ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader("|\\|x"));
        assertTrue(new Lexer(format, reader).isEscapeDelimiter());
        assertEquals('x', reader.read());
    }

    @Test
    void testIsDelimiter() throws IOException {
        final Lexer single = lexer(CSVFormat.DEFAULT, "");
        assertTrue(single.isDelimiter(','));
        assertFalse(single.isDelimiter(';'));
        assertFalse(single.isDelimiter(-1));
        final CSVFormat multi = CSVFormat.DEFAULT.builder().setDelimiter("ab").get();
        assertTrue(lexer(multi, "b").isDelimiter('a'));
        assertFalse(lexer(multi, "c").isDelimiter('a'));
        assertFalse(lexer(multi, "").isDelimiter('a'));
        assertFalse(lexer(multi, "b").isDelimiter('x'));
    }

    @Test
    void testCharacterPredicates() {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setEscape('\\').setCommentMarker('#').get();
        final Lexer lexer = lexer(format, "");
        assertTrue(lexer.isCommentStart('#'));
        assertFalse(lexer.isCommentStart('x'));
        assertTrue(lexer.isEscape('\\'));
        assertFalse(lexer.isEscape('x'));
        assertTrue(lexer.isQuoteChar('"'));
        assertFalse(lexer.isQuoteChar('x'));
        assertTrue(lexer.isEndOfFile(-1));
        assertFalse(lexer.isEndOfFile('x'));
        assertTrue(lexer.isStartOfLine('\n'));
        assertTrue(lexer.isStartOfLine('\r'));
        assertTrue(lexer.isStartOfLine(Constants.UNDEFINED));
        assertFalse(lexer.isStartOfLine('x'));
        assertFalse(lexer.isStartOfLine(-1));
    }

    @Test
    void testDisabledCharactersNeverMatch() {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setQuote(null).get();
        final Lexer lexer = lexer(format, "");
        assertFalse(lexer.isCommentStart('#'));
        assertFalse(lexer.isEscape('\\'));
        assertFalse(lexer.isQuoteChar('"'));
        assertFalse(lexer.isCommentStart(Constants.UNDEFINED + 1));
    }

    @Test
    void testTrimTrailingSpaces() {
        final Lexer lexer = lexer(CSVFormat.DEFAULT, "");
        final String[][] cases = { { "abc", "abc" }, { "abc  ", "abc" }, { "  abc", "  abc" }, { "a b \t\n", "a b" }, { "   ", "" }, { "", "" }, { "a", "a" },
                { " ", "" } };
        for (final String[] c : cases) {
            final StringBuilder sb = new StringBuilder(c[0]);
            lexer.trimTrailingSpaces(sb);
            assertEquals(c[1], sb.toString(), "input '" + c[0] + "'");
        }
    }

    @Test
    void testPositionsAndLineNumber() throws IOException {
        final Lexer lexer = lexer(CSVFormat.DEFAULT, "ab,c\nd");
        assertEquals(0, lexer.getCharacterPosition());
        assertEquals(0, lexer.getBytesRead());
        final Token token = new Token();
        lexer.nextToken(token);
        assertEquals(3, lexer.getCharacterPosition());
        assertEquals(1, lexer.getCurrentLineNumber());
        lexer.nextToken(token.type == Token.Type.TOKEN ? reset(token) : token);
        assertEquals(5, lexer.getCharacterPosition());
        assertEquals(1, lexer.getCurrentLineNumber());
    }

    private static Token reset(final Token token) {
        token.reset();
        return token;
    }

    @Test
    void testCloseAndIsClosed() throws IOException {
        final Lexer lexer = lexer(CSVFormat.DEFAULT, "a");
        assertFalse(lexer.isClosed());
        lexer.close();
        assertTrue(lexer.isClosed());
    }

    @Test
    void testBytesReadDelegates() throws IOException {
        final Lexer lexer = new Lexer(CSVFormat.DEFAULT,
                new ExtendedBufferedReader(new StringReader("ab,c"), java.nio.charset.StandardCharsets.UTF_8, true));
        final Token token = new Token();
        lexer.nextToken(token);
        assertEquals(3, lexer.getBytesRead());
    }

    @Test
    void testNextTokenReturnsItsArgument() throws IOException {
        final String[] inputs = { "\n", "", "#", "#x\n", "a", "a,b", "\"a\"", "x\n" };
        for (final String input : inputs) {
            final Lexer lexer = lexer(COMMENT, input);
            final Token token = new Token();
            assertSame(token, lexer.nextToken(token), "input '" + input.replace("\n", "\\n") + "'");
        }
    }

    @Test
    void testStaleDelimiterLookAheadIsCleared() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("abc").get();
        assertEquals(list("TOKEN:1", "EOF:2ab!"), lex(format, "1abc2ab"));
    }

    @Test
    void testStaleEscapedDelimiterLookAheadIsCleared() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").setEscape('\\').get();
        assertEquals(list("TOKEN:a||b", "EOF:c|!"), lex(format, "a\\|\\|b||c\\|"));
    }

    @Test
    void testEscapedThreeCharacterDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("abc").setEscape('\\').get();
        assertEquals(list("EOF:xabcy!"), lex(format, "x\\a\\b\\cy"));
        assertEquals(list("EOF:xa\bcy!"), lex(format, "x\\a\\b\\cy".replace("\\c", "c")));
    }

    @Test
    void testLineBreakAfterDelimiterWithIgnoredSurroundingSpaces() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setIgnoreSurroundingSpaces(true).get();
        assertEquals(list("TOKEN:a", "EORECORD:", "EOF:b!"), lex(format, "a,\nb"));
    }
}
