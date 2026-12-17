package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Request body for {@code POST /v1/audio/speech}.
 *
 * <p>Build instances with {@link #builder()}:
 *
 * <pre>{@code
 * SpeechRequest req = SpeechRequest.builder()
 *     .model("<model id from GET /v1/models>")
 *     .input("Hello there")
 *     .referenceAudio(List.of("https://example.com/voice.wav"))
 *     .build();
 * }</pre>
 *
 * <p>The optional {@code reference_audio}, {@code reference_image} and
 * {@code reference_video} fields guide generation on models that support them.
 * Providers that do not accept them drop them and list them in the
 * {@code X-Mesh-Dropped-Parameters} response header. References must be
 * {@code https://} URLs; {@code tos://} and {@code file://} URLs are refused.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class SpeechRequest {

    /** Minimum number of entries allowed in {@code reference_audio}. */
    public static final int MIN_REFERENCE_AUDIO = 1;
    /** Maximum number of entries allowed in {@code reference_audio}. */
    public static final int MAX_REFERENCE_AUDIO = 6;

    @JsonProperty("model")
    private final String model;

    @JsonProperty("input")
    private final String input;

    @JsonProperty("voice")
    private final String voice;

    @JsonProperty("response_format")
    private final String responseFormat;

    @JsonProperty("speed")
    private final Double speed;

    @JsonProperty("reference_audio")
    private final List<String> referenceAudio;

    @JsonProperty("reference_image")
    private final String referenceImage;

    @JsonProperty("reference_video")
    private final String referenceVideo;

    private SpeechRequest(Builder b) {
        this.model = b.model;
        this.input = b.input;
        this.voice = b.voice;
        this.responseFormat = b.responseFormat;
        this.speed = b.speed;
        this.referenceAudio = b.referenceAudio == null
                ? null
                : Collections.unmodifiableList(new ArrayList<>(b.referenceAudio));
        this.referenceImage = b.referenceImage;
        this.referenceVideo = b.referenceVideo;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the model id. */
    public String getModel() { return model; }

    /** @return the text to synthesize. */
    public String getInput() { return input; }

    /** @return the voice, or {@code null}. */
    public String getVoice() { return voice; }

    /** @return the audio output format, or {@code null}. */
    public String getResponseFormat() { return responseFormat; }

    /** @return the playback speed, or {@code null}. */
    public Double getSpeed() { return speed; }

    /** @return reference audio URLs (1 to 6 entries), or {@code null}. */
    public List<String> getReferenceAudio() { return referenceAudio; }

    /** @return the reference image URL, or {@code null}. */
    public String getReferenceImage() { return referenceImage; }

    /** @return the reference video URL, or {@code null}. */
    public String getReferenceVideo() { return referenceVideo; }

    /** Builder for {@link SpeechRequest}. */
    public static final class Builder {
        private String model;
        private String input;
        private String voice;
        private String responseFormat;
        private Double speed;
        private List<String> referenceAudio;
        private String referenceImage;
        private String referenceVideo;

        private Builder() {}

        /** Sets the model id (required). Use an id returned by {@code GET /v1/models}. */
        public Builder model(String model) { this.model = model; return this; }

        /** Sets the text to synthesize (required). */
        public Builder input(String input) { this.input = input; return this; }

        /** Sets the voice. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Sets the audio output format. */
        public Builder responseFormat(String responseFormat) { this.responseFormat = responseFormat; return this; }

        /** Sets the playback speed. */
        public Builder speed(Double speed) { this.speed = speed; return this; }

        /**
         * Sets reference audio URLs that guide the generated speech.
         *
         * @param referenceAudio 1 to 6 audio URLs
         */
        public Builder referenceAudio(List<String> referenceAudio) { this.referenceAudio = referenceAudio; return this; }

        /** Sets a reference image URL that guides the generated audio. */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /** Sets a reference video URL that guides the generated audio. */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /**
         * Builds the request.
         *
         * @throws NullPointerException if {@code model} or {@code input} is missing
         * @throws IllegalArgumentException if {@code referenceAudio} has fewer than 1 or more than 6 entries
         */
        public SpeechRequest build() {
            Objects.requireNonNull(model, "model is required");
            Objects.requireNonNull(input, "input is required");
            if (referenceAudio != null
                    && (referenceAudio.size() < MIN_REFERENCE_AUDIO
                        || referenceAudio.size() > MAX_REFERENCE_AUDIO)) {
                throw new IllegalArgumentException(
                        "referenceAudio must have between " + MIN_REFERENCE_AUDIO
                                + " and " + MAX_REFERENCE_AUDIO + " entries");
            }
            return new SpeechRequest(this);
        }
    }
}
