package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for {@code POST /v1/audio/speech}.
 *
 * <p>Build instances with {@link #builder()}. Fields left unset are omitted from the JSON body.
 *
 * <p>The optional {@code reference_audio}, {@code reference_image} and {@code reference_video}
 * fields pass reference media to models that accept it. Each value is a URL or a data URI.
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

    /** @return the model id. */
    public String getModel() { return model; }

    /** @return the text to synthesise. */
    public String getInput() { return input; }

    /** @return the voice name. */
    public String getVoice() { return voice; }

    /** @return the audio output format. */
    public String getResponseFormat() { return responseFormat; }

    /** @return the playback speed. */
    public Double getSpeed() { return speed; }

    /** @return reference audio as a URL or data URI, or {@code null}. */
    public String getReferenceAudio() { return referenceAudio; }

    /** @return reference image as a URL or data URI, or {@code null}. */
    public String getReferenceImage() { return referenceImage; }

    /** @return reference video as a URL or data URI, or {@code null}. */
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

        /** Sets the model id. Use an id returned by {@code GET /v1/models}. */
        public Builder model(String model) { this.model = model; return this; }

        /** Sets the text to synthesise. */
        public Builder input(String input) { this.input = input; return this; }

        /** Sets the voice name. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Sets the audio output format. */
        public Builder responseFormat(String responseFormat) { this.responseFormat = responseFormat; return this; }

        /** Sets the playback speed. */
        public Builder speed(Double speed) { this.speed = speed; return this; }

        /** Sets reference audio, as a URL or data URI. */
        public Builder referenceAudio(String referenceAudio) { this.referenceAudio = referenceAudio; return this; }

        /** Sets a reference image, as a URL or data URI. */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /** Sets a reference video, as a URL or data URI. */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /** @return the built request. */
        public SpeechRequest build() {
            return new SpeechRequest(this);
        }
    }
}
