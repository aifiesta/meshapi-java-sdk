package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for {@code POST /v1/audio/speech}.
 *
 * <p>Build instances with {@link #builder()}. Fields left unset are omitted from the JSON body.
 *
 * <p>{@code referenceAudio}, {@code referenceImage} and {@code referenceVideo} let you pass
 * reference media to models that support it. Each value is a URL or a base64 data URI.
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

    public String getModel() { return model; }

    public String getInput() { return input; }

    public String getVoice() { return voice; }

    public String getResponseFormat() { return responseFormat; }

    public Double getSpeed() { return speed; }

    /** Reference audio (URL or base64 data URI), or {@code null} if unset. */
    public String getReferenceAudio() { return referenceAudio; }

    /** Reference image (URL or base64 data URI), or {@code null} if unset. */
    public String getReferenceImage() { return referenceImage; }

    /** Reference video (URL or base64 data URI), or {@code null} if unset. */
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

        /** Model id. Use an id returned by {@code GET /v1/models}. */
        public Builder model(String model) { this.model = model; return this; }

        /** Text to synthesize. */
        public Builder input(String input) { this.input = input; return this; }

        /** Voice name. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Output audio format, for example {@code mp3}. */
        public Builder responseFormat(String responseFormat) { this.responseFormat = responseFormat; return this; }

        /** Playback speed multiplier. */
        public Builder speed(Double speed) { this.speed = speed; return this; }

        /** Sets {@code reference_audio}: a URL or base64 data URI. */
        public Builder referenceAudio(String referenceAudio) { this.referenceAudio = referenceAudio; return this; }

        /** Sets {@code reference_image}: a URL or base64 data URI. */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /** Sets {@code reference_video}: a URL or base64 data URI. */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /** Builds the request. */
        public SpeechRequest build() {
            return new SpeechRequest(this);
        }
    }
}
