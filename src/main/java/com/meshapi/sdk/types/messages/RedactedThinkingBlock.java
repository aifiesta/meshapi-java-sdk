package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * A {@code redacted_thinking} content block in an Anthropic-style message.
 *
 * <p>A model can return a redacted thinking block in its answer. Send it back unchanged in the
 * {@code content} array of a later {@code assistant} message on {@code POST /v1/messages}, so the
 * model keeps its reasoning between steps.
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

    /** The block type discriminator. Always {@value #TYPE}. */
    public static final String TYPE = "redacted_thinking";

    /** Block type. Always {@code redacted_thinking}. */
    @JsonProperty("type")
    public String type = TYPE;

    /** Opaque, encrypted reasoning data. Pass it back unchanged. */
    @JsonProperty("data")
    public String data;

    /** Creates an empty block. Used by Jackson during deserialisation. */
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RedactedThinkingBlock)) {
            return false;
        }
        RedactedThinkingBlock that = (RedactedThinkingBlock) o;
        return Objects.equals(type, that.type) && Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, data);
    }

    /** Builder for {@link RedactedThinkingBlock}. */
    public static final class Builder {
        private String data;

        private Builder() {
        }

        /**
         * Sets the opaque reasoning data returned by the model.
         *
         * @param data the data from the model's earlier {@code redacted_thinking} block
         * @return this builder
         */
        public Builder data(String data) {
            this.data = data;
            return this;
        }

        /**
         * Builds the block.
         *
         * @return a new {@link RedactedThinkingBlock}
         * @throws IllegalStateException if {@code data} is not set
         */
        public RedactedThinkingBlock build() {
            if (data == null) {
                throw new IllegalStateException("data is required");
            }
            return new RedactedThinkingBlock(this);
        }
    }
}
