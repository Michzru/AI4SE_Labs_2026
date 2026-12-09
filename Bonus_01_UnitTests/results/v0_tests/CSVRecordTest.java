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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

public class CSVRecordTest {

    private enum Header { A, B, C }

    private static CSVRecord headerRecord(final String input) throws IOException {
        final CSVParser p = CSVParser.parse(input, CSVFormat.DEFAULT.builder().setHeader("A", "B", "C").get());
        return p.iterator().next();
    }

    private static CSVRecord plain(final String... values) {
        return new CSVRecord(null, values, null, 1, 0, 0);
    }

    @Test
    public void testGetByIndex() {
        final CSVRecord r = plain("x", "y");
        assertEquals("x", r.get(0));
        assertEquals("y", r.get(1));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> r.get(2));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> r.get(-1));
    }

    @Test
    public void testGetByName() throws IOException {
        final CSVRecord r = headerRecord("1,2,3");
        assertEquals("1", r.get("A"));
        assertEquals("2", r.get("B"));
        assertEquals("3", r.get("C"));
    }

    @Test
    public void testGetByNameNoHeader() {
        final IllegalStateException e = assertThrows(IllegalStateException.class, () -> plain("a").get("A"));
        assertEquals("No header mapping was specified, the record values can't be accessed by name", e.getMessage());
    }

    @Test
    public void testGetByNameUnknown() throws IOException {
        final CSVRecord r = headerRecord("1,2,3");
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> r.get("Z"));
        assertEquals("Mapping for Z not found, expected one of [A, B, C]", e.getMessage());
    }

    @Test
    public void testGetByNameNull() throws IOException {
        final CSVRecord r = headerRecord("1,2,3");
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> r.get((String) null));
        assertEquals("Mapping for null not found, expected one of [A, B, C]", e.getMessage());
    }

    @Test
    public void testGetByNameShortRecord() throws IOException {
        final CSVRecord r = headerRecord("1,2");
        assertEquals("2", r.get("B"));
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> r.get("C"));
        assertEquals("Index for header 'C' is 2 but CSVRecord only has 2 values!", e.getMessage());
    }

    @Test
    public void testGetByEnum() throws IOException {
        final CSVRecord r = headerRecord("1,2,3");
        assertEquals("1", r.get(Header.A));
        assertEquals("3", r.get(Header.C));
    }

    @Test
    public void testGetByEnumNull() throws IOException {
        final CSVRecord r = headerRecord("1,2,3");
        assertThrows(IllegalArgumentException.class, () -> r.get((Enum<?>) null));
    }

    @Test
    public void testNullValuesBecomesEmpty() {
        final CSVRecord r = new CSVRecord(null, null, null, 5, 6, 7);
        assertEquals(0, r.size());
        assertEquals(0, r.values().length);
        assertEquals(5, r.getRecordNumber());
        assertEquals(6, r.getCharacterPosition());
        assertEquals(7, r.getBytePosition());
    }

    @Test
    public void testComment() {
        final CSVRecord with = new CSVRecord(null, new String[] { "a" }, "hello", 1, 0, 0);
        assertTrue(with.hasComment());
        assertEquals("hello", with.getComment());
        final CSVRecord without = plain("a");
        assertFalse(without.hasComment());
        assertNull(without.getComment());
    }

    @Test
    public void testGetParser() throws IOException {
        assertNull(plain("a").getParser());
        final CSVParser p = CSVParser.parse("a", CSVFormat.DEFAULT);
        assertSame(p, p.iterator().next().getParser());
    }

    @Test
    public void testIsConsistent() throws IOException {
        assertTrue(plain("a", "b").isConsistent());
        assertTrue(headerRecord("1,2,3").isConsistent());
        assertFalse(headerRecord("1,2").isConsistent());
        assertFalse(headerRecord("1,2,3,4").isConsistent());
    }

    @Test
    public void testIsMapped() throws IOException {
        final CSVRecord r = headerRecord("1,2,3");
        assertTrue(r.isMapped("A"));
        assertFalse(r.isMapped("Z"));
        assertFalse(r.isMapped(null));
        assertFalse(plain("a").isMapped("A"));
    }

    @Test
    public void testIsSetIndex() {
        final CSVRecord r = plain("a", "b");
        assertFalse(r.isSet(-1));
        assertTrue(r.isSet(0));
        assertTrue(r.isSet(1));
        assertFalse(r.isSet(2));
    }

    @Test
    public void testIsSetName() throws IOException {
        final CSVRecord r = headerRecord("1,2");
        assertTrue(r.isSet("A"));
        assertTrue(r.isSet("B"));
        assertFalse(r.isSet("C"));
        assertFalse(r.isSet("Z"));
        assertFalse(plain("a").isSet("A"));
    }

    @Test
    public void testIterator() {
        final CSVRecord r = plain("a", "b", "c");
        final Iterator<String> it = r.iterator();
        assertTrue(it.hasNext());
        assertEquals("a", it.next());
        assertEquals("b", it.next());
        assertEquals("c", it.next());
        assertFalse(it.hasNext());
    }

    @Test
    public void testToListStreamValuesSize() {
        final CSVRecord r = plain("a", "b");
        assertEquals(Arrays.asList("a", "b"), r.toList());
        assertEquals(Arrays.asList("a", "b"), r.stream().collect(Collectors.toList()));
        assertArrayEquals(new String[] { "a", "b" }, r.values());
        assertEquals(2, r.size());
    }

    @Test
    public void testToMap() throws IOException {
        final Map<String, String> m = headerRecord("1,2,3").toMap();
        final Map<String, String> expected = new LinkedHashMap<>();
        expected.put("A", "1");
        expected.put("B", "2");
        expected.put("C", "3");
        assertEquals(expected, m);
        assertEquals(Arrays.asList("A", "B", "C"), Arrays.asList(m.keySet().toArray()));
    }

    @Test
    public void testToMapShortRecordOmitsMissing() throws IOException {
        final Map<String, String> m = headerRecord("1").toMap();
        assertEquals(1, m.size());
        assertEquals("1", m.get("A"));
    }

    @Test
    public void testToMapNoHeader() {
        assertTrue(plain("a").toMap().isEmpty());
    }

    @Test
    public void testPutIn() throws IOException {
        final Map<String, String> target = new HashMap<>();
        target.put("pre", "x");
        final Map<String, String> res = headerRecord("1,2,3").putIn(target);
        assertSame(target, res);
        assertEquals(4, res.size());
        assertEquals("x", res.get("pre"));
        assertEquals("2", res.get("B"));
    }

    @Test
    public void testPutInNoHeaderReturnsSameMap() {
        final Map<String, String> target = new TreeMap<>();
        assertSame(target, plain("a").putIn(target));
        assertTrue(target.isEmpty());
    }

    @Test
    public void testToString() {
        final CSVRecord r = new CSVRecord(null, new String[] { "a", "b" }, "cmt", 3, 0, 0);
        assertEquals("CSVRecord [comment='cmt', recordNumber=3, values=[a, b]]", r.toString());
        assertEquals("CSVRecord [comment='null', recordNumber=1, values=[x]]", plain("x").toString());
    }

    @Test
    public void testSerialization() throws Exception {
        final CSVRecord r = new CSVRecord(null, new String[] { "a", "b" }, "cmt", 3, 4, 5);
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(r);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bos.toByteArray()))) {
            final CSVRecord copy = (CSVRecord) ois.readObject();
            assertNotNull(copy);
            assertEquals(r.toString(), copy.toString());
            assertEquals(4, copy.getCharacterPosition());
            assertEquals(5, copy.getBytePosition());
            assertNull(copy.getParser());
        }
    }

    @Test
    public void testFromParserPositionsAndNumbers() throws IOException {
        final List<CSVRecord> recs = CSVParser.parse("a,b\nc,d\n", CSVFormat.DEFAULT).getRecords();
        assertEquals(2, recs.size());
        assertEquals(1, recs.get(0).getRecordNumber());
        assertEquals(2, recs.get(1).getRecordNumber());
        assertEquals(0, recs.get(0).getCharacterPosition());
        assertEquals(4, recs.get(1).getCharacterPosition());
    }
}
