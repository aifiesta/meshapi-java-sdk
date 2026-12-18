package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class SpeechRequestTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void omitsReferenceFieldsWhenUnset() throws Exception {
        SpeechRequest req = SpeechRequest.builder().model("test-model").input("hello").build();
        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));
        assertFalse(json.has("reference_audio"));
        assertFalse(json.has("reference_image"));
        assertFalse(json.has("reference_video"));
        assertEquals("hello", json.get("input").asText());
    }

    @Test
    void serialisesReferenceFields() throws Exception {
        SpeechRequest req = SpeechRequest.builder()
                .model("test-model")
                .input("hello")
                .addReferenceAudio("https://example.com/a.wav")
                .addReferenceAudio("https://example.com/b.wav")
                .referenceImage("https://example.com/i.png")
                .referenceVideo("https://example.com/v.mp4")
                .build();
        JsonNode json = mapper.readTree(mapper.writeValueAsString(req));
        assertEquals(2, json.get("reference_audio").size());
        assertEquals("https://example.com/a.wav", json.get("reference_audio").get(0).asText());
        assertEquals("https://example.com/i.png", json.get("reference_image").asText());
        assertEquals("https://example.com/v.mp4", json.get("reference_video").asText());
    }

    @Test
    void rejectsEmptyReferenceAudio() {
        assertThrows(IllegalArgumentException.class, () -> SpeechRequest.builder()
                .model("test-model").input("hello")
                .referenceAudio(Collections.emptyList())
                .build());
    }

    @Test
    void rejectsMoreThanSixReferenceAudio() {
        assertThrows(IllegalArgumentException.class, () -> SpeechRequest.builder()
                .model("test-model").input("hello")
                .referenceAudio(Arrays.asList("a", "b", "c", "d", "e", "f", "g"))
                .build());
    }

    @Test
    void acceptsSixReferenceAudio() {
        SpeechRequest req = SpeechRequest.builder()
                .model("test-model").input("hello")
                .referenceAudio(Arrays.asList("a", "b", "c", "d", "e", "f"))
                .build();
        assertEquals(6, req.getReferenceAudio().size());
    }
}
