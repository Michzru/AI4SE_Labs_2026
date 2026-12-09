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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link ExtendedBufferedReader}.
 */
class ExtendedBufferedReaderTest {

    private static ExtendedBufferedReader reader(final String s) {
        return new ExtendedBufferedReader(new StringReader(s));
    }

    @Test
    void testInitialState() {
        try (ExtendedBufferedReader br = reader("abc")) {
            assertEquals(Constants.UNDEFINED, br.getLastChar());
            assertEquals(0, br.getLineNumber());
            assertEquals(0, br.getPosition());
            assertEquals(0, br.getBytesRead());
        } catch (final IOException e) {
            throw new AssertionError(e);
        }
    }

    @Test
    void testReadSingleCharsAndLastChar() throws IOException {
        try (ExtendedBufferedReader br = reader("ab")) {
            assertEquals('a', br.read());
            assertEquals('a', br.getLastChar());
            assertEquals(1, br.getPosition());
            assertEquals('b', br.read());
            assertEquals('b', br.getLastChar());
            assertEquals(2, br.getPosition());
            assertEquals(-1, br.read());
            assertEquals(-1, br.getLastChar());
            assertEquals(3, br.getPosition());
        }
    }

    @Test
    void testLineNumberWithMixedLineEndings() throws IOException {
        try (ExtendedBufferedReader br = reader("a\nb\r\nc\rd")) {
            assertEquals('a', br.read());
            assertEquals(1, br.getLineNumber());
            assertEquals('\n', br.read());
            assertEquals(1, br.getLineNumber());
            assertEquals('b', br.read());
            assertEquals(2, br.getLineNumber());
            assertEquals('\r', br.read());
            assertEquals(2, br.getLineNumber());
            assertEquals('\n', br.read());
            assertEquals(2, br.getLineNumber());
            assertEquals('c', br.read());
            assertEquals(3, br.getLineNumber());
            assertEquals('\r', br.read());
            assertEquals(3, br.getLineNumber());
            assertEquals('d', br.read());
            assertEquals(4, br.getLineNumber());
            assertEquals(-1, br.read());
            assertEquals(4, br.getLineNumber());
        }
    }

    @Test
    void testLineNumberAtEofAfterNewline() throws IOException {
        try (ExtendedBufferedReader br = reader("a\n")) {
            br.read();
            br.read();
            assertEquals(1, br.getLineNumber());
            assertEquals(-1, br.read());
            assertEquals(1, br.getLineNumber());
        }
    }

    @Test
    void testLineNumberAtEofAfterCr() throws IOException {
        try (ExtendedBufferedReader br = reader("a\r")) {
            br.read();
            br.read();
            assertEquals(-1, br.read());
            assertEquals(1, br.getLineNumber());
        }
    }

    @Test
    void testLineNumberEmptyInput() throws IOException {
        try (ExtendedBufferedReader br = reader("")) {
            assertEquals(-1, br.read());
            assertEquals(1, br.getLineNumber());
            assertEquals(-1, br.read());
            assertEquals(1, br.getLineNumber());
        }
    }

    @Test
    void testReadBufferZeroLength() throws IOException {
        try (ExtendedBufferedReader br = reader("abc")) {
            final char[] buf = new char[3];
            assertEquals(0, br.read(buf, 0, 0));
            assertEquals(Constants.UNDEFINED, br.getLastChar());
            assertEquals(0, br.getPosition());
        }
    }

    @Test
    void testReadBuffer() throws IOException {
        try (ExtendedBufferedReader br = reader("abcdef")) {
            final char[] buf = new char[10];
            assertEquals(4, br.read(buf, 2, 4));
            assertArrayEquals(new char[] { 0, 0, 'a', 'b', 'c', 'd', 0, 0, 0, 0 }, buf);
            assertEquals('d', br.getLastChar());
            assertEquals(4, br.getPosition());
            assertEquals(1, br.getLineNumber());
            assertEquals(2, br.read(buf, 0, 4));
            assertEquals('f', br.getLastChar());
            assertEquals(6, br.getPosition());
            assertEquals(-1, br.read(buf, 0, 4));
            assertEquals(-1, br.getLastChar());
            assertEquals(5, br.getPosition());
        }
    }

    @Test
    void testReadBufferLineNumbers() throws IOException {
        try (ExtendedBufferedReader br = reader("a\nb\r\nc\rd\n")) {
            final char[] buf = new char[20];
            assertEquals(9, br.read(buf, 0, 20));
            assertEquals(4, br.getLineNumber());
            assertEquals('\n', br.getLastChar());
        }
    }

