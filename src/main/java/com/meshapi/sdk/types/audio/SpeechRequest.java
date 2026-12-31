package com.meshapi.sdk.types.audio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Request body for {@code POST /v1/audio/speech}.
 *
 * <p>Build instances with {@link #builder()}. Fields left unset are omitted from the JSON body.
 *
 * <p>The optional reference fields ({@code reference_audio}, {@code reference_image},
 * {@code reference_video}) guide generation on models that accept them. Providers that do not
 * accept a reference drop it and report it in the {@code X-Mesh-Dropped-Parameters} response header.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class SpeechRequest {

    /** Maximum number of entries accepted in {@code reference_audio}. */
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

    /** @return reference audio clips (1 to 6 entries), or {@code null} when unset. */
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

        /** Sets the model id. Use an id returned by {@code GET /v1/models}. */
        public Builder model(String model) { this.model = model; return this; }

        /** Sets the text to synthesize. */
        public Builder input(String input) { this.input = input; return this; }

        /** Sets the voice. */
        public Builder voice(String voice) { this.voice = voice; return this; }

        /** Sets the output audio format. */
        public Builder responseFormat(String responseFormat) { this.responseFormat = responseFormat; return this; }

        /** Sets the playback speed. */
        public Builder speed(Double speed) { this.speed = speed; return this; }

        /**
         * Sets reference audio clips (URLs or data URIs), 1 to 6 entries.
         *
         * @throws IllegalArgumentException if the list is empty or has more than 6 entries
         */
        public Builder referenceAudio(List<String> referenceAudio) {
            if (referenceAudio != null
                    && (referenceAudio.isEmpty() || referenceAudio.size() > MAX_REFERENCE_AUDIO)) {
                throw new IllegalArgumentException(
                        "referenceAudio must contain between 1 and " + MAX_REFERENCE_AUDIO + " entries");
            }
            this.referenceAudio = referenceAudio == null ? null : new ArrayList<>(referenceAudio);
            return this;
        }

        /**
         * Appends one reference audio clip.
         *
         * @throws IllegalArgumentException if more than 6 clips would be set
         */
        public Builder addReferenceAudio(String clip) {
            if (this.referenceAudio == null) {
                this.referenceAudio = new ArrayList<>();
            }
            if (this.referenceAudio.size() >= MAX_REFERENCE_AUDIO) {
                throw new IllegalArgumentException(
                        "referenceAudio accepts at most " + MAX_REFERENCE_AUDIO + " entries");
            }
            this.referenceAudio.add(clip);
            return this;
        }

        /** Sets a reference image (URL or data URI). */
        public Builder referenceImage(String referenceImage) { this.referenceImage = referenceImage; return this; }

        /** Sets a reference video (URL or data URI). */
        public Builder referenceVideo(String referenceVideo) { this.referenceVideo = referenceVideo; return this; }

        /** @return the built request. */
        public SpeechRequest build() {
            return new SpeechRequest(this);
        }
    }
}
