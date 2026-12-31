package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for {@code POST /v1/audio/speech}.
 *
 * <p>Build instances with {@link #builder()}. Null fields are left out of the JSON body.
 *
 * <pre>{@code
 * SpeechRequest req = SpeechRequest.builder()
 *     .model("provider/tts-model")
 *     .input("Hello there")
 *     .referenceAudio("https://example.com/voice.wav")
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
        this.referenceAudio = b.referenceAudio;
        this.referenceImage = b.referenceImage;
        this.referenceVideo = b.referenceVideo;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the model id. */
    public String getModel() {
        return model;
    }

    /** @return the text to synthesise. */
    public String getInput() {
        return input;
    }

    /** @return the voice name, or {@code null}. */
    public String getVoice() {
        return voice;
    }

    /** @return the reference audio sent as {@code reference_audio}, or {@code null}. */
    public String getReferenceAudio() {
        return referenceAudio;
    }

    /** @return the reference image sent as {@code reference_image}, or {@code null}. */
    public String getReferenceImage() {
        return referenceImage;
    }

    /** @return the reference video sent as {@code reference_video}, or {@code null}. */
    public String getReferenceVideo() {
        return referenceVideo;
    }

    /** Builder for {@link SpeechRequest}. */
    public static final class Builder {
        private String model;
        private String input;
        private String voice;
        private String referenceAudio;
        private String referenceImage;
        private String referenceVideo;

        private Builder() {
        }

        /** Sets the model id. */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /** Sets the text to synthesise. */
        public Builder input(String input) {
            this.input = input;
            return this;
        }

        /** Sets the voice name. */
        public Builder voice(String voice) {
            this.voice = voice;
            return this;
        }

        /** Sets {@code reference_audio}, a reference audio input for the speech request. */
        public Builder referenceAudio(String referenceAudio) {
            this.referenceAudio = referenceAudio;
            return this;
        }

        /** Sets {@code reference_image}, a reference image input for the speech request. */
        public Builder referenceImage(String referenceImage) {
            this.referenceImage = referenceImage;
            return this;
        }

        /** Sets {@code reference_video}, a reference video input for the speech request. */
        public Builder referenceVideo(String referenceVideo) {
            this.referenceVideo = referenceVideo;
            return this;
        }

        /** @return the built request. */
        public SpeechRequest build() {
            return new SpeechRequest(this);
        }
    }
}
