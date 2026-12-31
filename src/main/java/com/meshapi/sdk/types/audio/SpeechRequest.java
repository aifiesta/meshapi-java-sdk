package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for {@code POST /v1/audio/speech}.
 *
 * <p>Build instances with {@link #builder()}. Unset fields are omitted from the JSON body.
 *
 * <pre>{@code
 * SpeechRequest req = SpeechRequest.builder()
 *     .model("<model id from GET /v1/models>")
 *     .input("Hello there")
 *     .voice("alloy")
 *     .referenceAudio("https://example.com/voice-sample.wav")
 *     .build();
 * }</pre>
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

    /** Returns a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** Model id to synthesize with. */
    public String getModel() { return model; }

    /** Text to synthesize. */
    public String getInput() { return input; }

    /** Voice name. */
    public String getVoice() { return voice; }

    /** Output audio format. */
    public String getResponseFormat() { return responseFormat; }

    /** Playback speed multiplier. */
    public Double getSpeed() { return speed; }

    /** Reference audio (URL or data URI) sent as {@code reference_audio}. */
    public String getReferenceAudio() { return referenceAudio; }

    /** Reference image (URL or data URI) sent as {@code reference_image}. */
    public String getReferenceImage() { return referenceImage; }

    /** Reference video (URL or data URI) sent as {@code reference_video}. */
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

        /** Sets the model id. Required. */
        public Builder model(String model) { this.model = model; return this; }

        /** Sets the text to synthesize. Required. */
        public Builder input(String input) { this.input = input; return this; }

        /** Sets the voice. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Sets the output audio format. */
        public Builder responseFormat(String responseFormat) { this.responseFormat = responseFormat; return this; }

        /** Sets the playback speed multiplier. */
        public Builder speed(Double speed) { this.speed = speed; return this; }

        /** Sets a reference audio clip (URL or data URI) for the model to condition on. */
        public Builder referenceAudio(String referenceAudio) { this.referenceAudio = referenceAudio; return this; }

        /** Sets a reference image (URL or data URI) for the model to condition on. */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /** Sets a reference video (URL or data URI) for the model to condition on. */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /**
         * Builds the request.
         *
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
