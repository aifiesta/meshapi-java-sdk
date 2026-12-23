package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * A redacted thinking content block in an Anthropic-style message.
 *
 * <p>Claude may return a {@code redacted_thinking} block in place of a regular
 * thinking block. The block carries opaque, encrypted reasoning data. Send it back
 * unchanged in the {@code content} array of a later assistant message on
 * {@code POST /v1/messages} so the model keeps its reasoning between tool-use steps.</p>
 *
 * <p>{@code AnthropicMessage.content} accepts this block alongside
 * {@code ImageBlock}, {@code TextBlock}, {@code ThinkingBlock},
 * {@code ToolResultBlock} and {@code ToolUseBlock}.</p>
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

    /** The block type discriminator sent on the wire. */
    public static final String TYPE = "redacted_thinking";

    @JsonProperty("type")
    private String type = TYPE;

    @JsonProperty("data")
    private String data;

    /** No-arg constructor for Jackson. */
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
     * Returns the block type, always {@code redacted_thinking}.
     *
     * @return the block type
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the opaque redacted reasoning data. Pass it back unchanged.
     *
     * @return the redacted data
     */
    public String getData() {
        return data;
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

    @Override
    public String toString() {
        return "RedactedThinkingBlock{type='" + type + "'}";
    }

    /** Builder for {@link RedactedThinkingBlock}. */
    public static final class Builder {
        private String data;

        private Builder() {
        }

        /**
         * Sets the opaque redacted reasoning data returned by the model.
         *
         * @param data the redacted data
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
