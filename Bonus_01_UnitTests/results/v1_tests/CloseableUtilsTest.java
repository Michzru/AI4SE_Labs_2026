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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link CloseableUtils}.
 */
class CloseableUtilsTest {

    /** Records close calls and optionally throws on close. */
    private static final class RecordingCloseable implements Closeable {
        private final Throwable toThrow;
        private int closeCount;

        RecordingCloseable(final Throwable toThrow) {
            this.toThrow = toThrow;
        }

        @Override
        public void close() throws IOException {
            closeCount++;
            if (toThrow instanceof IOException) {
                throw (IOException) toThrow;
            }
            if (toThrow instanceof RuntimeException) {
                throw (RuntimeException) toThrow;
            }
            if (toThrow instanceof Error) {
                throw (Error) toThrow;
            }
        }
    }

    @Test
    void testCloseSuppressingNullFailure() {
        final RecordingCloseable closeable = new RecordingCloseable(null);
        final NullPointerException e = assertThrows(NullPointerException.class, () -> CloseableUtils.closeSuppressing(closeable, null));
        assertEquals("failure", e.getMessage());
        assertEquals(0, closeable.closeCount);
    }

    @Test
    void testCloseSuppressingClosesAndAddsNothingOnSuccess() {
        final RecordingCloseable closeable = new RecordingCloseable(null);
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(closeable, failure);
        assertEquals(1, closeable.closeCount);
        assertEquals(0, failure.getSuppressed().length);
    }

    @Test
    void testCloseSuppressingNullCloseable() {
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(null, failure);
        assertEquals(0, failure.getSuppressed().length);
    }

    @Test
    void testCloseSuppressingAddsIoException() {
        final IOException closeFailure = new IOException("c");
        final RecordingCloseable closeable = new RecordingCloseable(closeFailure);
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(closeable, failure);
        assertArrayEquals(new Throwable[] { closeFailure }, failure.getSuppressed());
    }

    @Test
    void testCloseSuppressingAddsRuntimeException() {
        final RuntimeException closeFailure = new IllegalStateException("c");
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(new RecordingCloseable(closeFailure), failure);
        assertArrayEquals(new Throwable[] { closeFailure }, failure.getSuppressed());
    }

    @Test
    void testCloseSuppressingAddsError() {
        final Error closeFailure = new AssertionError("c");
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(new RecordingCloseable(closeFailure), failure);
        assertArrayEquals(new Throwable[] { closeFailure }, failure.getSuppressed());
    }

    @Test
    void testCloseSuppressingDoesNotSuppressItself() {
        final IOException same = new IOException("same");
        final RecordingCloseable closeable = new RecordingCloseable(same);
        CloseableUtils.closeSuppressing(closeable, same);
        assertEquals(1, closeable.closeCount);
        assertEquals(0, same.getSuppressed().length);
    }

    @Test
    void testUseNullAction() {
        final RecordingCloseable closeable = new RecordingCloseable(null);
        final NullPointerException e = assertThrows(NullPointerException.class, () -> CloseableUtils.use(closeable, null));
        assertEquals("action", e.getMessage());
        assertEquals(0, closeable.closeCount);
    }

    @Test
    void testUseClosesAfterSuccess() throws IOException {
        final RecordingCloseable closeable = new RecordingCloseable(null);
        final AtomicInteger calls = new AtomicInteger();
        CloseableUtils.use(closeable, c -> {
            assertSame(closeable, c);
            assertEquals(0, closeable.closeCount);
            calls.incrementAndGet();
        });
        assertEquals(1, calls.get());
        assertEquals(1, closeable.closeCount);
    }

    @Test
    void testUseCloseFailureAfterSuccessPropagates() {
        final IOException closeFailure = new IOException("close");
        final RecordingCloseable closeable = new RecordingCloseable(closeFailure);
        final IOException e = assertThrows(IOException.class, () -> CloseableUtils.use(closeable, c -> { }));
        assertSame(closeFailure, e);
        assertEquals(1, closeable.closeCount);
    }

    @Test
    void testUseActionIoExceptionClosesAndRethrows() {
        final IOException actionFailure = new IOException("action");
        final IOException closeFailure = new IOException("close");
        final RecordingCloseable closeable = new RecordingCloseable(closeFailure);
        final IOException e = assertThrows(IOException.class, () -> CloseableUtils.use(closeable, c -> {
            throw actionFailure;
        }));
        assertSame(actionFailure, e);
        assertEquals(1, closeable.closeCount);
        assertArrayEquals(new Throwable[] { closeFailure }, e.getSuppressed());
    }

    @Test
    void testUseActionRuntimeExceptionClosesAndRethrows() {
        final RuntimeException actionFailure = new IllegalArgumentException("action");
        final RecordingCloseable closeable = new RecordingCloseable(null);
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> CloseableUtils.use(closeable, c -> {
            throw actionFailure;
        }));
        assertSame(actionFailure, e);
        assertEquals(1, closeable.closeCount);
        assertEquals(0, e.getSuppressed().length);
    }

    @Test
    void testUseActionErrorClosesAndRethrows() {
        final Error actionFailure = new AssertionError("action");
        final RecordingCloseable closeable = new RecordingCloseable(null);
        final AssertionError e = assertThrows(AssertionError.class, () -> CloseableUtils.use(closeable, c -> {
            throw actionFailure;
        }));
        assertSame(actionFailure, e);
        assertEquals(1, closeable.closeCount);
    }

    @Test
    void testUseNullCloseable() throws IOException {
        final AtomicInteger calls = new AtomicInteger();
        CloseableUtils.use(null, c -> {
            assertTrue(c == null);
            calls.incrementAndGet();
        });
        assertEquals(1, calls.get());
    }
}
