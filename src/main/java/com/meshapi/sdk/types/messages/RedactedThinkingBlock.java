package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * A redacted thinking content block in an Anthropic-style message.
 *
 * <p>Claude can return part of its reasoning in encrypted form as a
 * {@code redacted_thinking} block. The {@code data} payload is opaque and
 * must be sent back unchanged in a later {@code assistant} turn of a
 * {@code POST /v1/messages} request so the model keeps its reasoning
 * between steps (for example, across tool calls).
 *
 * <p>Serialised form:
 * <pre>{@code
 * {"type": "redacted_thinking", "data": "..."}
 * }</pre>
 *
 * <p>Example:
 * <pre>{@code
 * RedactedThinkingBlock block = RedactedThinkingBlock.builder()
 *     .data(previousBlock.data)
 *     .build();
 * }</pre>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class RedactedThinkingBlock {

    /** The block type discriminator. Always {@code redacted_thinking}. */
    public static final String TYPE = "redacted_thinking";

    /** Block type. Always {@value #TYPE}. */
    @JsonProperty("type")
    public String type = TYPE;

    /** Opaque, encrypted reasoning payload. Send it back unchanged. */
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

    /**
     * Creates a block from an opaque payload previously returned by the API.
     *
     * @param data the opaque payload
     * @return a new block
     */
    public static RedactedThinkingBlock of(String data) {
        return builder().data(data).build();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RedactedThinkingBlock)) {
            return false;
        }
        RedactedThinkingBlock other = (RedactedThinkingBlock) o;
        return Objects.equals(type, other.type) && Objects.equals(data, other.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, data);
    }

    @Override
    public String toString() {
        return "RedactedThinkingBlock{type='" + type + "', data=<redacted>}";
    }

    /** Builder for {@link RedactedThinkingBlock}. */
    public static final class Builder {
        private String data;

        private Builder() {
        }

        /**
         * Sets the opaque payload.
         *
         * @param data the opaque payload returned by the API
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
