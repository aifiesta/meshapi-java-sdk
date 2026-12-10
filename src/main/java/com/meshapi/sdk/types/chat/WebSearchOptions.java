package com.meshapi.sdk.types.chat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Options for hosted web search on a chat completion request.
 *
 * <p>Serialised as the {@code web_search_options} field of
 * {@code POST /v1/chat/completions}. Only {@code search_context_size} is accepted;
 * the API rejects any other key with a 400.
 *
 * <pre>{@code
 * WebSearchOptions options = WebSearchOptions.builder()
 *     .searchContextSize("medium")
 *     .build();
 * }</pre>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WebSearchOptions {

    @JsonProperty("search_context_size")
    private String searchContextSize;

    /** Required by Jackson. */
    public WebSearchOptions() {
    }

    private WebSearchOptions(Builder builder) {
        this.searchContextSize = builder.searchContextSize;
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** @return how much search context the model may use, or {@code null} for the default */
    public String getSearchContextSize() {
        return searchContextSize;
    }

    /** Builder for {@link WebSearchOptions}. */
    public static final class Builder {
        private String searchContextSize;

        private Builder() {
        }

        /**
         * Sets the amount of search context the model may use.
         *
         * @param searchContextSize the context size value
         * @return this builder
         */
        public Builder searchContextSize(String searchContextSize) {
            this.searchContextSize = searchContextSize;
            return this;
        }

        /** @return the built options */
        public WebSearchOptions build() {
            return new WebSearchOptions(this);
        }
    }
}
