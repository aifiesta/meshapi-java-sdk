package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class SpeechRequestTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serializesReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder()
                .model("openai/gpt-4o-mini")
                .input("Hello")
                .referenceAudio("https://example.com/voice.wav")
                .referenceImage("https://example.com/face.png")
                .referenceVideo("https://example.com/clip.mp4")
                .build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));

        assertEquals("https://example.com/voice.wav", json.get("reference_audio").asText());
        assertEquals("https://example.com/face.png", json.get("reference_image").asText());
        assertEquals("https://example.com/clip.mp4", json.get("reference_video").asText());
    }

    @Test
    void omitsUnsetReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder()
                .model("openai/gpt-4o-mini")
                .input("Hello")
                .build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));

        assertFalse(json.has("reference_audio"));
        assertFalse(json.has("reference_image"));
        assertFalse(json.has("reference_video"));
    }
}
