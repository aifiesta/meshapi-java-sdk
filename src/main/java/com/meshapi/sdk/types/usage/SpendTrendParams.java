package com.meshapi.sdk.types.usage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}.
 *
 * <pre>{@code
 * SpendTrendParams params = SpendTrendParams.builder()
 *     .tag("production")
 *     .build();
 * }</pre>
 */
public final class SpendTrendParams {

    private final String tag;

    private SpendTrendParams(Builder builder) {
        this.tag = builder.tag;
    }

    /** @return the tag filter, or {@code null} if unset */
    public String getTag() {
        return tag;
    }

    /**
     * @return the query parameters to send; unset values are omitted
     */
    public Map<String, String> toQueryParams() {
        Map<String, String> query = new LinkedHashMap<>();
        if (tag != null) {
            query.put("tag", tag);
        }
        return Collections.unmodifiableMap(query);
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link SpendTrendParams}. */
    public static final class Builder {
        private String tag;

        private Builder() {
        }

        /**
         * Limit the spend trend to requests carrying this tag.
         *
         * @param tag tag value
         * @return this builder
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
