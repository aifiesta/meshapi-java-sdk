package com.meshapi.sdk.types.usage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}.
 *
 * <pre>{@code
 * SpendTrendParams params = SpendTrendParams.builder()
 *     .tag("team", "search")
 *     .tag("env", "prod")
 *     .build();
 * }</pre>
 *
 * Multiple tags are combined with AND.
 */
public final class SpendTrendParams {

    private final List<String> tags;

    private SpendTrendParams(Builder builder) {
        this.tags = Collections.unmodifiableList(new ArrayList<>(builder.tags));
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** @return tag filters in {@code key=value} form */
    public List<String> getTags() {
        return tags;
    }

    /**
     * Encodes these parameters as a URL query string without the leading {@code ?}.
     *
     * @return the query string, or an empty string when no parameters are set
     */
    public String toQueryString() {
        StringBuilder sb = new StringBuilder();
        for (String tag : tags) {
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append("tag=").append(URLEncoder.encode(tag, StandardCharsets.UTF_8));
        }
        return sb.toString();
    }

    /** Builder for {@link SpendTrendParams}. */
    public static final class Builder {
        private final List<String> tags = new ArrayList<>();

        private Builder() {
        }

        /**
         * Adds a {@code tag=key=value} filter. Repeat to filter on several tags.
         *
         * @param key   tag key; must be non-empty and must not contain {@code =}
         * @param value tag value; must not be {@code null}
         * @return this builder
         */
        public Builder tag(String key, String value) {
            if (key == null || key.isEmpty() || key.indexOf('=') >= 0) {
                throw new IllegalArgumentException("tag key must be non-empty and must not contain '='");
            }
            if (value == null) {
                throw new IllegalArgumentException("tag value must not be null");
            }
            tags.add(key + "=" + value);
            return this;
        }

        /** @return the built parameters */
        public SpendTrendParams build() {
            return new SpendTrendParams(this);
        }
    }
}
