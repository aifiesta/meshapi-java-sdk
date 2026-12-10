package com.meshapi.sdk.types.logs;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Query parameters for the Loki-compatible usage log endpoints under
 * {@code /v1/logs/usage/loki/api/v1}, such as {@code GET .../query},
 * {@code GET .../query_range}, {@code GET .../labels} and {@code GET .../series}.
 *
 * <p>These endpoints serve one {@code usage_event} record per served request
 * and require a key with the {@code logs:read} permission.</p>
 *
 * <pre>{@code
 * String qs = LokiQueryParams.builder()
 *     .query("{service=\"usage\"}")
 *     .limit(100)
 *     .build()
 *     .toQueryString();
 * String path = LokiQueryParams.path("query_range") + qs;
 * }</pre>
 */
public final class LokiQueryParams {

    /** Base path of the usage log endpoints. */
    public static final String BASE_PATH = "/v1/logs/usage/loki/api/v1";

    private final Map<String, String> params;

    private LokiQueryParams(Builder builder) {
        this.params = new LinkedHashMap<>(builder.params);
    }

    /**
     * Returns a new builder.
     *
     * @return a builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the full path of a usage log endpoint.
     *
     * @param endpoint the endpoint suffix, for example {@code query_range} or {@code index/stats}
     * @return the full path
     */
    public static String path(String endpoint) {
        if (endpoint == null || endpoint.isEmpty()) {
            throw new IllegalArgumentException("endpoint must not be empty");
        }
        String trimmed = endpoint.startsWith("/") ? endpoint.substring(1) : endpoint;
        return BASE_PATH + "/" + trimmed;
    }

    /**
     * Returns the path for {@code GET .../label/{name}/values}.
     *
     * @param name the label name
     * @return the full path
     */
    public static String labelValuesPath(String name) {
        return BASE_PATH + "/label/" + encode(requireName(name)) + "/values";
    }

    /**
     * Returns the path for {@code GET .../detected_field/{name}/values}.
     *
     * @param name the detected field name
     * @return the full path
     */
    public static String detectedFieldValuesPath(String name) {
        return BASE_PATH + "/detected_field/" + encode(requireName(name)) + "/values";
    }

    /**
     * Returns the parameters as an unmodifiable map, in insertion order.
     *
     * @return the parameters
     */
    public Map<String, String> asMap() {
        return java.util.Collections.unmodifiableMap(params);
    }

    /**
     * Renders the parameters as a URL query string with a leading {@code ?},
     * or an empty string when no parameter is set.
     *
     * @return the query string
     */
    public String toQueryString() {
        if (params.isEmpty()) {
            return "";
        }
        StringJoiner joiner = new StringJoiner("&", "?", "");
        for (Map.Entry<String, String> e : params.entrySet()) {
            joiner.add(encode(e.getKey()) + "=" + encode(e.getValue()));
        }
        return joiner.toString();
    }

    private static String requireName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name must not be empty");
        }
        return name;
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }

    /** Builder for {@link LokiQueryParams}. */
    public static final class Builder {
        private final Map<String, String> params = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * Sets the LogQL query ({@code query}).
         *
         * @param query the LogQL expression
         * @return this builder
         */
        public Builder query(String query) {
            return param("query", query);
        }

        /**
         * Sets the start of the time range ({@code start}).
         *
         * @param start an RFC 3339 timestamp or Unix epoch in nanoseconds
         * @return this builder
         */
        public Builder start(String start) {
            return param("start", start);
        }

        /**
         * Sets the end of the time range ({@code end}).
         *
         * @param end an RFC 3339 timestamp or Unix epoch in nanoseconds
         * @return this builder
         */
        public Builder end(String end) {
            return param("end", end);
        }

        /**
         * Sets the evaluation time for instant queries ({@code time}).
         *
         * @param time an RFC 3339 timestamp or Unix epoch in nanoseconds
         * @return this builder
         */
        public Builder time(String time) {
            return param("time", time);
        }

        /**
         * Sets the maximum number of entries returned ({@code limit}).
         *
         * @param limit the limit
         * @return this builder
         */
        public Builder limit(int limit) {
            return param("limit", Integer.toString(limit));
        }

        /**
         * Sets the sort order ({@code direction}), {@code forward} or {@code backward}.
         *
         * @param direction the direction
         * @return this builder
         */
        public Builder direction(String direction) {
            return param("direction", direction);
        }

        /**
         * Sets the query resolution step for range queries ({@code step}).
         *
         * @param step a duration such as {@code 1m}
         * @return this builder
         */
        public Builder step(String step) {
            return param("step", step);
        }

        /**
         * Adds a series selector ({@code match[]}) for {@code GET .../series}.
         *
         * @param match the selector
         * @return this builder
         */
        public Builder match(String match) {
            return param("match[]", match);
        }

        /**
         * Sets any other query parameter. A {@code null} value removes it.
         *
         * @param name  the parameter name
         * @param value the parameter value
         * @return this builder
         */
        public Builder param(String name, String value) {
            if (value == null) {
                params.remove(name);
            } else {
                params.put(name, value);
            }
            return this;
        }

        /**
         * Builds the parameters.
         *
         * @return the parameters
         */
        public LokiQueryParams build() {
            return new LokiQueryParams(this);
        }
    }
}
