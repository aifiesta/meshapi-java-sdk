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
 *     .model("provider/model")
 *     .input("Hello there")
 *     .voice("alloy")
 *     .addReferenceAudio("https://example.com/voice-sample.wav")
 *     .build();
 * }</pre>
 *
 * <p>The optional reference fields ({@code reference_audio}, {@code reference_image},
 * {@code reference_video}) guide generation on models that support them. Providers that do
 * not support them drop them and list them in the {@code X-Mesh-Dropped-Parameters}
 * response header. References must be publicly reachable URLs or inline data;
 * {@code tos://} and {@code file://} URLs are refused.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class SpeechRequest {

    /** Minimum number of {@code reference_audio} entries when the field is set. */
    public static final int MIN_REFERENCE_AUDIO = 1;
    /** Maximum number of {@code reference_audio} entries. */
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

    /** @return the text to synthesise. */
    public String getInput() { return input; }

    /** @return the voice, or {@code null}. */
    public String getVoice() { return voice; }

    /** @return the output audio format, or {@code null}. */
    public String getResponseFormat() { return responseFormat; }

    /** @return the playback speed, or {@code null}. */
    public Double getSpeed() { return speed; }

    /** @return the reference audio clips (1 to 6), or {@code null} when unset. */
    public List<String> getReferenceAudio() { return referenceAudio; }

    /** @return the reference image, or {@code null} when unset. */
    public String getReferenceImage() { return referenceImage; }

    /** @return the reference video, or {@code null} when unset. */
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

        /** Sets the model id (required). */
        public Builder model(String model) { this.model = model; return this; }

        /** Sets the text to synthesise (required). */
        public Builder input(String input) { this.input = input; return this; }

        /** Sets the voice. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Sets the output audio format. */
        public Builder responseFormat(String responseFormat) { this.responseFormat = responseFormat; return this; }

        /** Sets the playback speed. */
        public Builder speed(Double speed) { this.speed = speed; return this; }

        /**
         * Replaces the reference audio clips (URLs or inline data). Between 1 and 6 entries.
         * Pass {@code null} to clear.
         */
        public Builder referenceAudio(List<String> referenceAudio) {
            this.referenceAudio = referenceAudio == null ? null : new ArrayList<>(referenceAudio);
            return this;
        }

        /** Appends one reference audio clip (URL or inline data). */
        public Builder addReferenceAudio(String clip) {
            Objects.requireNonNull(clip, "clip");
            if (this.referenceAudio == null) {
                this.referenceAudio = new ArrayList<>();
            }
            this.referenceAudio.add(clip);
            return this;
        }

        /** Sets the reference image (URL or inline data). */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /** Sets the reference video (URL or inline data). */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /**
         * Builds the request.
         *
         * @throws NullPointerException if {@code model} or {@code input} is missing
         * @throws IllegalArgumentException if {@code reference_audio} has fewer than 1 or more than 6 entries
         */
        public SpeechRequest build() {
            Objects.requireNonNull(model, "model");
            Objects.requireNonNull(input, "input");
            if (referenceAudio != null
                && (referenceAudio.size() < MIN_REFERENCE_AUDIO || referenceAudio.size() > MAX_REFERENCE_AUDIO)) {
                throw new IllegalArgumentException(
                    "reference_audio must have between " + MIN_REFERENCE_AUDIO + " and "
                        + MAX_REFERENCE_AUDIO + " entries, got " + referenceAudio.size());
            }
            return new SpeechRequest(this);
        }
    }
}
