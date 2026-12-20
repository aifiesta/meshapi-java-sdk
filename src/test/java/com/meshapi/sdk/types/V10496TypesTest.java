package com.meshapi.sdk.types;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.audio.SpeechRequest;
import com.meshapi.sdk.types.connectors.ConnectionCreated;
import com.meshapi.sdk.types.connectors.ConnectionOut;
import com.meshapi.sdk.types.keys.KeyIntrospection;
import org.junit.jupiter.api.Test;

class V10496TypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void connectionCreatedReadsNameAndLabel() throws Exception {
        ConnectionCreated c = mapper.readValue(
                "{\"name\":\"support\",\"label\":\"gmail-support\",\"extra\":1}",
                ConnectionCreated.class);
        assertEquals("support", c.name);
        assertEquals("gmail-support", c.label);
    }

    @Test
    void connectionOutToleratesMissingFields() throws Exception {
        ConnectionOut c = mapper.readValue("{}", ConnectionOut.class);
        assertNull(c.name);
        assertNull(c.label);
    }

    @Test
    void connectionOutReadsNameAndLabel() throws Exception {
        ConnectionOut c = mapper.readValue(
                "{\"name\":\"support\",\"label\":\"gmail-support\"}", ConnectionOut.class);
        assertEquals("support", c.name);
        assertEquals("gmail-support", c.label);
    }

    @Test
    void keyIntrospectionReadsExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue(
                "{\"expires_at\":\"2030-01-01T00:00:00Z\"}", KeyIntrospection.class);
        assertEquals("2030-01-01T00:00:00Z", k.expiresAt);
    }

    @Test
    void keyIntrospectionNullExpiryMeansNever() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"expires_at\":null}", KeyIntrospection.class);
        assertNull(k.expiresAt);
    }

    @Test
    void speechRequestWritesReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder()
                .referenceAudio("https://example.com/a.wav")
                .referenceImage("https://example.com/i.png")
                .referenceVideo("https://example.com/v.mp4")
                .build();
        String json = mapper.writeValueAsString(req);
        assertTrue(json.contains("\"reference_audio\":\"https://example.com/a.wav\""));
        assertTrue(json.contains("\"reference_image\":\"https://example.com/i.png\""));
        assertTrue(json.contains("\"reference_video\":\"https://example.com/v.mp4\""));
    }

    @Test
    void speechRequestOmitsUnsetReferenceFields() throws Exception {
        String json = mapper.writeValueAsString(SpeechRequest.builder().build());
        assertFalse(json.contains("reference_audio"));
        assertFalse(json.contains("reference_image"));
        assertFalse(json.contains("reference_video"));
    }
}
