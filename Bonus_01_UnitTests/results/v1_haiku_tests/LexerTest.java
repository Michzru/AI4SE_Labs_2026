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
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.junit.jupiter.api.Test;

class LexerTest {

    private static Lexer lexer(final String input, final CSVFormat format) {
        return new Lexer(format, new ExtendedBufferedReader(new StringReader(input)));
    }

    /** Reads tokens until EOF and returns their Token.toString() values. */
    private static List<String> tokens(final String input, final CSVFormat format) throws IOException {
        final Lexer lexer = lexer(input, format);
        final List<String> out = new ArrayList<>();
        final Token token = new Token();
        do {
            token.reset();
            assertSame(token, lexer.nextToken(token));
            out.add(token.toString());
        } while (token.type != Token.Type.EOF);
        return out;
    }

    @Test
    void testSimpleLineTokens() throws IOException {
        assertEquals(java.util.Arrays.asList("TOKEN [a]", "EORECORD [b]", "EOF []"), tokens("a,b\n", CSVFormat.DEFAULT));
    }

    @Test
    void testEmptyInputIsEof() throws IOException {
        assertEquals(java.util.Collections.singletonList("EOF []"), tokens("", CSVFormat.DEFAULT));
    }

    @Test
    void testDelimiterAtEndProducesEofWithReadyData() throws IOException {
        final Lexer lexer = lexer("a,", CSVFormat.DEFAULT);
        final Token token = new Token();
        lexer.nextToken(token);
        assertEquals(Token.Type.TOKEN, token.type);
        token.reset();
        lexer.nextToken(token);
        assertEquals(Token.Type.EOF, token.type);
        assertTrue(token.isReady);
    }

    @Test
    void testQuotedTokenWithDoubledQuote() throws IOException {
        final Lexer lexer = lexer("\"a\"\"b\"\n", CSVFormat.DEFAULT);
        final Token token = new Token();
        lexer.nextToken(token);
        assertEquals(Token.Type.EORECORD, token.type);
        assertEquals("a\"b", token.content.toString());
        assertTrue(token.isQuoted);
        assertFalse(token.isEscaped);
    }

    @Test
    void testCommentTokenIsTrimmed() throws IOException {
        assertEquals(java.util.Arrays.asList("COMMENT [hi there]", "EOF []"),
                tokens("#hi there  \n", CSVFormat.DEFAULT.withCommentMarker('#')));
    }

    @Test
    void testHashIsDataWithoutCommentMarker() throws IOException {
        assertEquals(java.util.Arrays.asList("EORECORD [#a]", "EOF []"), tokens("#a\n", CSVFormat.DEFAULT));
    }

    @Test
    void testLeadingEmptyLinesIgnored() throws IOException {
        assertEquals(java.util.Arrays.asList("EORECORD [a]", "EOF []"), tokens("\n\na\n", CSVFormat.DEFAULT));
    }

    @Test
    void testEmptyLinesReturnedWhenNotIgnored() throws IOException {
        assertEquals(java.util.Arrays.asList("EORECORD []", "EORECORD [a]", "EOF []"),
                tokens("\na\n", CSVFormat.RFC4180));
    }

    @Test
    void testSurroundingSpacesAreIgnored() throws IOException {
        assertEquals(java.util.Arrays.asList("TOKEN [a]", "EORECORD [b]", "EOF []"),
                tokens(" a , b \n", CSVFormat.DEFAULT.withIgnoreSurroundingSpaces(true)));
    }

