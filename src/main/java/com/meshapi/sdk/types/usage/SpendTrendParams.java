package com.meshapi.sdk.types.usage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}.
 *
 * <p>Each {@link Builder#tag(String, String)} call adds one {@code tag=key=value} filter.
 * Multiple tags are combined with AND.
 *
 * <pre>{@code
 * SpendTrendParams params = SpendTrendParams.builder()
 *     .tag("team", "search")
 *     .tag("env", "prod")
 *     .build();
 * }</pre>
 */
public final class SpendTrendParams {

    private final Map<String, String> tags;

    private SpendTrendParams(Builder b) {
        this.tags = Collections.unmodifiableMap(new LinkedHashMap<>(b.tags));
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the tag filters, in insertion order. */
    public Map<String, String> tags() {
        return tags;
    }

    /**
     * Builds the query string, without a leading {@code ?}.
     *
     * @return the encoded query, or an empty string when no filters are set
     */
    public String toQueryString() {
        List<String> parts = new ArrayList<>();
        for (Map.Entry<String, String> e : tags.entrySet()) {
            parts.add("tag=" + URLEncoder.encode(e.getKey() + "=" + e.getValue(), StandardCharsets.UTF_8));
        }
        return String.join("&", parts);
    }

    /** Builder for {@link SpendTrendParams}. */
    public static final class Builder {
        private final Map<String, String> tags = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * Adds a {@code tag=key=value} filter. A repeated key replaces the earlier value.
         *
         * @param key tag key, not blank
         * @param value tag value, not null
         * @return this builder
         */
        public Builder tag(String key, String value) {
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(value, "value");
            if (key.isBlank()) {
                throw new IllegalArgumentException("tag key must not be blank");
            }
            tags.put(key, value);
            return this;
        }

        /**
         * Adds several tag filters.
         *
         * @param tags key/value pairs
         * @return this builder
         */
        public Builder tags(Map<String, String> tags) {
            Objects.requireNonNull(tags, "tags");
            tags.forEach(this::tag);
            return this;
        }

        /** @return the immutable params. */
        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
