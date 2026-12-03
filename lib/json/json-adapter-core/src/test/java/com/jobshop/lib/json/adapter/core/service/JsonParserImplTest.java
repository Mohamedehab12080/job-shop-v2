package com.jobshop.lib.json.adapter.core.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** The values match what the json-simple based implementation returned. */
class JsonParserImplTest {

    private static final String JSON = """
            {"name": "Panadol", "count": 3, "price": 12.5, "active": true, "none": null,
             "store": {"id": 7, "zone": {"title": "A1"}}, "tags": ["x", "y"]}
            """;

    private final JsonParserImpl parser = new JsonParserImpl();

    @Test
    void stringValue() throws Exception {
        assertEquals("Panadol", parser.getValueByJsonPath(JSON, "name"));
    }

    @Test
    void integerIsLong() throws Exception {
        assertEquals(3L, parser.getValueByJsonPath(JSON, "count"));
    }

    @Test
    void decimalIsDouble() throws Exception {
        assertEquals(12.5d, parser.getValueByJsonPath(JSON, "price"));
    }

    @Test
    void booleanValue() throws Exception {
        assertEquals(Boolean.TRUE, parser.getValueByJsonPath(JSON, "active"));
    }

    @Test
    void nestedPath() throws Exception {
        assertEquals(7L, parser.getValueByJsonPath(JSON, "store.id"));
        assertEquals("A1", parser.getValueByJsonPath(JSON, "store.zone.title"));
    }

    @Test
    void objectAndArrayPrintAsCompactJson() throws Exception {
        assertEquals("{\"title\":\"A1\"}", String.valueOf(parser.getValueByJsonPath(JSON, "store.zone")));
        assertEquals("[\"x\",\"y\"]", String.valueOf(parser.getValueByJsonPath(JSON, "tags")));
    }

    @Test
    void missingOrNullPathIsNull() throws Exception {
        assertNull(parser.getValueByJsonPath(JSON, "unknown"));
        assertNull(parser.getValueByJsonPath(JSON, "none"));
        assertNull(parser.getValueByJsonPath(JSON, "name.inner"));
        assertNull(parser.getValueByJsonPath(JSON, "store.unknown.id"));
    }
}
