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

import org.junit.jupiter.api.Test;

/**
 * Tests the simple enums {@link QuoteMode} and {@link DuplicateHeaderMode}.
 */
class EnumsTest {

    @Test
    void testDuplicateHeaderModeValues() {
        assertArrayEquals(new DuplicateHeaderMode[] { DuplicateHeaderMode.ALLOW_ALL, DuplicateHeaderMode.ALLOW_EMPTY, DuplicateHeaderMode.DISALLOW },
                DuplicateHeaderMode.values());
        for (final DuplicateHeaderMode mode : DuplicateHeaderMode.values()) {
            assertEquals(mode, DuplicateHeaderMode.valueOf(mode.name()));
        }
    }

    @Test
    void testQuoteModeValues() {
        assertArrayEquals(new QuoteMode[] { QuoteMode.ALL, QuoteMode.ALL_NON_NULL, QuoteMode.MINIMAL, QuoteMode.NON_NUMERIC, QuoteMode.NONE },
                QuoteMode.values());
        for (final QuoteMode mode : QuoteMode.values()) {
            assertEquals(mode, QuoteMode.valueOf(mode.name()));
        }
    }
}
