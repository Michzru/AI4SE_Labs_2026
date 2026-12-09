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
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TokenTest {

    @Test
    void testNewTokenIsInvalidAndEmpty() {
        final Token token = new Token();
        assertEquals(Token.Type.INVALID, token.type);
        assertEquals(0, token.content.length());
        assertFalse(token.isReady);
        assertFalse(token.isQuoted);
        assertFalse(token.isEscaped);
        assertEquals("INVALID []", token.toString());
    }

    @Test
    void testResetClearsAllState() {
        final Token token = new Token();
        token.type = Token.Type.EORECORD;
        token.content.append("value");
        token.isReady = true;
        token.isQuoted = true;
        token.isEscaped = true;
        token.reset();
        assertEquals(Token.Type.INVALID, token.type);
        assertEquals(0, token.content.length());
        assertFalse(token.isReady);
        assertFalse(token.isQuoted);
        assertFalse(token.isEscaped);
    }

    @Test
    void testToStringShowsTypeAndContent() {
        final Token token = new Token();
        token.type = Token.Type.TOKEN;
        token.content.append("x");
        assertEquals("TOKEN [x]", token.toString());
        token.type = Token.Type.COMMENT;
        assertEquals("COMMENT [x]", token.toString());
    }

    @Test
    void testTypeEnumHasAllStates() {
        assertEquals(5, Token.Type.values().length);
        assertTrue(Token.Type.valueOf("EOF") == Token.Type.EOF);
    }
}
