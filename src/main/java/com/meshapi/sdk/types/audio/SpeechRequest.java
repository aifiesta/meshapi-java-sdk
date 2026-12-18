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
 * <p>Build instances with {@link #builder()}. Optional fields left unset are
 * omitted from the JSON body.
 *
 * <p>The reference fields ({@code reference_audio}, {@code reference_image},
 * {@code reference_video}) guide generation on providers that support them.
 * Providers that do not support them drop them and report the dropped names in
 * the {@code X-Mesh-Dropped-Parameters} response header. References must be
 * {@code http(s)} URLs or {@code data:} URIs; {@code tos://} and
 * {@code file://} references are refused by the API.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class SpeechRequest {

    /** Minimum number of entries in {@code reference_audio}. */
    public static final int MIN_REFERENCE_AUDIO = 1;
    /** Maximum number of entries in {@code reference_audio}. */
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

    public String getModel() { return model; }

    public String getInput() { return input; }

    public String getVoice() { return voice; }

    public String getResponseFormat() { return responseFormat; }

    public Double getSpeed() { return speed; }

    /** @return the audio references (1 to 6 entries), or {@code null} if unset. */
    public List<String> getReferenceAudio() { return referenceAudio; }

    /** @return the image reference, or {@code null} if unset. */
    public String getReferenceImage() { return referenceImage; }

    /** @return the video reference, or {@code null} if unset. */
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

        private Builder() {
        }

        /** Sets the model id. Required. */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /** Sets the text to synthesise. Required. */
        public Builder input(String input) {
            this.input = input;
            return this;
        }

        /** Sets the voice. */
        public Builder voice(String voice) {
            this.voice = voice;
            return this;
        }

        /** Sets the output audio format. */
        public Builder responseFormat(String responseFormat) {
            this.responseFormat = responseFormat;
            return this;
        }

        /** Sets the playback speed. */
        public Builder speed(Double speed) {
            this.speed = speed;
            return this;
        }

        /**
         * Sets the audio references, replacing any previously added.
         *
         * @param referenceAudio 1 to 6 URLs or data URIs, or {@code null} to unset
         */
        public Builder referenceAudio(List<String> referenceAudio) {
            this.referenceAudio = referenceAudio == null ? null : new ArrayList<>(referenceAudio);
            return this;
        }

        /**
         * Appends one audio reference.
         *
         * @param url a URL or data URI
         */
        public Builder addReferenceAudio(String url) {
            Objects.requireNonNull(url, "url");
            if (this.referenceAudio == null) {
                this.referenceAudio = new ArrayList<>();
            }
            this.referenceAudio.add(url);
            return this;
        }

        /**
         * Sets the image reference.
         *
         * @param referenceImage a URL or data URI, or {@code null} to unset
         */
        public Builder referenceImage(String referenceImage) {
            this.referenceImage = referenceImage;
            return this;
        }

        /**
         * Sets the video reference.
         *
         * @param referenceVideo a URL or data URI, or {@code null} to unset
         */
        public Builder referenceVideo(String referenceVideo) {
            this.referenceVideo = referenceVideo;
            return this;
        }

        /**
         * Builds the request.
         *
         * @throws IllegalArgumentException if {@code reference_audio} is set with
         *         fewer than 1 or more than 6 entries
         */
        public SpeechRequest build() {
            if (referenceAudio != null
                    && (referenceAudio.size() < MIN_REFERENCE_AUDIO
                        || referenceAudio.size() > MAX_REFERENCE_AUDIO)) {
                throw new IllegalArgumentException(
                        "reference_audio must have between 1 and 6 entries, got " + referenceAudio.size());
            }
            return new SpeechRequest(this);
        }
    }
}
