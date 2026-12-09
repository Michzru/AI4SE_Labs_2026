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
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

class CSVRecordTest {

    enum Header {
        NAME, AGE
    }

    private static CSVRecord parse(final String csv, final CSVFormat format) throws IOException {
        try (CSVParser parser = CSVParser.parse(csv, format)) {
            return parser.iterator().next();
        }
    }

    private static CSVRecord named(final String csv) throws IOException {
        return parse(csv, CSVFormat.DEFAULT.withFirstRecordAsHeader());
    }

    @Test
    void testGetByIndex() throws IOException {
        final CSVRecord record = parse("a,b\n", CSVFormat.DEFAULT);
        assertEquals("a", record.get(0));
        assertEquals("b", record.get(1));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> record.get(2));
    }

    @Test
    void testGetByEnum() throws IOException {
        try (CSVParser parser = CSVParser.parse("Alice,30\n", CSVFormat.DEFAULT.withHeader(Header.class))) {
            final CSVRecord record = parser.iterator().next();
            assertEquals("Alice", record.get(Header.NAME));
            assertEquals("30", record.get(Header.AGE));
        }
    }

    @Test
    void testGetByNullEnumReportsMissingMapping() throws IOException {
        try (CSVParser parser = CSVParser.parse("Alice,30\n", CSVFormat.DEFAULT.withHeader(Header.class))) {
            final CSVRecord record = parser.iterator().next();
            final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> record.get((Enum<?>) null));
            assertEquals("Mapping for null not found, expected one of [NAME, AGE]", e.getMessage());
        }
    }

    @Test
    void testGetByNameWithoutHeaderThrows() throws IOException {
        final CSVRecord record = parse("a\n", CSVFormat.DEFAULT);
        final IllegalStateException e = assertThrows(IllegalStateException.class, () -> record.get("a"));
        assertEquals("No header mapping was specified, the record values can't be accessed by name", e.getMessage());
    }

    @Test
    void testGetByUnknownNameThrows() throws IOException {
        final CSVRecord record = named("a,b\n1,2\n");
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> record.get("x"));
        assertEquals("Mapping for x not found, expected one of [a, b]", e.getMessage());
    }

    @Test
    void testGetByNameOnShortRowThrows() throws IOException {
        final CSVParser parser = CSVParser.parse("a,b\n1\n", CSVFormat.DEFAULT.withFirstRecordAsHeader());
        final CSVRecord record = parser.iterator().next();
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> record.get("b"));
        assertEquals("Index for header 'b' is 1 but CSVRecord only has 1 values!", e.getMessage());
    }

    @Test
    void testGetByNameNullNameThrows() throws IOException {
        final CSVRecord record = named("a\n1\n");
        assertThrows(IllegalArgumentException.class, () -> record.get((String) null));
    }

    @Test
    void testDirectConstructionWithNullValuesIsEmpty() {
        final CSVRecord record = new CSVRecord(null, null, null, 1, 0, 0);
        assertEquals(0, record.size());
        assertEquals(0, record.values().length);
        assertFalse(record.hasComment());
        assertThrows(IllegalStateException.class, () -> record.get("x"));
    }

    @Test
    void testIsSetIndexBoundaries() {
        final CSVRecord record = new CSVRecord(null, new String[] { "a", "b" }, null, 1, 0, 0);
        assertFalse(record.isSet(-1));
        assertTrue(record.isSet(0));
        assertTrue(record.isSet(1));
        assertFalse(record.isSet(2));
    }

    @Test
    void testIsSetNameBoundaries() throws IOException {
        final CSVRecord record = named("a,b\n1\n");
        assertTrue(record.isSet("a"));
        assertFalse(record.isSet("b"));
        assertFalse(record.isSet("c"));
        assertFalse(record.isSet((String) null));
    }

    @Test
    void testIsMappedVariants() throws IOException {
        assertFalse(parse("a\n", CSVFormat.DEFAULT).isMapped("a"));
        final CSVRecord record = named("a\n1\n");
        assertTrue(record.isMapped("a"));
        assertFalse(record.isMapped(null));
        assertFalse(record.isMapped("z"));
    }

    @Test
    void testIsConsistentComparesWithHeaderCount() throws IOException {
        assertTrue(new CSVRecord(null, new String[] { "x" }, null, 1, 0, 0).isConsistent());
        final CSVParser parser = CSVParser.parse("a,b\n1\n1,2\n", CSVFormat.DEFAULT.withFirstRecordAsHeader());
        final java.util.Iterator<CSVRecord> it = parser.iterator();
        assertFalse(it.next().isConsistent());
        assertTrue(it.next().isConsistent());
    }

    @Test
    void testPutInFillsKnownNamesOnly() throws IOException {
        final CSVRecord record = named("a,b\n1\n");
        final Map<String, String> map = record.putIn(new HashMap<>());
        assertEquals(Collections.singletonMap("a", "1"), map);
    }

    @Test
    void testPutInWithoutHeaderReturnsSameMap() {
        final Map<String, String> map = new HashMap<>();
        final CSVRecord record = new CSVRecord(null, new String[] { "x" }, null, 1, 0, 0);
        assertSame(map, record.putIn(map));
        assertTrue(map.isEmpty());
    }

    @Test
    void testToMapKeepsHeaderOrder() throws IOException {
        final CSVRecord record = named("b,a\n2,1\n");
        final Map<String, String> expected = new LinkedHashMap<>();
        expected.put("b", "2");
        expected.put("a", "1");
        assertEquals(expected, record.toMap());
        assertEquals(Arrays.asList("b", "a"), new java.util.ArrayList<>(record.toMap().keySet()));
    }

    @Test
    void testToListIteratorAndStream() throws IOException {
        final CSVRecord record = parse("a,b,c\n", CSVFormat.DEFAULT);
        assertEquals(Arrays.asList("a", "b", "c"), record.toList());
        assertEquals(3, record.size());
        final java.util.List<String> fromIterator = new java.util.ArrayList<>();
        record.iterator().forEachRemaining(fromIterator::add);
        assertEquals(Arrays.asList("a", "b", "c"), fromIterator);
        assertEquals(Arrays.asList("a", "b", "c"), record.stream().collect(java.util.stream.Collectors.toList()));
    }

    @Test
    void testCommentAndHasComment() throws IOException {
        final CSVRecord commented = parse("#note\na\n", CSVFormat.DEFAULT.withCommentMarker('#'));
        assertTrue(commented.hasComment());
        assertEquals("note", commented.getComment());
        final CSVRecord plain = parse("a\n", CSVFormat.DEFAULT.withCommentMarker('#'));
        assertFalse(plain.hasComment());
        assertNull(plain.getComment());
    }

    @Test
    void testGetParserReturnsOwningParser() throws IOException {
        try (CSVParser parser = CSVParser.parse("a\n", CSVFormat.DEFAULT)) {
            final CSVRecord record = parser.iterator().next();
            assertSame(parser, record.getParser());
        }
        assertNull(new CSVRecord(null, new String[0], null, 1, 0, 0).getParser());
    }

    @Test
    void testIsSetAndSizeFromDirectConstruction() {
        final CSVRecord record = new CSVRecord(null, new String[] { "x", "" }, "c", 5, 2, 3);
        assertEquals(5, record.getRecordNumber());
        assertEquals(2, record.getCharacterPosition());
        assertEquals(3, record.getBytePosition());
        assertEquals("c", record.getComment());
        assertEquals("x", record.get(0));
        assertEquals("", record.get(1));
    }

    @Test
    void testToStringContainsFields() {
        assertEquals("CSVRecord [comment='cmt', recordNumber=7, values=[a, b]]",
                new CSVRecord(null, new String[] { "a", "b" }, "cmt", 7, 0, 0).toString());
        assertEquals("CSVRecord [comment='null', recordNumber=1, values=[]]",
                new CSVRecord(null, null, null, 1, 0, 0).toString());
    }
}
