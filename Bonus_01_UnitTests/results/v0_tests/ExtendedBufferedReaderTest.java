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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

public class ExtendedBufferedReaderTest {

    private static ExtendedBufferedReader reader(final String s) {
        return new ExtendedBufferedReader(new StringReader(s));
    }

    @Test
    public void testInitialState() {
        final ExtendedBufferedReader r = reader("abc");
        assertEquals(Constants.UNDEFINED, r.getLastChar());
        assertEquals(0, r.getLineNumber());
        assertEquals(0, r.getPosition());
        assertEquals(0, r.getBytesRead());
    }

    @Test
    public void testReadSingleChars() throws IOException {
        final ExtendedBufferedReader r = reader("ab");
        assertEquals('a', r.read());
        assertEquals('a', r.getLastChar());
        assertEquals(1, r.getPosition());
        assertEquals(1, r.getLineNumber());
        assertEquals('b', r.read());
        assertEquals(2, r.getPosition());
        assertEquals(-1, r.read());
        assertEquals(-1, r.getLastChar());
        assertEquals(3, r.getPosition());
        assertEquals(1, r.getLineNumber());
    }

    @Test
    public void testEmptyReaderLineNumber() throws IOException {
        final ExtendedBufferedReader r = reader("");
        assertEquals(-1, r.read());
        // NOTE: looks like a bug, asserting current behaviour
        assertEquals(1, r.getLineNumber());
    }

    @Test
    public void testLineNumberLf() throws IOException {
        final ExtendedBufferedReader r = reader("a\nb\n");
        r.read();
        assertEquals(1, r.getLineNumber());
        r.read(); // LF
        assertEquals(1, r.getLineNumber());
        r.read(); // b
        assertEquals(2, r.getLineNumber());
        r.read(); // LF
        assertEquals(2, r.getLineNumber());
        r.read(); // EOF
        assertEquals(2, r.getLineNumber());
    }

    @Test
    public void testLineNumberCrLfCountsOnce() throws IOException {
        final ExtendedBufferedReader r = reader("a\r\nb");
        while (r.read() != -1) {
            // consume
        }
        assertEquals(2, r.getLineNumber());
    }

    @Test
    public void testLineNumberLoneCr() throws IOException {
        final ExtendedBufferedReader r = reader("a\rb\r");
        while (r.read() != -1) {
            // consume
        }
        assertEquals(2, r.getLineNumber());
    }

    @Test
    public void testLineNumberUnterminatedLastLineCountedAtEof() throws IOException {
        final ExtendedBufferedReader r = reader("a\nb");
        while (r.read() != -1) {
            // consume
        }
        assertEquals(2, r.getLineNumber());
    }

    @Test
    public void testReadArrayZeroLength() throws IOException {
        final ExtendedBufferedReader r = reader("abc");
        assertEquals(0, r.read(new char[3], 0, 0));
        assertEquals(0, r.getPosition());
    }

    @Test
    public void testReadArray() throws IOException {
        final ExtendedBufferedReader r = reader("ab\r\ncd\nef");
        final char[] buf = new char[20];
        final int n = r.read(buf, 0, 20);
        assertEquals(9, n);
        assertEquals("ab\r\ncd\nef", new String(buf, 0, n));
        assertEquals('f', r.getLastChar());
        assertEquals(9, r.getPosition());
        assertEquals(3, r.getLineNumber());
        assertEquals(-1, r.read(buf, 0, 20));
        assertEquals(-1, r.getLastChar());
    }

    @Test
    public void testReadArrayWithOffset() throws IOException {
        final ExtendedBufferedReader r = reader("xyz");
        final char[] buf = new char[5];
        assertEquals(2, r.read(buf, 2, 2));
        assertArrayEquals(new char[] { 0, 0, 'x', 'y', 0 }, buf);
        assertEquals('y', r.getLastChar());
        assertEquals(2, r.getPosition());
    }

    @Test
    public void testReadArrayLfAfterCrAcrossCalls() throws IOException {
        final ExtendedBufferedReader r = reader("a\r\nb");
        final char[] buf = new char[2];
        assertEquals(2, r.read(buf, 0, 2)); // "a\r"
        assertEquals(1, r.getLineNumber());
        assertEquals(1, r.read(buf, 0, 1)); // "\n" after CR from previous call
        assertEquals(1, r.getLineNumber());
        assertEquals('\n', r.getLastChar());
    }

    @Test
    public void testReadArrayLfWithinBufferAfterCr() throws IOException {
        final ExtendedBufferedReader r = reader("\r\n\n");
        final char[] buf = new char[3];
        assertEquals(3, r.read(buf, 0, 3));
        assertEquals(2, r.getLineNumber());
    }

    @Test
    public void testReadLine() throws IOException {
        final ExtendedBufferedReader r = reader("one\ntwo\r\nthree\rfour");
        assertEquals("one", r.readLine());
        assertEquals("two", r.readLine());
        assertEquals("three", r.readLine());
        assertEquals("four", r.readLine());
        assertNull(r.readLine());
    }

    @Test
    public void testReadLineEmptyLines() throws IOException {
        final ExtendedBufferedReader r = reader("\n\nx\n");
        assertEquals("", r.readLine());
        assertEquals("", r.readLine());
        assertEquals("x", r.readLine());
        assertNull(r.readLine());
    }

    @Test
    public void testReadLineEmptyReader() throws IOException {
        assertNull(reader("").readLine());
    }

    @Test
    public void testPeekEmptyArray() throws IOException {
        final ExtendedBufferedReader r = reader("abc");
        assertEquals(0, r.peek(new char[0]));
    }