    @Test
    void testMultiCharDelimiterMatchesAndPartialMismatchIsData() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("::").get();
        assertEquals(java.util.Arrays.asList("TOKEN [a]", "EORECORD [b]", "EOF []"), tokens("a::b\n", format));
        assertEquals(java.util.Arrays.asList("EORECORD [a:x]", "EOF []"), tokens("a:x\n", format));
    }

    @Test
    void testIncompleteMultiCharDelimiterAtEndIsData() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").get();
        assertEquals(java.util.Collections.singletonList("EOF [a|]"), tokens("a|", format));
    }

    @Test
    void testEscapedDelimiterAndNewlineInSimpleToken() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withEscape('\\');
        assertEquals(java.util.Arrays.asList("EORECORD [a,b]", "EOF []"), tokens("a\\,b\n", format));
        assertEquals(java.util.Arrays.asList("EORECORD [a\nb]", "EOF []"), tokens("a\\nb\n", format));
    }

    @Test
    void testEscapedUnknownCharacterKeepsEscape() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.withEscape('\\');
        assertEquals(java.util.Arrays.asList("EORECORD [a\\zb]", "EOF []"), tokens("a\\zb\n", format));
    }

    @Test
    void testEscapedDelimiterSequenceForMultiCharDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").setEscape('\\').get();
        assertEquals(java.util.Arrays.asList("EORECORD [a||b]", "EOF []"), tokens("a\\|\\|b\n", format));
    }

    @Test
    void testEscapeAtEndOfInputThrows() {
        final Lexer lexer = lexer("a\\", CSVFormat.DEFAULT.withEscape('\\'));
        final Token token = new Token();
        final CSVException e = assertThrows(CSVException.class, () -> lexer.nextToken(token));
        assertEquals("EOF while processing escape sequence", e.getMessage());
    }

    @Test
    void testReadEscapeMapsControlLetters() throws IOException {
        final Lexer lexer = lexer("rntbf", CSVFormat.DEFAULT.withEscape('\\'));
        assertEquals(Constants.CR, lexer.readEscape());
        assertEquals(Constants.LF, lexer.readEscape());
        assertEquals(Constants.TAB, lexer.readEscape());
        assertEquals(Constants.BACKSPACE, lexer.readEscape());
        assertEquals(Constants.FF, lexer.readEscape());
    }

    @Test
    void testReadEscapeReturnsMetaCharactersAndLineBreaks() throws IOException {
        final Lexer lexer = lexer("\"\\\n\t", CSVFormat.DEFAULT.withEscape('\\'));
        assertEquals('"', lexer.readEscape());
        assertEquals('\\', lexer.readEscape());
        assertEquals(Constants.LF, lexer.readEscape());
        assertEquals(Constants.TAB, lexer.readEscape());
    }

    @Test
    void testReadEscapeUnknownCharacterReturnsEof() throws IOException {
        assertEquals(IOUtils.EOF, lexer("x", CSVFormat.DEFAULT.withEscape('\\')).readEscape());
    }

    @Test
    void testReadEscapeAtEndOfInputThrows() {
        final Lexer lexer = lexer("", CSVFormat.DEFAULT.withEscape('\\'));
        assertThrows(CSVException.class, lexer::readEscape);
    }

    @Test
    void testTrimTrailingSpaces() {
        final Lexer lexer = lexer("", CSVFormat.DEFAULT);
        final StringBuilder sb = new StringBuilder("ab  \t");
        lexer.trimTrailingSpaces(sb);
        assertEquals("ab", sb.toString());
        final StringBuilder empty = new StringBuilder("   ");
        lexer.trimTrailingSpaces(empty);
        assertEquals("", empty.toString());
        final StringBuilder none = new StringBuilder("x");
        lexer.trimTrailingSpaces(none);
        assertEquals("x", none.toString());
    }

    @Test
    void testFirstEndOfLineDetection() throws IOException {
        final Lexer crlf = lexer("a\r\n", CSVFormat.DEFAULT);
        crlf.nextToken(new Token());
        assertEquals("\r\n", crlf.getFirstEol());

        final Lexer lf = lexer("a\n", CSVFormat.DEFAULT);
        lf.nextToken(new Token());
        assertEquals("\n", lf.getFirstEol());

        final Lexer cr = lexer("a\r", CSVFormat.DEFAULT);
        cr.nextToken(new Token());
        assertEquals("\r", cr.getFirstEol());

        final Lexer none = lexer("a", CSVFormat.DEFAULT);
        none.nextToken(new Token());
        assertNull(none.getFirstEol());
    }

    @Test
    void testCharacterClassificationHelpers() throws IOException {
        final Lexer lexer = lexer("", CSVFormat.DEFAULT.withCommentMarker('#'));
        assertTrue(lexer.isDelimiter(','));
        assertFalse(lexer.isDelimiter('x'));
        assertTrue(lexer.isQuoteChar('"'));
        assertFalse(lexer.isQuoteChar('x'));
        assertFalse(lexer.isEscapeDelimiter());
        assertTrue(lexer.isCommentStart('#'));
        assertFalse(lexer.isCommentStart(','));
        assertTrue(lexer.isStartOfLine(Constants.LF));
        assertTrue(lexer.isStartOfLine(Constants.CR));
        assertTrue(lexer.isStartOfLine(Constants.UNDEFINED));
        assertFalse(lexer.isStartOfLine('a'));
        assertTrue(lexer.isEndOfFile(IOUtils.EOF));
        assertFalse(lexer.isEndOfFile('a'));
        assertFalse(lexer.isEscape('\\'));
    }

    @Test
    void testIsEscapeRecognisedWhenConfigured() {
        final Lexer lexer = lexer("", CSVFormat.DEFAULT.withEscape('\\'));
        assertTrue(lexer.isEscape('\\'));
        assertFalse(lexer.isEscape('a'));
    }

    @Test
    void testIsDelimiterWithSingleCharacter() throws IOException {
        final Lexer lexer = lexer(",x", CSVFormat.DEFAULT);
        assertTrue(lexer.isDelimiter(','));
        assertFalse(lexer.isDelimiter('x'));
    }

    @Test
    void testQuoteDisabledTreatsQuoteAsData() throws IOException {
        assertEquals(java.util.Arrays.asList("EORECORD [\"a\"]", "EOF []"),
                tokens("\"a\"\n", CSVFormat.DEFAULT.builder().setQuote((Character) null).get()));
    }

    @Test
    void testPositionAndLineAccessors() throws IOException {
        final Lexer lexer = lexer("a\nb", CSVFormat.DEFAULT);
        lexer.nextToken(new Token());
        assertEquals(2, lexer.getCharacterPosition());
        assertEquals(1, lexer.getCurrentLineNumber());
        assertEquals(0, lexer.getBytesRead());
    }

    @Test
    void testCloseClosesReader() throws IOException {
        final Lexer lexer = lexer("a", CSVFormat.DEFAULT);
        assertFalse(lexer.isClosed());
        lexer.close();
        assertTrue(lexer.isClosed());
    }

    @Test
    void testIncompleteMultiCharDelimiterStaysData() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("::").get();
        assertEquals(java.util.Arrays.asList("EORECORD [a:b]", "EOF []"), tokens("a:b\n", format));
    }

    @Test
    void testUnterminatedQuotedTokenWithLenientEofKeepsContent() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setLenientEof(true).get();
        assertEquals(java.util.Arrays.asList("EOF [abc]"), tokens("\"abc", format));
    }

    @Test
    void testEscapedMismatchInsideMultiCharDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").setEscape('\\').get();
        assertEquals(java.util.Arrays.asList("TOKEN [a|x]", "EORECORD [c]", "EOF []"), tokens("a\\|x||c\n", format));
    }

    @Test
    void testEscapedThreeCharacterDelimiter() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("|||").setEscape('\\').get();
        assertEquals(java.util.Arrays.asList("EORECORD [a|||b]", "EOF []"), tokens("a\\|\\|\\|b\n", format));
    }

    @Test
    void testStaleDelimiterBufferDoesNotMatchAtEndOfInput() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").get();
        assertEquals(java.util.Arrays.asList("TOKEN [a]", "EOF [|]"), tokens("a|||", format));
    }

    @Test
    void testOnlyEmptyLinesReachEof() throws IOException {
        assertEquals(java.util.Collections.singletonList("EOF []"), tokens("\n\n", CSVFormat.DEFAULT));
    }
}
