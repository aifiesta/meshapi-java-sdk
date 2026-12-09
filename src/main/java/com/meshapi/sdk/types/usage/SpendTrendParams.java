package com.meshapi.sdk.types.usage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}. Build with {@link #builder()}.
 */
public final class SpendTrendParams {

    private final String tag;

    private SpendTrendParams(Builder b) {
        this.tag = b.tag;
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * @return the tag filter, or {@code null}
     * @since spec v1.0.457
     */
    public String getTag() {
        return tag;
    }

    /**
     * Returns the non-null parameters as query string pairs.
     *
     * @return an unmodifiable map of query parameters
     */
    public Map<String, String> toQueryParams() {
        Map<String, String> q = new LinkedHashMap<>();
        if (tag != null) {
            q.put("tag", tag);
        }
        return Collections.unmodifiableMap(q);
    }

    /** Builder for {@link SpendTrendParams}. */
    public static final class Builder {
        private String tag;

        private Builder() {
        }

        /**
         * Restricts the spend trend to requests carrying the given tag.
         *
         * @param tag request tag
         * @return this builder
         * @since spec v1.0.457
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /** @return the built parameters */
        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