    @Test
    void testReadBufferLfAfterCrAcrossReads() throws IOException {
        try (ExtendedBufferedReader br = reader("a\r\nb")) {
            final char[] buf = new char[2];
            assertEquals(2, br.read(buf, 0, 2));
            assertEquals('\r', br.getLastChar());
            assertEquals(1, br.getLineNumber());
            assertEquals(1, br.read(buf, 0, 1));
            assertEquals('\n', buf[0]);
            // LF directly after a CR (lastChar) must not be counted twice
            assertEquals(1, br.getLineNumber());
        }
    }

    @Test
    void testReadBufferLfAfterLfCountsTwice() throws IOException {
        try (ExtendedBufferedReader br = reader("\n\n")) {
            final char[] buf = new char[2];
            assertEquals(2, br.read(buf, 0, 2));
            assertEquals(2, br.getLineNumber());
        }
    }

    @Test
    void testReadBufferLfAtOffsetUsesPreviousBufferChar() throws IOException {
        try (ExtendedBufferedReader br = reader("x\r\n")) {
            final char[] buf = new char[5];
            assertEquals(3, br.read(buf, 1, 3));
            assertEquals(1, br.getLineNumber());
        }
    }

    @Test
    void testReadBufferCrCountsEachCr() throws IOException {
        try (ExtendedBufferedReader br = reader("\r\r")) {
            final char[] buf = new char[2];
            assertEquals(2, br.read(buf, 0, 2));
            assertEquals(2, br.getLineNumber());
        }
    }

