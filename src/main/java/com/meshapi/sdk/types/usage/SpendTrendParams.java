package com.meshapi.sdk.types.usage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}.
 */
public final class SpendTrendParams {

    private final String tag;

    private SpendTrendParams(Builder b) {
        this.tag = b.tag;
    }

    /** @return the tag to filter on, or {@code null}. */
    public String getTag() {
        return tag;
    }

    /**
     * @return the non-null parameters as a query map, in a stable order.
     */
    public Map<String, String> toQueryParams() {
        Map<String, String> q = new LinkedHashMap<>();
        if (tag != null) {
            q.put("tag", tag);
        }
        return Collections.unmodifiableMap(q);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String tag;

        /**
         * Limit the spend trend to requests carrying this tag.
         *
         * @param tag the tag value
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
