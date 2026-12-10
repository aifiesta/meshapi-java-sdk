package com.meshapi.sdk.types.chat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Options for web search on a chat completion request, sent as
 * {@code web_search_options} on {@code POST /v1/chat/completions}.
 *
 * <p>Only {@code search_context_size} is accepted. Any other key is
 * rejected by the API with a 400.</p>
 *
 * <pre>{@code
 * WebSearchOptions options = WebSearchOptions.builder()
 *     .searchContextSize(WebSearchOptions.CONTEXT_MEDIUM)
 *     .build();
 * }</pre>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WebSearchOptions {

    /** Low search context size. */
    public static final String CONTEXT_LOW = "low";
    /** Medium search context size. */
    public static final String CONTEXT_MEDIUM = "medium";
    /** High search context size. */
    public static final String CONTEXT_HIGH = "high";

    @JsonProperty("search_context_size")
    private String searchContextSize;

    /** Creates empty options; used by Jackson. */
    public WebSearchOptions() {
    }

    private WebSearchOptions(Builder builder) {
        this.searchContextSize = builder.searchContextSize;
    }

    /**
     * Returns a new builder.
     *
     * @return a builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns how much search context the model receives.
     *
     * @return the search context size, or {@code null} if unset
     */
    public String getSearchContextSize() {
        return searchContextSize;
    }

    /** Builder for {@link WebSearchOptions}. */
    public static final class Builder {
        private String searchContextSize;

        private Builder() {
        }

        /**
         * Sets how much search context the model receives
         * ({@code low}, {@code medium} or {@code high}).
         *
         * @param searchContextSize the search context size
         * @return this builder
         */
        public Builder searchContextSize(String searchContextSize) {
            this.searchContextSize = searchContextSize;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the options
         */
        public WebSearchOptions build() {
            return new WebSearchOptions(this);
        }
    }
}