    @Test
    void testReadBufferFillsFromShortReads() throws IOException {
        final ChunkedReader chunked = new ChunkedReader("abcdef", 2);
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(chunked)) {
            final char[] buf = new char[6];
            assertEquals(6, br.read(buf, 0, 6));
            assertArrayEquals("abcdef".toCharArray(), buf);
            assertEquals(6, br.getPosition());
        }
    }

    @Test
    void testPeek() throws IOException {
        try (ExtendedBufferedReader br = reader("abc")) {
            final char[] two = new char[2];
            assertEquals(2, br.peek(two));
            assertArrayEquals(new char[] { 'a', 'b' }, two);
            assertEquals(0, br.getPosition());
            assertEquals(Constants.UNDEFINED, br.getLastChar());
            assertEquals('a', br.read());
            final char[] five = new char[5];
            assertEquals(2, br.peek(five));
            assertArrayEquals(new char[] { 'b', 'c', 0, 0, 0 }, five);
            assertEquals(0, br.peek(new char[0]));
            assertEquals('b', br.read());
            assertEquals('c', br.read());
            assertEquals(-1, br.peek(new char[1]));
        }
    }

    @Test
    void testPeekSingleChar() throws IOException {
        try (ExtendedBufferedReader br = reader("x")) {
            assertEquals('x', br.peek());
            assertEquals('x', br.peek());
            assertEquals('x', br.read());
            assertEquals(-1, br.peek());
        }
    }

    @Test
    void testPeekAcrossShortReads() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new ChunkedReader("abcd", 1))) {
            final char[] buf = new char[3];
            assertEquals(3, br.peek(buf));
            assertArrayEquals(new char[] { 'a', 'b', 'c' }, buf);
        }
    }

    @Test
    void testMarkAndReset() throws IOException {
        try (ExtendedBufferedReader br = reader("a\nb\nc")) {
            br.read();
            br.read();
            br.mark(10);
            assertEquals('b', br.read());
            assertEquals('\n', br.read());
            assertEquals(2, br.getLineNumber());
            assertEquals(4, br.getPosition());
            br.reset();
            assertEquals('\n', br.getLastChar());
            assertEquals(2, br.getPosition());
            assertEquals(1, br.getLineNumber());
            assertEquals('b', br.read());
        }
    }

    @Test
    void testMarkAndResetRestoresBytesRead() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("abcd"), StandardCharsets.UTF_8, true)) {
            br.read();
            br.mark(10);
            br.read();
            br.read();
            assertEquals(3, br.getBytesRead());
            br.reset();
            assertEquals(1, br.getBytesRead());
        }
    }

    @Test
    void testReadLine() throws IOException {
        try (ExtendedBufferedReader br = reader("a\r\nb\nc\r\rd")) {
            assertEquals("a", br.readLine());
            assertEquals("b", br.readLine());
            assertEquals("c", br.readLine());
            assertEquals("", br.readLine());
            assertEquals("d", br.readLine());
            assertNull(br.readLine());
        }
    }

    @Test
    void testReadLineEmptyAndBlank() throws IOException {
        try (ExtendedBufferedReader br = reader("")) {
            assertNull(br.readLine());
        }
        try (ExtendedBufferedReader br = reader("\n")) {
            assertEquals("", br.readLine());
            assertNull(br.readLine());
        }
    }

    @Test
    void testReadLineAdvancesPositionAndLineNumber() throws IOException {
        try (ExtendedBufferedReader br = reader("ab\r\ncd")) {
            assertEquals("ab", br.readLine());
            assertEquals(4, br.getPosition());
            assertEquals(1, br.getLineNumber());
            assertEquals("cd", br.readLine());
            assertEquals(2, br.getLineNumber());
        }
    }

    @Test
    void testCloseSetsLastCharToEof() throws IOException {
        final ExtendedBufferedReader br = reader("abc");
        br.read();
        br.close();
        assertEquals(-1, br.getLastChar());
        assertEquals(true, br.isClosed());
    }

    @Test
    void testBytesReadNotTrackedWithoutFlagOrCharset() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("abc"), StandardCharsets.UTF_8, false)) {
            br.read();
            assertEquals(0, br.getBytesRead());
        }
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("abc"), null, true)) {
            br.read();
            assertEquals(0, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadUtf8Single() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("aé€"), StandardCharsets.UTF_8, true)) {
            assertEquals('a', br.read());
            assertEquals(1, br.getBytesRead());
            assertEquals('é', br.read());
            assertEquals(3, br.getBytesRead());
            assertEquals('€', br.read());
            assertEquals(6, br.getBytesRead());
            assertEquals(-1, br.read());
            assertEquals(6, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadSurrogatePairSingle() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("😀"), StandardCharsets.UTF_8, true)) {
            br.read();
            assertEquals(0, br.getBytesRead());
            br.read();
            assertEquals(4, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadLoneLowSurrogateFails() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("\uDE00"), StandardCharsets.UTF_8, true)) {
            assertThrows(CharacterCodingException.class, br::read);
        }
    }

    @Test
    void testBytesReadBuffer() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("a€😀z"), StandardCharsets.UTF_8, true)) {
            final char[] buf = new char[10];
            assertEquals(5, br.read(buf, 0, 10));
            assertEquals(1 + 3 + 4 + 1, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadBufferPairSplitAcrossReads() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("😀"), StandardCharsets.UTF_8, true)) {
            final char[] buf = new char[1];
            assertEquals(1, br.read(buf, 0, 1));
            assertEquals(0, br.getBytesRead());
            assertEquals(1, br.read(buf, 0, 1));
            assertEquals(4, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadBufferLoneLowSurrogateFails() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("a\uDE00"), StandardCharsets.UTF_8, true)) {
            final char[] buf = new char[2];
            assertThrows(CharacterCodingException.class, () -> br.read(buf, 0, 2));
        }
    }

    @Test
    void testBytesReadBufferAtEofKeepsCount() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("ab"), StandardCharsets.UTF_8, true)) {
            final char[] buf = new char[2];
            assertEquals(2, br.read(buf, 0, 2));
            assertEquals(-1, br.read(buf, 0, 2));
            assertEquals(2, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadUtf16SkipsByteOrderMark() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("ab"), StandardCharsets.UTF_16, true)) {
            br.read();
            assertEquals(2, br.getBytesRead());
            br.read();
            assertEquals(4, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadUtf16Buffer() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("abc"), StandardCharsets.UTF_16, true)) {
            final char[] buf = new char[3];
            assertEquals(3, br.read(buf, 0, 3));
            assertEquals(6, br.getBytesRead());
        }
    }

    @Test
    void testBytesReadUtf16SurrogatePair() throws IOException {
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("\uD83D\uDE00"), StandardCharsets.UTF_16, true)) {
            br.read();
            assertEquals(0, br.getBytesRead());
            br.read();
            assertEquals(4, br.getBytesRead());
        }
        try (ExtendedBufferedReader br = new ExtendedBufferedReader(new StringReader("\uD83D\uDE00"), StandardCharsets.UTF_16, true)) {
            final char[] buf = new char[2];
            assertEquals(2, br.read(buf, 0, 2));
            assertEquals(4, br.getBytesRead());
        }
    }
}
