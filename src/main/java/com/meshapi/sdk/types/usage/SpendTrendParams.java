package com.meshapi.sdk.types.usage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Query parameters for {@code GET /v1/usage/spend-trend}. Build with
 * {@link #builder()}.
 */
public final class SpendTrendParams {

    private final String tag;

    private SpendTrendParams(Builder b) {
        this.tag = b.tag;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** @since spec v1.0.460 */
    public String getTag() {
        return tag;
    }

    /**
     * @return the query string including the leading {@code ?}, or an empty
     *     string when no parameter is set
     */
    public String toQueryString() {
        if (tag == null || tag.isEmpty()) {
            return "";
        }
        return "?tag=" + URLEncoder.encode(tag, StandardCharsets.UTF_8);
    }

    public static final class Builder {
        private String tag;

        private Builder() {}

        /**
         * Restrict the spend trend to requests carrying this tag.
         *
         * @since spec v1.0.460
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
