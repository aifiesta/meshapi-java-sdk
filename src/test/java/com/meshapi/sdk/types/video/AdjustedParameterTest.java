package com.meshapi.sdk.types.video;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;

class AdjustedParameterTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesAllFields() throws Exception {
        String json = "{\"name\":\"resolution\",\"requested\":\"360p\",\"served\":\"720p\"}";
        AdjustedParameter p = mapper.readValue(json, AdjustedParameter.class);
        assertEquals("resolution", p.name);
        assertEquals("360p", p.requested);
        assertEquals("720p", p.served);
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"name\":\"resolution\",\"extra\":1}";
        AdjustedParameter p = mapper.readValue(json, AdjustedParameter.class);
        assertEquals("resolution", p.name);
        assertNull(p.requested);
        assertNull(p.served);
    }

    @Test
    void deserializesList() throws Exception {
        String json = "[{\"name\":\"resolution\",\"requested\":\"360p\",\"served\":\"720p\"}]";
        List<AdjustedParameter> list = mapper.readValue(json, new TypeReference<List<AdjustedParameter>>() {});
        assertEquals(1, list.size());
        assertEquals("720p", list.get(0).served);
    }

    @Test
    void roundTrips() throws Exception {
        AdjustedParameter p = new AdjustedParameter("resolution", "360p", "720p");
        AdjustedParameter back = mapper.readValue(mapper.writeValueAsString(p), AdjustedParameter.class);
        assertEquals(p.name, back.name);
        assertEquals(p.requested, back.requested);
        assertEquals(p.served, back.served);
    }
}
