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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.junit.jupiter.api.Test;

class ExtendedBufferedReaderTest {

    private static ExtendedBufferedReader reader(final String s) {
        return new ExtendedBufferedReader(new StringReader(s));
    }

    private static ExtendedBufferedReader trackingReader(final String s) {
        return new ExtendedBufferedReader(new StringReader(s), StandardCharsets.UTF_8, true);
    }

    @Test
    void testReadReturnsCharactersAndTracksLastChar() throws IOException {
        final ExtendedBufferedReader r = reader("ab");
        assertEquals(0, r.getLineNumber());
        assertEquals('a', r.read());
        assertEquals('a', r.getLastChar());
        assertEquals(1, r.getPosition());
        assertEquals('b', r.read());
        assertEquals(IOUtils.EOF, r.read());
        assertEquals(IOUtils.EOF, r.getLastChar());
    }

    @Test
    void testLineNumberWithLfLineEndings() throws IOException {
        final ExtendedBufferedReader r = reader("a\nb");
        r.read();
        assertEquals(1, r.getLineNumber());
        r.read();
        assertEquals(1, r.getLineNumber());
        r.read();
        assertEquals(2, r.getLineNumber());
        r.read();
        assertEquals(2, r.getLineNumber());
    }

    @Test
    void testLineNumberCountsCrLfAsOneLineBreak() throws IOException {
        final ExtendedBufferedReader r = reader("a\r\n");
        r.read();
        r.read();
        r.read();
        assertEquals(1, r.getLineNumber());
        assertEquals(3, r.getPosition());
    }

    @Test
    void testLineNumberCountsCrAsLineBreak() throws IOException {
        final ExtendedBufferedReader r = reader("a\rb");
        r.read();
        r.read();
        assertEquals(1, r.getLineNumber());
        r.read();
        assertEquals(2, r.getLineNumber());
    }

    @Test
    void testPeekDoesNotConsume() throws IOException {
        final ExtendedBufferedReader r = reader("abc");
        final char[] buf = new char[2];
        assertEquals(2, r.peek(buf));
        assertEquals('a', buf[0]);
        assertEquals('b', buf[1]);
        assertEquals('a', r.read());
    }

    @Test
    void testPeekWithEmptyArrayReturnsZero() throws IOException {
        assertEquals(0, reader("abc").peek(new char[0]));
    }

    @Test
    void testPeekAtEndReturnsEof() throws IOException {
        final ExtendedBufferedReader r = reader("");
        assertEquals(IOUtils.EOF, r.peek(new char[3]));
    }

    @Test
    void testReadArrayUpdatesPositionAndLastChar() throws IOException {
        final ExtendedBufferedReader r = reader("abcd");
        final char[] buf = new char[5];
        assertEquals(0, r.read(buf, 0, 0));
        assertEquals(4, r.read(buf, 0, 5));
        assertEquals('d', r.getLastChar());
        assertEquals(4, r.getPosition());
        assertEquals(IOUtils.EOF, r.read(buf, 0, 1));
        assertEquals(IOUtils.EOF, r.getLastChar());
    }

    @Test
    void testReadArrayCountsLineBreaks() throws IOException {
        final ExtendedBufferedReader r = reader("a\r\nb\nc\rd");
        final char[] buf = new char[16];
        assertEquals(8, r.read(buf, 0, 16));
        assertEquals(4, r.getLineNumber());
    }

    @Test
    void testReadLineVariants() throws IOException {
        final ExtendedBufferedReader r = reader("a\r\nb\nc\rd");
        final List<String> lines = new ArrayList<>();
        String line;
        while ((line = r.readLine()) != null) {
            lines.add(line);
        }
        assertEquals(java.util.Arrays.asList("a", "b", "c", "d"), lines);
    }

    @Test
    void testReadLineOnEmptyInputIsNull() throws IOException {
        assertNull(reader("").readLine());
    }

    @Test
    void testReadLineWithTrailingCrAtEndOfInput() throws IOException {
        assertEquals("x", reader("x\r").readLine());
    }

