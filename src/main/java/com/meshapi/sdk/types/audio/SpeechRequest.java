package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for {@code POST /v1/audio/speech}.
 *
 * <p>Optional reference media ({@code reference_audio}, {@code reference_image},
 * {@code reference_video}) can be attached to guide synthesis on models that support it.
 * Fields left unset are omitted from the request.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class SpeechRequest {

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
    private final String referenceAudio;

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
        this.referenceAudio = b.referenceAudio;
        this.referenceImage = b.referenceImage;
        this.referenceVideo = b.referenceVideo;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    public String getModel() { return model; }

    public String getInput() { return input; }

    public String getVoice() { return voice; }

    public String getResponseFormat() { return responseFormat; }

    public Double getSpeed() { return speed; }

    /** @return reference audio sent with the request, or {@code null}. */
    public String getReferenceAudio() { return referenceAudio; }

    /** @return reference image sent with the request, or {@code null}. */
    public String getReferenceImage() { return referenceImage; }

    /** @return reference video sent with the request, or {@code null}. */
    public String getReferenceVideo() { return referenceVideo; }

    /** Builder for {@link SpeechRequest}. */
    public static final class Builder {
        private String model;
        private String input;
        private String voice;
        private String responseFormat;
        private Double speed;
        private String referenceAudio;
        private String referenceImage;
        private String referenceVideo;

        private Builder() {}

        /** Model id to synthesize with. Required. */
        public Builder model(String model) { this.model = model; return this; }

        /** Text to synthesize. Required. */
        public Builder input(String input) { this.input = input; return this; }

        /** Voice to use. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Audio output format. */
        public Builder responseFormat(String responseFormat) { this.responseFormat = responseFormat; return this; }

        /** Playback speed multiplier. */
        public Builder speed(Double speed) { this.speed = speed; return this; }

        /**
         * Reference audio (for example a URL or data URI) that guides synthesis.
         * Sent as {@code reference_audio}.
         */
        public Builder referenceAudio(String referenceAudio) { this.referenceAudio = referenceAudio; return this; }

        /**
         * Reference image (for example a URL or data URI) that guides synthesis.
         * Sent as {@code reference_image}.
         */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /**
         * Reference video (for example a URL or data URI) that guides synthesis.
         * Sent as {@code reference_video}.
         */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /**
         * @return the built request
         * @throws IllegalStateException if {@code model} or {@code input} is missing
         */
        public SpeechRequest build() {
            if (model == null || model.isEmpty()) {
                throw new IllegalStateException("model is required");
            }
            if (input == null) {
                throw new IllegalStateException("input is required");
            }
            return new SpeechRequest(this);
        }
    }
}
