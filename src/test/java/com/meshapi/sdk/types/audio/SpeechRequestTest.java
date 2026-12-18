package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
    }

    @Test
    void rejectsEmptyReferenceAudio() {
        assertThrows(IllegalArgumentException.class,
                () -> SpeechRequest.builder().referenceAudio(Collections.emptyList()));
    }

    @Test
    void rejectsMoreThanSixReferenceAudioClips() {
        assertThrows(IllegalArgumentException.class,
                () -> SpeechRequest.builder().referenceAudio(List.of("1", "2", "3", "4", "5", "6", "7")));
        SpeechRequest.Builder b = SpeechRequest.builder();
        for (int i = 0; i < 6; i++) {
            b.addReferenceAudio("clip" + i);
        }
        assertThrows(IllegalArgumentException.class, () -> b.addReferenceAudio("clip7"));
    }
}
