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

public class CloseableUtilsTest {

    private static final class Res implements Closeable {
        int closed;
        Throwable toThrow;

        @Override
        public void close() throws IOException {
            closed++;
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
    public void testCloseSuppressingNullFailure() {
        assertThrows(NullPointerException.class, () -> CloseableUtils.closeSuppressing(new Res(), null));
    }

    @Test
    public void testCloseSuppressingNullCloseable() {
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(null, failure);
        assertEquals(0, failure.getSuppressed().length);
    }

    @Test
    public void testCloseSuppressingClosesAndNoSuppressed() {
        final Res r = new Res();
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(r, failure);
        assertEquals(1, r.closed);
        assertEquals(0, failure.getSuppressed().length);
    }

    @Test
    public void testCloseSuppressingIOException() {
        final Res r = new Res();
        final IOException closeFailure = new IOException("c");
        r.toThrow = closeFailure;
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(r, failure);
        assertArrayEquals(new Throwable[] { closeFailure }, failure.getSuppressed());
    }

    @Test
    public void testCloseSuppressingRuntimeException() {
        final Res r = new Res();
        final RuntimeException closeFailure = new IllegalStateException("c");
        r.toThrow = closeFailure;
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(r, failure);
        assertArrayEquals(new Throwable[] { closeFailure }, failure.getSuppressed());
    }

    @Test
    public void testCloseSuppressingError() {
        final Res r = new Res();
        final Error closeFailure = new AssertionError("c");
        r.toThrow = closeFailure;
        final Exception failure = new Exception("f");
        CloseableUtils.closeSuppressing(r, failure);
        assertArrayEquals(new Throwable[] { closeFailure }, failure.getSuppressed());
    }

    @Test
    public void testCloseSuppressingSameThrowableNotSelfSuppressed() {
        final Res r = new Res();
        final IOException same = new IOException("same");
        r.toThrow = same;
        CloseableUtils.closeSuppressing(r, same);
        assertEquals(0, same.getSuppressed().length);
    }

    @Test
    public void testUseNullAction() {
        assertThrows(NullPointerException.class, () -> CloseableUtils.use(new Res(), null));
    }

    @Test
    public void testUseSuccessClosesOnce() throws IOException {
        final Res r = new Res();
        final AtomicInteger calls = new AtomicInteger();
        CloseableUtils.use(r, c -> {
            assertSame(r, c);
            assertEquals(0, r.closed);
            calls.incrementAndGet();
        });
        assertEquals(1, calls.get());
        assertEquals(1, r.closed);
    }

    @Test
    public void testUseSuccessCloseFails() {
        final Res r = new Res();
        r.toThrow = new IOException("close");
        final IOException e = assertThrows(IOException.class, () -> CloseableUtils.use(r, c -> { }));
        assertEquals("close", e.getMessage());
    }

    @Test
    public void testUseActionIOExceptionClosesAndRethrows() {
        final Res r = new Res();
        final IOException failure = new IOException("action");
        final IOException e = assertThrows(IOException.class, () -> CloseableUtils.use(r, c -> {
            throw failure;
        }));
        assertSame(failure, e);
        assertEquals(1, r.closed);
    }

    @Test
    public void testUseActionRuntimeExceptionWithCloseFailureSuppressed() {
        final Res r = new Res();
        final IOException closeFailure = new IOException("close");
        r.toThrow = closeFailure;
        final IllegalArgumentException failure = new IllegalArgumentException("action");
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> CloseableUtils.use(r, c -> {
            throw failure;
        }));
        assertSame(failure, e);
        assertEquals(1, r.closed);
        assertArrayEquals(new Throwable[] { closeFailure }, e.getSuppressed());
    }

    @Test
    public void testUseActionError() {
        final Res r = new Res();
        final Error failure = new StackOverflowError("so");
        final Error e = assertThrows(Error.class, () -> CloseableUtils.use(r, c -> {
            throw failure;
        }));
        assertSame(failure, e);
        assertEquals(1, r.closed);
        assertTrue(e.getSuppressed().length == 0);
    }

    @Test
    public void testUseNullCloseable() throws IOException {
        final AtomicInteger calls = new AtomicInteger();
        CloseableUtils.use(null, c -> calls.incrementAndGet());
        assertEquals(1, calls.get());
    }
}
