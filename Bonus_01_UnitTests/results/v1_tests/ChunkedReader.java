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

import java.io.IOException;
import java.io.Reader;

/**
 * A reader that returns at most a fixed number of characters per read call.
 */
final class ChunkedReader extends Reader {

    private final String data;
    private final int chunk;
    private int pos;

    ChunkedReader(final String data, final int chunk) {
        this.data = data;
        this.chunk = chunk;
    }

    @Override
    public void close() {
        // nothing to release
    }

    @Override
    public int read(final char[] cbuf, final int off, final int len) throws IOException {
        if (pos >= data.length()) {
            return -1;
        }
        final int n = Math.min(Math.min(chunk, len), data.length() - pos);
        data.getChars(pos, pos + n, cbuf, off);
        pos += n;
        return n;
    }
}
