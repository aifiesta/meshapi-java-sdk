package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * A {@code redacted_thinking} content block in an Anthropic-style message.
 *
 * <p>{@code AnthropicMessage.content} accepts this block alongside image, text, thinking,
 * tool-result and tool-use blocks. Send redacted thinking blocks back unchanged, in their
 * original order, so a model can continue its reasoning across tool-using turns on
 * {@code POST /v1/messages}.
 *
 * <p>The {@code data} value is opaque. Do not modify it.
 *
 * <pre>{@code
 * RedactedThinkingBlock block = RedactedThinkingBlock.builder()
 *     .data(previous.getData())
 *     .build();
 * }</pre>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class RedactedThinkingBlock {

    /** The block type discriminator. */
    public static final String TYPE = "redacted_thinking";

    @JsonProperty("type")
    private final String type;

    @JsonProperty("data")
    private final String data;

    @JsonCreator
    RedactedThinkingBlock(
            @JsonProperty("type") String type,
            @JsonProperty("data") String data) {
        this.type = type == null ? TYPE : type;
        this.data = data;
    }

    private RedactedThinkingBlock(Builder builder) {
        this.type = TYPE;
        this.data = builder.data;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return always {@code "redacted_thinking"}. */
    public String getType() {
        return type;
    }

    /** @return the opaque, encrypted reasoning payload. */
    public String getData() {
        return data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RedactedThinkingBlock)) return false;
        RedactedThinkingBlock that = (RedactedThinkingBlock) o;
        return Objects.equals(type, that.type) && Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, data);
    }

    @Override
    public String toString() {
        return "RedactedThinkingBlock{type=" + type + "}";
    }

    /** Builder for {@link RedactedThinkingBlock}. */
    public static final class Builder {
        private String data;

        private Builder() {
        }

        /**
         * Sets the opaque payload returned by the model.
         *
         * @param data the payload, sent back unchanged
         * @return this builder
         */
        public Builder data(String data) {
            this.data = data;
            return this;
        }

        /**
         * @return the block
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
