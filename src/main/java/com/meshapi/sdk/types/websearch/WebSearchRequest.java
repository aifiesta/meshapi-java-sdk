package com.meshapi.sdk.types.websearch;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for {@code POST /v1/web/search}.
 *
 * <p>Build instances with {@link #builder()}. Unset fields are omitted from the JSON body.
 *
 * <pre>{@code
 * WebSearchRequest req = WebSearchRequest.builder()
 *     .query("aurora borealis")
 *     .includeImages(true)
 *     .includeImageDescriptions(true)
 *     .build();
 * }</pre>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class WebSearchRequest {

    @JsonProperty("query")
    private final String query;

    @JsonProperty("search_depth")
    private final String searchDepth;

    @JsonProperty("include_images")
    private final Boolean includeImages;

    @JsonProperty("include_image_descriptions")
    private final Boolean includeImageDescriptions;

    private WebSearchRequest(Builder b) {
        this.query = b.query;
        this.searchDepth = b.searchDepth;
        this.includeImages = b.includeImages;
        this.includeImageDescriptions = b.includeImageDescriptions;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the search query. */
    public String getQuery() {
        return query;
    }

    /** @return the search depth, or {@code null} if unset. */
    public String getSearchDepth() {
        return searchDepth;
    }

    /** @return whether images are requested, or {@code null} if unset. */
    public Boolean getIncludeImages() {
        return includeImages;
    }

    /** @return whether image descriptions are requested, or {@code null} if unset. */
    public Boolean getIncludeImageDescriptions() {
        return includeImageDescriptions;
    }

    /** Builder for {@link WebSearchRequest}. */
    public static final class Builder {
        private String query;
        private String searchDepth;
        private Boolean includeImages;
        private Boolean includeImageDescriptions;

        private Builder() {
        }

        /**
         * Sets the search query.
         *
         * @param query the query text
         * @return this builder
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * Sets the search depth.
         *
         * @param searchDepth the search depth
         * @return this builder
         */
        public Builder searchDepth(String searchDepth) {
            this.searchDepth = searchDepth;
            return this;
        }

        /**
         * Requests images alongside the results. The response then carries
         * {@link WebSearchResponse#images}.
         *
         * @param includeImages {@code true} to return images
         * @return this builder
         */
        public Builder includeImages(Boolean includeImages) {
            this.includeImages = includeImages;
            return this;
        }

        /**
         * Requests a description for each returned image. Requires
         * {@link #includeImages(Boolean)} set to {@code true}.
         *
         * @param includeImageDescriptions {@code true} to return image descriptions
         * @return this builder
         */
        public Builder includeImageDescriptions(Boolean includeImageDescriptions) {
            this.includeImageDescriptions = includeImageDescriptions;
            return this;
        }

        /** @return the built request. */
        public WebSearchRequest build() {
            return new WebSearchRequest(this);
        }
    }
}
