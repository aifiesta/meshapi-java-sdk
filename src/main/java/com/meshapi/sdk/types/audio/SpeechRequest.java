package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for text-to-speech.
 *
 * <p>Build instances with {@link #builder()}. Fields left unset are omitted from the JSON body.</p>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SpeechRequest {

    @JsonProperty("reference_audio")
    private final String referenceAudio;

    @JsonProperty("reference_image")
    private final String referenceImage;

    @JsonProperty("reference_video")
    private final String referenceVideo;

    private SpeechRequest(Builder b) {
        this.referenceAudio = b.referenceAudio;
        this.referenceImage = b.referenceImage;
        this.referenceVideo = b.referenceVideo;
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the reference audio, or {@code null} */
    public String getReferenceAudio() {
        return referenceAudio;
    }

    /** @return the reference image, or {@code null} */
    public String getReferenceImage() {
        return referenceImage;
    }

    /** @return the reference video, or {@code null} */
    public String getReferenceVideo() {
        return referenceVideo;
    }

    /** Builder for {@link SpeechRequest}. */
    public static final class Builder {
        private String referenceAudio;
        private String referenceImage;
        private String referenceVideo;

        private Builder() {
        }

        /**
         * Sets a reference audio input for the speech request.
         *
         * @param referenceAudio reference audio value
         * @return this builder
         */
        public Builder referenceAudio(String referenceAudio) {
            this.referenceAudio = referenceAudio;
            return this;
        }

        /**
         * Sets a reference image input for the speech request.
         *
         * @param referenceImage reference image value
         * @return this builder
         */
        public Builder referenceImage(String referenceImage) {
            this.referenceImage = referenceImage;
            return this;
        }

        /**
         * Sets a reference video input for the speech request.
         *
         * @param referenceVideo reference video value
         * @return this builder
         */
        public Builder referenceVideo(String referenceVideo) {
            this.referenceVideo = referenceVideo;
            return this;
        }

        /** @return the built request */
        public SpeechRequest build() {
            return new SpeechRequest(this);
        }
    }
}
