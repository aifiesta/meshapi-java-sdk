package com.meshapi.sdk.types.usage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}.
 *
 * <p>Each {@link Builder#tag(String, String)} call adds one {@code tag=key=value} filter.
 * Multiple tags are combined with AND. The server answers 422 when request tags are not
 * enabled for your account.
 *
 * <pre>{@code
 * SpendTrendParams params = SpendTrendParams.builder()
 *     .tag("team", "search")
 *     .tag("env", "prod")
 *     .build();
 * }</pre>
 */
public final class SpendTrendParams {

    private final List<String> tags;

    private SpendTrendParams(Builder b) {
        this.tags = Collections.unmodifiableList(new ArrayList<>(b.tags));
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the tag filters as {@code key=value} strings, in insertion order. */
    public List<String> tags() {
        return tags;
    }

    /**
     * Renders the parameters as a URL query string without the leading {@code ?}.
     *
     * @return for example {@code tag=team%3Dsearch&tag=env%3Dprod}, or an empty string
     */
    public String toQueryString() {
        StringBuilder sb = new StringBuilder();
        for (String t : tags) {
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append("tag=").append(URLEncoder.encode(t, StandardCharsets.UTF_8));
        }
        return sb.toString();
    }

    /** Builder for {@link SpendTrendParams}. */
    public static final class Builder {
        private final List<String> tags = new ArrayList<>();

        private Builder() {
        }

        /**
         * Adds a {@code key=value} tag filter.
         *
         * @param key   tag key; must be non-empty and must not contain {@code =}
         * @param value tag value; must not be null
         * @return this builder
         */
        public Builder tag(String key, String value) {
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(value, "value");
            if (key.isEmpty() || key.indexOf('=') >= 0) {
                throw new IllegalArgumentException("tag key must be non-empty and must not contain '='");
            }
            tags.add(key + "=" + value);
            return this;
        }

        /**
         * Adds every entry of the map as a tag filter.
         *
         * @param tagMap tag keys to values
         * @return this builder
         */
        public Builder tags(Map<String, String> tagMap) {
            Objects.requireNonNull(tagMap, "tagMap");
            tagMap.forEach(this::tag);
            return this;
        }

        /** @return the built parameters. */
        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
