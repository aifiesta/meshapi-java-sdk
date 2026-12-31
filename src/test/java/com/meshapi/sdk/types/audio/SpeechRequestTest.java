package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpeechRequestTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serializesReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .referenceAudio(List.of("https://example.com/a.wav", "https://example.com/b.wav"))
                .referenceImage("https://example.com/i.png")
                .referenceVideo("https://example.com/v.mp4")
                .build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));
        assertEquals("test-model", json.get("model").asText());
        assertEquals("Hello", json.get("input").asText());
        assertEquals(2, json.get("reference_audio").size());
        assertEquals("https://example.com/a.wav", json.get("reference_audio").get(0).asText());
        assertEquals("https://example.com/i.png", json.get("reference_image").asText());
        assertEquals("https://example.com/v.mp4", json.get("reference_video").asText());
    }

    @Test
    void omitsUnsetReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder().model("test-model").input("Hello").build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));
        assertFalse(json.has("reference_audio"));
        assertFalse(json.has("reference_image"));
        assertFalse(json.has("reference_video"));
        assertTrue(json.has("model"));
    }

    @Test
    void rejectsEmptyReferenceAudio() {
        SpeechRequest.Builder b = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .referenceAudio(Collections.emptyList());
        assertThrows(IllegalArgumentException.class, b::build);
    }

    @Test
    void rejectsMoreThanSixReferenceAudio() {
        SpeechRequest.Builder b = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .referenceAudio(List.of("https://e.com/1", "https://e.com/2", "https://e.com/3",
                        "https://e.com/4", "https://e.com/5", "https://e.com/6", "https://e.com/7"));
        assertThrows(IllegalArgumentException.class, b::build);
    }

    @Test
    void acceptsSixReferenceAudio() {
        SpeechRequest req = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .referenceAudio(List.of("https://e.com/1", "https://e.com/2", "https://e.com/3",
                        "https://e.com/4", "https://e.com/5", "https://e.com/6"))
                .build();
        assertEquals(6, req.getReferenceAudio().size());
    }
}
