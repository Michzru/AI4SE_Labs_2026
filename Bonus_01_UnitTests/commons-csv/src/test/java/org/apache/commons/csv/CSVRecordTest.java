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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link CSVRecord}.
 */
class CSVRecordTest {

    private enum Col {
        A, B, C, MISSING
    }

    private static final CSVFormat HEADER_FORMAT = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();

    private static CSVRecord record(final String csv) throws IOException {
        final CSVParser parser = CSVParser.parse(csv, HEADER_FORMAT);
        return parser.iterator().next();
    }

    @Test
    void testGetByIndex() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        assertEquals("1", r.get(0));
        assertEquals("2", r.get(1));
        assertEquals("3", r.get(2));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> r.get(3));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> r.get(-1));
    }

    @Test
    void testGetByName() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        assertEquals("1", r.get("A"));
        assertEquals("3", r.get("C"));
    }

    @Test
    void testGetByNameUnknown() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> r.get("X"));
        assertEquals("Mapping for X not found, expected one of [A, B, C]", e.getMessage());
    }

    @Test
    void testGetByNameNull() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> r.get((String) null));
        assertEquals("Mapping for null not found, expected one of [A, B, C]", e.getMessage());
    }

    @Test
    void testGetByNameWithoutHeader() throws IOException {
        final CSVRecord r = CSVParser.parse("1,2\n", CSVFormat.DEFAULT).iterator().next();
        final IllegalStateException e = assertThrows(IllegalStateException.class, () -> r.get("A"));
        assertEquals("No header mapping was specified, the record values can't be accessed by name", e.getMessage());
    }

    @Test
    void testGetByNameShortRecord() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2\n");
        assertEquals("2", r.get("B"));
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> r.get("C"));
        assertEquals("Index for header 'C' is 2 but CSVRecord only has 2 values!", e.getMessage());
    }

    @Test
    void testGetByEnum() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        assertEquals("1", r.get(Col.A));
        assertEquals("2", r.get(Col.B));
        assertEquals("3", r.get(Col.C));
        assertThrows(IllegalArgumentException.class, () -> r.get(Col.MISSING));
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> r.get((Enum<?>) null));
        assertEquals("Mapping for null not found, expected one of [A, B, C]", e.getMessage());
    }

    @Test
    void testIsConsistent() throws IOException {
        assertTrue(record("A,B,C\n1,2,3\n").isConsistent());
        assertFalse(record("A,B,C\n1,2\n").isConsistent());
        assertFalse(record("A,B,C\n1,2,3,4\n").isConsistent());
        assertTrue(CSVParser.parse("1,2\n", CSVFormat.DEFAULT).iterator().next().isConsistent());
    }

    @Test
    void testIsMapped() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2\n");
        assertTrue(r.isMapped("A"));
        assertTrue(r.isMapped("C"));
        assertFalse(r.isMapped("X"));
        assertFalse(r.isMapped(null));
        assertFalse(CSVParser.parse("1,2\n", CSVFormat.DEFAULT).iterator().next().isMapped("A"));
    }

    @Test
    void testIsSetByIndex() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2\n");
        assertFalse(r.isSet(-1));
        assertTrue(r.isSet(0));
        assertTrue(r.isSet(1));
        assertFalse(r.isSet(2));
        assertFalse(r.isSet(3));
    }

    @Test
    void testIsSetByName() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2\n");
        assertTrue(r.isSet("A"));
        assertTrue(r.isSet("B"));
        assertFalse(r.isSet("C"));
        assertFalse(r.isSet("X"));
        assertFalse(r.isSet((String) null));
    }

    @Test
    void testPutInAndToMap() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        final Map<String, String> expected = new LinkedHashMap<>();
        expected.put("A", "1");
        expected.put("B", "2");
        expected.put("C", "3");
        assertEquals(expected, r.toMap());
        assertEquals(Arrays.asList("A", "B", "C"), new ArrayList<>(r.toMap().keySet()));
        final Map<String, String> target = new HashMap<>();
        target.put("keep", "x");
        assertSame(target, r.putIn(target));
        assertEquals(4, target.size());
        assertEquals("x", target.get("keep"));
        assertEquals("3", target.get("C"));
    }

    @Test
    void testPutInShortRecordSkipsMissing() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2\n");
        final Map<String, String> map = r.toMap();
        assertEquals(2, map.size());
        assertEquals("1", map.get("A"));
        assertEquals("2", map.get("B"));
        assertFalse(map.containsKey("C"));
    }

    @Test
    void testPutInWithoutHeaderLeavesMapUntouched() throws IOException {
        final CSVRecord r = CSVParser.parse("1,2\n", CSVFormat.DEFAULT).iterator().next();
        final Map<String, String> target = new HashMap<>();
        assertSame(target, r.putIn(target));
        assertTrue(target.isEmpty());
        assertTrue(r.toMap().isEmpty());
    }

    @Test
    void testSizeValuesListStreamIterator() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        assertEquals(3, r.size());
        assertEquals(Arrays.asList("1", "2", "3"), r.toList());
        assertEquals(Arrays.asList("1", "2", "3"), r.stream().collect(Collectors.toList()));
        final Iterator<String> it = r.iterator();
        assertEquals("1", it.next());
        assertEquals("2", it.next());
        assertEquals("3", it.next());
        assertFalse(it.hasNext());
        assertEquals("[1, 2, 3]", Arrays.toString(r.values()));
    }

    @Test
    void testRecordNumberAndPositions() throws IOException {
        final CSVParser parser = CSVParser.parse("a,b\nc,d\n", CSVFormat.DEFAULT);
        final List<CSVRecord> records = parser.getRecords();
        assertEquals(1, records.get(0).getRecordNumber());
        assertEquals(2, records.get(1).getRecordNumber());
        assertEquals(0, records.get(0).getCharacterPosition());
        assertEquals(4, records.get(1).getCharacterPosition());
        assertSame(parser, records.get(0).getParser());
    }

    @Test
    void testBytePosition() throws IOException {
        final CSVParser parser = CSVParser.builder().setReader(new java.io.StringReader("é,b\nc\n")).setCharset(StandardCharsets.UTF_8)
                .setTrackBytes(true).setFormat(CSVFormat.DEFAULT).get();
        final List<CSVRecord> records = parser.getRecords();
        assertEquals(0, records.get(0).getBytePosition());
        assertEquals(5, records.get(1).getBytePosition());
        assertEquals(4, records.get(1).getCharacterPosition());
    }

    @Test
    void testComments() throws IOException {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        final List<CSVRecord> records = CSVParser.parse("# first\n# second\na,b\nc\n", format).getRecords();
        assertTrue(records.get(0).hasComment());
        assertEquals("first\nsecond", records.get(0).getComment());
        assertFalse(records.get(1).hasComment());
        assertNull(records.get(1).getComment());
    }

    @Test
    void testToString() throws IOException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        assertEquals("CSVRecord [comment='null', recordNumber=1, values=[1, 2, 3]]", r.toString());
        final CSVFormat format = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        final CSVRecord commented = CSVParser.parse("# hi\nx\n", format).iterator().next();
        assertEquals("CSVRecord [comment='hi', recordNumber=1, values=[x]]", commented.toString());
    }

    @Test
    void testNullValuesAndParserArePermitted() {
        final CSVRecord r = new CSVRecord(null, null, null, 5, 7, 9);
        assertEquals(0, r.size());
        assertEquals(0, r.values().length);
        assertNull(r.getParser());
        assertNull(r.getComment());
        assertFalse(r.hasComment());
        assertEquals(5, r.getRecordNumber());
        assertEquals(7, r.getCharacterPosition());
        assertEquals(9, r.getBytePosition());
        assertTrue(r.isConsistent());
        assertFalse(r.isMapped("x"));
        assertFalse(r.isSet(0));
        assertFalse(r.isSet("x"));
        assertThrows(IllegalStateException.class, () -> r.get("x"));
        assertTrue(r.toList().isEmpty());
    }

    @Test
    void testDirectConstructorKeepsValuesArray() {
        final String[] values = { "x", "y" };
        final CSVRecord r = new CSVRecord(null, values, "c", 1, 0, 0);
        assertSame(values, r.values());
        assertEquals("c", r.getComment());
        assertTrue(r.hasComment());
        assertEquals("y", r.get(1));
    }

    @Test
    void testSerializationDropsParser() throws IOException, ClassNotFoundException {
        final CSVRecord r = record("A,B,C\n1,2,3\n");
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(r);
        }
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            final CSVRecord copy = (CSVRecord) in.readObject();
            assertNull(copy.getParser());
            assertEquals(r.toList(), copy.toList());
            assertEquals(1, copy.getRecordNumber());
        }
    }
}
