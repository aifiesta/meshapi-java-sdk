package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpeechRequestTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serialisesReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder()
                .model("test/model")
                .input("hi")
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
    void omitsUnsetReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder().model("test/model").input("hi").build();
        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));
        assertFalse(json.has("reference_audio"));
        assertFalse(json.has("reference_image"));
        assertFalse(json.has("reference_video"));
        assertFalse(json.has("voice"));
    }

    @Test
    void requiresModelAndInput() {
        assertThrows(IllegalStateException.class, () -> SpeechRequest.builder().input("hi").build());
        assertThrows(IllegalStateException.class, () -> SpeechRequest.builder().model("test/model").build());
    }
}
