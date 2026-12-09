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
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.Closeable;
import java.io.IOException;

import org.junit.jupiter.api.Test;

class CloseableUtilsTest {

    /** Closeable that records close and can be told to fail on close. */
    private static final class Recording implements Closeable {
        boolean closed;
        RuntimeException closeRuntime;
        IOException closeIo;

        @Override
        public void close() throws IOException {
            closed = true;
            if (closeRuntime != null) {
                throw closeRuntime;
            }
            if (closeIo != null) {
                throw closeIo;
            }
        }
    }

    @Test
    void testCloseSuppressingWithNullCloseableDoesNothing() {
        final IllegalStateException failure = new IllegalStateException("boom");
        CloseableUtils.closeSuppressing(null, failure);
        assertEquals(0, failure.getSuppressed().length);
    }

    @Test
    void testCloseSuppressingAddsCloseIoFailure() {
        final Recording closeable = new Recording();
        closeable.closeIo = new IOException("close failed");
        final IllegalStateException failure = new IllegalStateException("boom");
        CloseableUtils.closeSuppressing(closeable, failure);
        assertTrue(closeable.closed);
        assertEquals(1, failure.getSuppressed().length);
        assertSame(closeable.closeIo, failure.getSuppressed()[0]);
    }

    @Test
    void testCloseSuppressingAddsCloseRuntimeFailure() {
        final Recording closeable = new Recording();
        closeable.closeRuntime = new IllegalArgumentException("bad close");
        final IOException failure = new IOException("boom");
        CloseableUtils.closeSuppressing(closeable, failure);
        assertEquals(1, failure.getSuppressed().length);
        assertEquals("bad close", failure.getSuppressed()[0].getMessage());
    }

    @Test
    void testCloseSuppressingIgnoresSameInstanceAsFailure() {
        final IOException same = new IOException("same");
        final Recording closeable = new Recording();
        closeable.closeIo = same;
        CloseableUtils.closeSuppressing(closeable, same);
        assertTrue(closeable.closed);
        assertEquals(0, same.getSuppressed().length);
    }

    @Test
    void testCloseSuppressingRequiresFailure() {
        final NullPointerException e = assertThrows(NullPointerException.class,
                () -> CloseableUtils.closeSuppressing(new Recording(), null));
        assertEquals("failure", e.getMessage());
    }

    @Test
    void testUseRunsActionAndClosesOnSuccess() throws IOException {
        final Recording closeable = new Recording();
        final boolean[] ran = { false };
        CloseableUtils.use(closeable, c -> {
            assertSame(closeable, c);
            ran[0] = true;
        });
        assertTrue(ran[0]);
        assertTrue(closeable.closed);
    }

    @Test
    void testUseClosesAndRethrowsIoFailureWithSuppressedCloseFailure() {
        final Recording closeable = new Recording();
        closeable.closeIo = new IOException("close failed");
        final IOException action = new IOException("action failed");
        final IOException thrown = assertThrows(IOException.class, () -> CloseableUtils.use(closeable, c -> {
            throw action;
        }));
        assertSame(action, thrown);
        assertTrue(closeable.closed);
        assertEquals(1, thrown.getSuppressed().length);
        assertSame(closeable.closeIo, thrown.getSuppressed()[0]);
    }

    @Test
    void testUseClosesAndRethrowsRuntimeFailure() {
        final Recording closeable = new Recording();
        assertThrows(IllegalStateException.class, () -> CloseableUtils.use(closeable, c -> {
            throw new IllegalStateException("runtime");
        }));
        assertTrue(closeable.closed);
    }

    @Test
    void testUsePropagatesCloseFailureAfterSuccessfulAction() {
        final Recording closeable = new Recording();
        closeable.closeIo = new IOException("close only");
        final IOException e = assertThrows(IOException.class, () -> CloseableUtils.use(closeable, c -> {
        }));
        assertEquals("close only", e.getMessage());
    }

    @Test
    void testUseWithNullCloseableInvokesActionWithNull() throws IOException {
        final boolean[] called = { false };
        CloseableUtils.use(null, c -> {
            assertEquals(null, c);
            called[0] = true;
        });
        assertTrue(called[0]);
    }

    @Test
    void testUseRequiresAction() {
        final NullPointerException e = assertThrows(NullPointerException.class,
                () -> CloseableUtils.use(new Recording(), null));
        assertEquals("action", e.getMessage());
    }
}
