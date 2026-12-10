package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.meshapi.sdk.types.logs.LogQueryParams;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Loki-compatible read access to per-request usage records under {@code /v1/logs/usage}.
 *
 * <p>Each record describes one served request (requested and served model, tokens, cost,
 * status, error code, request id and tags). Requests need a key with {@code logs:read}.
 * Responses are returned as raw JSON in the Loki response shape.
 *
 * <pre>{@code
 * JsonNode result = usageLogs.queryRange(LogQueryParams.builder()
 *     .query("{service=\"usage\"}")
 *     .since("1h")
 *     .limit(50)
 *     .build());
 * }</pre>
 */
public final class UsageLogsResource {

    static final String BASE = "/v1/logs/usage/loki/api/v1";

    /** Performs an authenticated GET and returns the parsed JSON body. */
    @FunctionalInterface
    public interface Transport {
        /**
         * @param path  request path, starting with {@code /v1}
         * @param query query parameters to send
         * @return the parsed JSON response
         */
        JsonNode get(String path, Map<String, String> query);
    }

    private final Transport transport;

    /** @param transport the transport used to send GET requests */
    public UsageLogsResource(Transport transport) {
        this.transport = Objects.requireNonNull(transport, "transport");
    }

    /** {@code GET /v1/logs/usage/loki/api/v1/query}: evaluates a query at a single point in time. */
    public JsonNode query(LogQueryParams params) { return get("/query", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/query_range}: evaluates a query over a time range. */
    public JsonNode queryRange(LogQueryParams params) { return get("/query_range", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/labels}: lists label names. */
    public JsonNode labels(LogQueryParams params) { return get("/labels", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/label/{name}/values}: lists values for one label. */
    public JsonNode labelValues(String name, LogQueryParams params) {
        return get("/label/" + encodeSegment(name) + "/values", params);
    }

    /** {@code GET /v1/logs/usage/loki/api/v1/series}: lists streams that match the query. */
    public JsonNode series(LogQueryParams params) { return get("/series", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/detected_fields}: lists fields detected in matching records. */
    public JsonNode detectedFields(LogQueryParams params) { return get("/detected_fields", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/detected_field/{name}/values}: lists values for one detected field. */
    public JsonNode detectedFieldValues(String name, LogQueryParams params) {
        return get("/detected_field/" + encodeSegment(name) + "/values", params);
    }

    /** {@code GET /v1/logs/usage/loki/api/v1/detected_labels}: lists labels detected in matching streams. */
    public JsonNode detectedLabels(LogQueryParams params) { return get("/detected_labels", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/patterns}: returns log patterns for the query. */
    public JsonNode patterns(LogQueryParams params) { return get("/patterns", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/index/stats}: returns index statistics for the query. */
    public JsonNode indexStats(LogQueryParams params) { return get("/index/stats", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/index/volume}: returns log volume for the query. */
    public JsonNode indexVolume(LogQueryParams params) { return get("/index/volume", params); }

    /** {@code GET /v1/logs/usage/loki/api/v1/index/volume_range}: returns log volume over a time range. */
    public JsonNode indexVolumeRange(LogQueryParams params) { return get("/index/volume_range", params); }

    /**
     * {@code GET /v1/logs/usage/loki/api/v1/format_query}: returns the query in canonical form.
     *
     * @param query the LogQL query to format
     */
    public JsonNode formatQuery(String query) {
        Objects.requireNonNull(query, "query");
        Map<String, String> q = new LinkedHashMap<>();
        q.put("query", query);
        return transport.get(BASE + "/format_query", Collections.unmodifiableMap(q));
    }

    /** {@code GET /v1/logs/usage/loki/api/v1/status/buildinfo}: returns build information. */
    public JsonNode buildInfo() {
        return transport.get(BASE + "/status/buildinfo", Collections.emptyMap());
    }

    private JsonNode get(String suffix, LogQueryParams params) {
        Map<String, String> q = params == null ? Collections.emptyMap() : params.toQueryMap();
        return transport.get(BASE + suffix, q);
    }

    static String encodeSegment(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        return URLEncoder.encode(name, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
