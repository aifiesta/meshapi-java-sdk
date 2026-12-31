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

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the tag filter, or {@code null}. */
    public String tag() {
        return tag;
    }

    /**
     * @return the query parameters to send, omitting unset values.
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

        /** Limit the spend trend to requests carrying this tag. */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