    @Test
    public void testPeekDoesNotConsume() throws IOException {
        final ExtendedBufferedReader r = reader("abcd");
        final char[] buf = new char[2];
        assertEquals(2, r.peek(buf));
        assertArrayEquals(new char[] { 'a', 'b' }, buf);
        assertEquals(0, r.getPosition());
        assertEquals('a', r.read());
    }

    @Test
    public void testPeekPartial() throws IOException {
        final ExtendedBufferedReader r = reader("ab");
        final char[] buf = new char[5];
        assertEquals(2, r.peek(buf));
        assertEquals('a', buf[0]);
        assertEquals('b', buf[1]);
    }

    @Test
    public void testPeekAtEof() throws IOException {
        final ExtendedBufferedReader r = reader("");
        assertEquals(-1, r.peek(new char[2]));
    }

    @Test
    public void testPeekSingle() throws IOException {
        final ExtendedBufferedReader r = reader("q");
        assertEquals('q', r.peek());
        assertEquals(0, r.getPosition());
    }

    @Test
    public void testMarkAndReset() throws IOException {
        final ExtendedBufferedReader r = reader("a\nb\nc");
        r.read();
        r.mark(10);
        r.read();
        r.read();
        r.read();
        assertEquals(4, r.getPosition());
        r.reset();
        assertEquals(1, r.getPosition());
        assertEquals('a', r.getLastChar());
        assertEquals(1, r.getLineNumber());
        assertEquals('\n', r.read());
        assertEquals(2, r.getPosition());
    }

    @Test
    public void testMarkResetRestoresBytesRead() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("abcd"), StandardCharsets.UTF_8, true);
        r.read();
        r.mark(10);
        r.read();
        r.read();
        assertEquals(3, r.getBytesRead());
        r.reset();
        assertEquals(1, r.getBytesRead());
    }

    @Test
    public void testClose() throws IOException {
        final ExtendedBufferedReader r = reader("abc");
        assertFalse(r.isClosed());
        r.close();
        assertTrue(r.isClosed());
        assertEquals(-1, r.getLastChar());
    }

    @Test
    public void testBytesReadNotTrackedWithoutFlag() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("abc"), StandardCharsets.UTF_8, false);
        r.read();
        r.read();
        assertEquals(0, r.getBytesRead());
    }

    @Test
    public void testBytesReadNotTrackedWithoutCharset() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("abc"), null, true);
        r.read();
        assertEquals(0, r.getBytesRead());
    }

    @Test
    public void testBytesReadUtf8Multibyte() throws IOException {
        final String s = "aé€😀";
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader(s), StandardCharsets.UTF_8, true);
        assertEquals('a', r.read());
        assertEquals(1, r.getBytesRead());
        r.read(); // e acute: 2 bytes
        assertEquals(3, r.getBytesRead());
        r.read(); // euro: 3 bytes
        assertEquals(6, r.getBytesRead());
        r.read(); // high surrogate: 0
        assertEquals(6, r.getBytesRead());
        r.read(); // low surrogate: 4 for pair
        assertEquals(10, r.getBytesRead());
        assertEquals(-1, r.read());
        assertEquals(10, r.getBytesRead());
    }

    @Test
    public void testBytesReadArrayUtf8() throws IOException {
        final String s = "aé€😀";
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader(s), StandardCharsets.UTF_8, true);
        final char[] buf = new char[10];
        assertEquals(5, r.read(buf, 0, 10));
        assertEquals(10, r.getBytesRead());
    }

    @Test
    public void testBytesReadUtf16BomIsSubtracted() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("ab"), StandardCharsets.UTF_16, true);
        r.read();
        r.read();
        assertEquals(4, r.getBytesRead());
    }

    @Test
    public void testBytesReadIsoLatin() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("éx"), StandardCharsets.ISO_8859_1, true);
        r.read();
        r.read();
        assertEquals(2, r.getBytesRead());
    }

    @Test
    public void testUnpairedLowSurrogateThrows() {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("a\uDE00"), StandardCharsets.UTF_8, true);
        assertThrows(CharacterCodingException.class, () -> {
            r.read();
            r.read();
        });
    }

    @Test
    public void testUnpairedLowSurrogateThrowsInArrayRead() {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("a\uDE00"), StandardCharsets.UTF_8, true);
        assertThrows(CharacterCodingException.class, () -> r.read(new char[4], 0, 4));
    }

    @Test
    public void testArrayReadAtEofWithEncoderKeepsBytes() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("ab"), StandardCharsets.UTF_8, true);
        final char[] buf = new char[4];
        assertEquals(2, r.read(buf, 0, 4));
        assertEquals(-1, r.read(buf, 0, 4));
        assertEquals(2, r.getBytesRead());
        // NOTE: looks like a bug, asserting current behaviour (EOF result -1 is added to position)
        assertEquals(1, r.getPosition());
    }

    @Test
    public void testArrayReadSpansMultipleUnderlyingReads() throws IOException {
        final ChunkedReader cr = new ChunkedReader("abcdef", 2);
        final ExtendedBufferedReader r = new ExtendedBufferedReader(cr);
        final char[] buf = new char[6];
        assertEquals(6, r.read(buf, 0, 6));
        assertEquals("abcdef", new String(buf));
    }

    /** Reader returning at most chunk chars per read call. */
    static final class ChunkedReader extends java.io.Reader {
        private final String s;
        private final int chunk;
        private int pos;

        ChunkedReader(final String s, final int chunk) {
            this.s = s;
            this.chunk = chunk;
        }

        @Override
        public int read(final char[] cbuf, final int off, final int len) {
            if (pos >= s.length()) {
                return -1;
            }
            final int n = Math.min(Math.min(len, chunk), s.length() - pos);
            s.getChars(pos, pos + n, cbuf, off);
            pos += n;
            return n;
        }

        @Override
        public void close() {
            // nothing
        }
    }
}
