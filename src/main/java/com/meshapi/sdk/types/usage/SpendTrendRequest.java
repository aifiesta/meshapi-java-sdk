package com.meshapi.sdk.types.usage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}.
 *
 * <p>Each {@link Builder#tag(String, String)} call adds one {@code tag=key=value} filter.
 * Multiple tags are combined with AND.
 *
 * <pre>{@code
 * SpendTrendRequest req = SpendTrendRequest.builder()
 *     .tag("team", "search")
 *     .tag("env", "prod")
 *     .build();
 * String query = req.toQueryString(); // tag=team%3Dsearch&tag=env%3Dprod
 * }</pre>
 */
public final class SpendTrendRequest {

    private final List<String> tags;

    private SpendTrendRequest(Builder b) {
        this.tags = Collections.unmodifiableList(new ArrayList<>(b.tags));
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the tag filters, each in {@code key=value} form. */
    public List<String> getTags() {
        return tags;
    }

    /**
     * Builds the URL query string, without a leading {@code ?}.
     *
     * @return the encoded query string, or an empty string when no filters are set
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

    /** Builder for {@link SpendTrendRequest}. */
    public static final class Builder {
        private final List<String> tags = new ArrayList<>();

        private Builder() {
        }

        /**
         * Adds a {@code tag=key=value} filter. Repeat to filter on several tags (AND).
         *
         * @param key   tag key, non-empty
         * @param value tag value, non-null
         * @return this builder
         */
        public Builder tag(String key, String value) {
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(value, "value");
            if (key.isEmpty()) {
                throw new IllegalArgumentException("tag key must not be empty");
            }
            tags.add(key + "=" + value);
            return this;
        }

        /** @return the request. */
        public SpendTrendRequest build() {
            return new SpendTrendRequest(this);
        }
    }
}
