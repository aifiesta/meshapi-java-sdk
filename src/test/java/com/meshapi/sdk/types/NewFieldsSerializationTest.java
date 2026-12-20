package com.meshapi.sdk.types;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.meshapi.sdk.types.audio.SpeechRequest;
import com.meshapi.sdk.types.connections.ConnectionCreated;
import com.meshapi.sdk.types.connections.ConnectionOut;
import com.meshapi.sdk.types.keys.KeyIntrospection;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

class NewFieldsSerializationTest {

    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);

    @Test
    void speechRequestSerializesReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder()
                .model("openai/gpt-4o-mini-tts")
                .input("Hello")
                .referenceAudio("https://example.com/a.wav")
                .referenceImage("https://example.com/i.png")
                .referenceVideo("https://example.com/v.mp4")
                .build();
        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));
        assertEquals("https://example.com/a.wav", json.get("reference_audio").asText());
        assertEquals("https://example.com/i.png", json.get("reference_image").asText());
        assertEquals("https://example.com/v.mp4", json.get("reference_video").asText());
    }

    @Test
    void speechRequestOmitsUnsetReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder().input("Hello").build();
        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));
        assertFalse(json.has("reference_audio"));
        assertFalse(json.has("reference_image"));
        assertFalse(json.has("reference_video"));
    }

    @Test
    void connectionCreatedReadsNameAndLabel() throws Exception {
        ConnectionCreated c = mapper.readValue(
                "{\"id\":\"c1\",\"name\":\"github\",\"label\":\"Work GitHub\",\"extra\":1}",
                ConnectionCreated.class);
        assertEquals("github", c.name);
        assertEquals("Work GitHub", c.label);
    }

    @Test
    void connectionOutReadsNameAndLabel() throws Exception {
        ConnectionOut c = mapper.readValue(
                "{\"id\":\"c1\",\"name\":\"github\",\"label\":null}", ConnectionOut.class);
        assertEquals("github", c.name);
        assertNull(c.label);
    }

    @Test
    void keyIntrospectionReadsExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue(
                "{\"id\":\"k1\",\"expires_at\":\"2027-01-01T00:00:00Z\"}", KeyIntrospection.class);
        assertEquals(OffsetDateTime.parse("2027-01-01T00:00:00Z"), k.expiresAt);
    }

    @Test
    void keyIntrospectionAllowsNullExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue(
                "{\"id\":\"k1\",\"expires_at\":null}", KeyIntrospection.class);
        assertNull(k.expiresAt);
    }
}
