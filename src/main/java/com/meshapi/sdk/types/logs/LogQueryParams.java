package com.meshapi.sdk.types.logs;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Query parameters for the Loki-compatible usage log endpoints under {@code /v1/logs/usage}.
 *
 * <p>Every field is optional. Only fields that are set are sent as query parameters.
 *
 * <pre>{@code
 * LogQueryParams params = LogQueryParams.builder()
 *     .query("{service=\"usage\"}")
 *     .start("2026-12-01T00:00:00Z")
 *     .end("2026-12-02T00:00:00Z")
 *     .limit(100)
 *     .build();
 * }</pre>
 */
public final class LogQueryParams {

    private final String query;
    private final String start;
    private final String end;
    private final String since;
    private final Integer limit;
    private final String direction;
    private final String step;

    private LogQueryParams(Builder b) {
        this.query = b.query;
        this.start = b.start;
        this.end = b.end;
        this.since = b.since;
        this.limit = b.limit;
        this.direction = b.direction;
        this.step = b.step;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the LogQL query, or {@code null}. */
    public String getQuery() { return query; }

    /** @return the start of the time range, or {@code null}. */
    public String getStart() { return start; }

    /** @return the end of the time range, or {@code null}. */
    public String getEnd() { return end; }

    /** @return the relative look-back window (for example {@code 1h}), or {@code null}. */
    public String getSince() { return since; }

    /** @return the maximum number of entries, or {@code null}. */
    public Integer getLimit() { return limit; }

    /** @return the sort direction ({@code forward} or {@code backward}), or {@code null}. */
    public String getDirection() { return direction; }

    /** @return the query resolution step, or {@code null}. */
    public String getStep() { return step; }

    /**
     * Returns the set fields as query parameters, in a stable order.
     *
     * @return an unmodifiable map of parameter name to value
     */
    public Map<String, String> toQueryMap() {
        Map<String, String> m = new LinkedHashMap<>();
        put(m, "query", query);
        put(m, "start", start);
        put(m, "end", end);
        put(m, "since", since);
        put(m, "limit", limit == null ? null : String.valueOf(limit));
        put(m, "direction", direction);
        put(m, "step", step);
        return Collections.unmodifiableMap(m);
    }

    private static void put(Map<String, String> m, String key, String value) {
        if (value != null) {
            m.put(key, value);
        }
    }

    /** Builder for {@link LogQueryParams}. */
    public static final class Builder {
        private String query;
        private String start;
        private String end;
        private String since;
        private Integer limit;
        private String direction;
        private String step;

        private Builder() {}

        /** @param query LogQL query @return this builder */
        public Builder query(String query) { this.query = query; return this; }

        /** @param start start of the time range (RFC 3339 or Unix nanoseconds) @return this builder */
        public Builder start(String start) { this.start = start; return this; }

        /** @param end end of the time range (RFC 3339 or Unix nanoseconds) @return this builder */
        public Builder end(String end) { this.end = end; return this; }

        /** @param since relative look-back window, for example {@code 1h} @return this builder */
        public Builder since(String since) { this.since = since; return this; }

        /** @param limit maximum number of entries; must be positive @return this builder */
        public Builder limit(Integer limit) {
            if (limit != null && limit <= 0) {
                throw new IllegalArgumentException("limit must be positive");
            }
            this.limit = limit;
            return this;
        }

        /** @param direction {@code forward} or {@code backward} @return this builder */
        public Builder direction(String direction) { this.direction = direction; return this; }

        /** @param step query resolution step, for example {@code 60s} @return this builder */
        public Builder step(String step) { this.step = step; return this; }

        /** @return the built parameters */
        public LogQueryParams build() {
            return new LogQueryParams(this);
        }
    }
}
