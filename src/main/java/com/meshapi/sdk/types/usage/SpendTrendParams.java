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

    /** Returns the tag filter, or {@code null}. */
    public String getTag() {
        return tag;
    }

    /** Returns the non-null query parameters in insertion order. */
    public Map<String, String> toQueryParams() {
        Map<String, String> params = new LinkedHashMap<>();
        if (tag != null) {
            params.put("tag", tag);
        }
        return Collections.unmodifiableMap(params);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link SpendTrendParams}. */
    public static final class Builder {
        private String tag;

        /** Limits the spend trend to requests carrying this tag. */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
