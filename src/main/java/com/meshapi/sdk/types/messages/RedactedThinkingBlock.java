package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * A {@code redacted_thinking} content block in an {@code AnthropicMessage}.
 *
 * <p>Send this block back unchanged in the {@code content} array of an assistant
 * message on {@code POST /v1/messages} to keep the model's reasoning between
 * tool-using turns. The {@code data} value is opaque and must not be modified.</p>
 *
 * <pre>{@code
 * RedactedThinkingBlock block = RedactedThinkingBlock.builder()
 *     .data(previousBlock.data)
 *     .build();
 * }</pre>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class RedactedThinkingBlock {

    /** The block type discriminator. */
    public static final String TYPE = "redacted_thinking";

    /** Always {@code redacted_thinking}. */
    @JsonProperty("type")
    public String type = TYPE;

    /** Opaque, encrypted reasoning payload returned by the model. */
    @JsonProperty("data")
    public String data;

    /** Creates an empty block; used by Jackson. */
    public RedactedThinkingBlock() {
    }

    private RedactedThinkingBlock(Builder builder) {
        this.type = TYPE;
        this.data = builder.data;
    }

    /**
     * Returns a new builder.
     *
     * @return a builder for {@link RedactedThinkingBlock}
     */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link RedactedThinkingBlock}. */
    public static final class Builder {
        private String data;

        private Builder() {
        }

        /**
         * Sets the opaque reasoning payload exactly as the model returned it.
         *
         * @param data the opaque payload
         * @return this builder
         */
        public Builder data(String data) {
            this.data = data;
            return this;
        }

        /**
         * Builds the block.
         *
         * @return the block
         * @throws NullPointerException if {@code data} is not set
         */
        public RedactedThinkingBlock build() {
            Objects.requireNonNull(data, "data");
            return new RedactedThinkingBlock(this);
        }
    }
}