    @Test
    void testMarkAndResetRestoreState() throws IOException {
        final ExtendedBufferedReader r = reader("abc");
        r.read();
        r.mark(10);
        r.read();
        r.read();
        r.reset();
        assertEquals(1, r.getPosition());
        assertEquals('a', r.getLastChar());
        assertEquals('b', r.read());
    }

    @Test
    void testBytesReadTrackingUtf8() throws IOException {
        final ExtendedBufferedReader r = trackingReader("é😀x");
        r.read();
        assertEquals(2, r.getBytesRead());
        r.read();
        assertEquals(2, r.getBytesRead());
        r.read();
        assertEquals(6, r.getBytesRead());
        r.read();
        assertEquals(7, r.getBytesRead());
    }

    @Test
    void testBytesReadTrackingWithArrayRead() throws IOException {
        final ExtendedBufferedReader r = trackingReader("éa");
        final char[] buf = new char[2];
        assertEquals(2, r.read(buf, 0, 2));
        assertEquals(3, r.getBytesRead());
    }

    @Test
    void testBytesReadWithoutTrackingStaysZero() throws IOException {
        final ExtendedBufferedReader r = reader("é");
        r.read();
        assertEquals(0, r.getBytesRead());
    }

    @Test
    void testLoneLowSurrogateCannotBeEncoded() {
        final ExtendedBufferedReader r = trackingReader("\uDC00");
        assertThrows(CharacterCodingException.class, r::read);
    }

    @Test
    void testCloseSetsLastCharToEof() throws IOException {
        final ExtendedBufferedReader r = reader("abc");
        r.read();
        r.close();
        assertEquals(IOUtils.EOF, r.getLastChar());
    }

    @Test
    void testInitialLineNumberIsZeroAndTrueAfterSingleLine() throws IOException {
        final ExtendedBufferedReader r = reader("x");
        assertEquals(0, r.getLineNumber());
        assertTrue(r.getBytesRead() == 0);
    }

    /** Reader that returns at most one character per call, to force partial reads. */
    private static final class OneCharReader extends Reader {
        private final String text;
        private int pos;

        OneCharReader(final String text) {
            this.text = text;
        }

        @Override
        public int read(final char[] cbuf, final int off, final int len) {
            if (pos >= text.length()) {
                return -1;
            }
            cbuf[off] = text.charAt(pos++);
            return 1;
        }

        @Override
        public void close() {
            // nothing to release
        }
    }

    @Test
    void testReadArrayAssemblesPartialReads() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new OneCharReader("abc\r\nd"));
        final char[] buf = new char[10];
        assertEquals(6, r.read(buf, 0, 10));
        assertEquals("abc\r\nd", new String(buf, 0, 6));
        assertEquals(2, r.getLineNumber());
    }

    @Test
    void testPeekAssemblesPartialReads() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new OneCharReader("abcd"));
        final char[] buf = new char[3];
        assertEquals(3, r.peek(buf));
        assertEquals("abc", new String(buf));
        assertEquals('a', r.read());
    }

    @Test
    void testArrayReadAfterCarriageReturnDoesNotCountLfTwice() throws IOException {
        final ExtendedBufferedReader r = reader("\r\nx");
        assertEquals('\r', r.read());
        final char[] buf = new char[2];
        assertEquals(2, r.read(buf, 0, 2));
        assertEquals(2, r.getLineNumber());
    }

    @Test
    void testArrayReadCountsLeadingLfAfterOtherCharacter() throws IOException {
        final ExtendedBufferedReader r = reader("a\nb");
        assertEquals('a', r.read());
        final char[] buf = new char[1];
        assertEquals(1, r.read(buf, 0, 1));
        assertEquals(1, r.getLineNumber());
    }

    @Test
    void testUtf16BomIsExcludedFromByteCounts() throws IOException {
        final ExtendedBufferedReader r = new ExtendedBufferedReader(new StringReader("a😀"),
                StandardCharsets.UTF_16, true);
        r.read();
        assertEquals(2, r.getBytesRead());
        r.read();
        assertEquals(2, r.getBytesRead());
        r.read();
        assertEquals(6, r.getBytesRead());
    }
}
