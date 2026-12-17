package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpeechRequestTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serializesReferenceFields() throws Exception {
        SpeechRequest request = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .addReferenceAudio("https://example.com/a.wav")
                .addReferenceAudio("https://example.com/b.wav")
                .referenceImage("https://example.com/scene.png")
                .referenceVideo("https://example.com/clip.mp4")
                .build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(request));

        assertEquals(2, json.get("reference_audio").size());
        assertEquals("https://example.com/a.wav", json.get("reference_audio").get(0).asText());
        assertEquals("https://example.com/scene.png", json.get("reference_image").asText());
        assertEquals("https://example.com/clip.mp4", json.get("reference_video").asText());
    }

    @Test
    void omitsReferenceFieldsWhenUnset() throws Exception {
        SpeechRequest request = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(request));

        assertFalse(json.has("reference_audio"));
        assertFalse(json.has("reference_image"));
        assertFalse(json.has("reference_video"));
        assertTrue(json.has("model"));
        assertTrue(json.has("input"));
    }

    @Test
    void acceptsSixReferenceAudioClips() {
        SpeechRequest request = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .referenceAudio(Arrays.asList("a", "b", "c", "d", "e", "f"))
                .build();
        assertEquals(6, request.getReferenceAudio().size());
    }

    @Test
    void rejectsMoreThanSixReferenceAudioClips() {
        SpeechRequest.Builder builder = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .referenceAudio(Arrays.asList("a", "b", "c", "d", "e", "f", "g"));
        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void rejectsEmptyReferenceAudioList() {
        SpeechRequest.Builder builder = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .referenceAudio(Collections.emptyList());
        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void referenceAudioIsImmutable() {
        SpeechRequest request = SpeechRequest.builder()
                .model("test-model")
                .input("Hello")
                .addReferenceAudio("a")
                .build();
        assertThrows(UnsupportedOperationException.class, () -> request.getReferenceAudio().add("b"));
    }
}
