package com.meshapi.sdk.types.usage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}.
 *
 * <p>Each tag is sent as a repeated {@code tag=key=value} query parameter. Multiple tags are
 * combined with AND. The API returns 422 when request tags are not enabled for the account.</p>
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

    private SpendTrendParams(Builder builder) {
        this.tags = Collections.unmodifiableMap(new LinkedHashMap<>(builder.tags));
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the tag filters, in insertion order */
    public Map<String, String> getTags() {
        return tags;
    }

    /**
     * Builds the encoded query string, without a leading {@code ?}.
     *
     * @return the query string, or an empty string when no parameters are set
     */
    public String toQueryString() {
        StringJoiner joiner = new StringJoiner("&");
        for (Map.Entry<String, String> e : tags.entrySet()) {
            joiner.add("tag=" + encode(e.getKey() + "=" + e.getValue()));
        }
        return joiner.toString();
    }

    private static String encode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8).replace("+", "%20");
    }

    /** Builder for {@link SpendTrendParams}. */
    public static final class Builder {
        private final Map<String, String> tags = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * Filters the trend to requests carrying this tag.
         *
         * @param key   tag key; must be non-empty and must not contain {@code =}
         * @param value tag value; must not be null
         * @return this builder
         */
        public Builder tag(String key, String value) {
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(value, "value");
            if (key.isEmpty() || key.contains("=")) {
                throw new IllegalArgumentException("tag key must be non-empty and must not contain '='");
            }
            tags.put(key, value);
            return this;
        }

        /**
         * Adds every entry of the map as a tag filter.
         *
         * @param tags tag key/value pairs
         * @return this builder
         */
        public Builder tags(Map<String, String> tags) {
            Objects.requireNonNull(tags, "tags");
            tags.forEach(this::tag);
            return this;
        }

        /** @return the built parameters */
        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
