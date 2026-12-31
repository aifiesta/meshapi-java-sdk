package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for speech synthesis (text to speech).
 *
 * <p>Build with {@link #builder()}. Fields left unset are omitted from the JSON body.
 *
 * <p>The optional {@code reference_audio}, {@code reference_image} and {@code reference_video}
 * fields pass reference media to models that accept it.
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
    public String getModel() { return model; }

    /** @return the text to speak. */
    public String getInput() { return input; }

    /** @return the voice name, or {@code null}. */
    public String getVoice() { return voice; }

    /** @return the reference audio (URL or data URI), or {@code null}. */
    public String getReferenceAudio() { return referenceAudio; }

    /** @return the reference image (URL or data URI), or {@code null}. */
    public String getReferenceImage() { return referenceImage; }

    /** @return the reference video (URL or data URI), or {@code null}. */
    public String getReferenceVideo() { return referenceVideo; }

    /** Builder for {@link SpeechRequest}. */
    public static final class Builder {
        private String model;
        private String input;
        private String voice;
        private String referenceAudio;
        private String referenceImage;
        private String referenceVideo;

        private Builder() {}

        /** Sets the model id. */
        public Builder model(String model) { this.model = model; return this; }

        /** Sets the text to speak. */
        public Builder input(String input) { this.input = input; return this; }

        /** Sets the voice name. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Sets reference audio, sent as {@code reference_audio}. */
        public Builder referenceAudio(String referenceAudio) { this.referenceAudio = referenceAudio; return this; }

        /** Sets a reference image, sent as {@code reference_image}. */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /** Sets a reference video, sent as {@code reference_video}. */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /** @return the built request. */
        public SpeechRequest build() {
            return new SpeechRequest(this);
        }
    }
}
