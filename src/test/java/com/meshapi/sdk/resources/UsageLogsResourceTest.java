package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.meshapi.sdk.types.logs.LogQueryParams;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UsageLogsResourceTest {

    private String lastPath;
    private Map<String, String> lastQuery;
    private UsageLogsResource logs;

    @BeforeEach
    void setUp() {
        logs = new UsageLogsResource((path, query) -> {
            lastPath = path;
            lastQuery = query;
            return JsonNodeFactory.instance.objectNode().put("status", "success");
        });
    }

    @Test
    void queryRangeSendsPathAndParameters() {
        JsonNode out = logs.queryRange(LogQueryParams.builder().query("{a=\"b\"}").limit(10).build());
        assertEquals("/v1/logs/usage/loki/api/v1/query_range", lastPath);
        assertEquals("10", lastQuery.get("limit"));
        assertEquals("success", out.get("status").asText());
    }

    @Test
    void nullParamsSendEmptyQuery() {
        logs.labels(null);
        assertEquals("/v1/logs/usage/loki/api/v1/labels", lastPath);
        assertTrue(lastQuery.isEmpty());
    }

    @Test
    void eachEndpointMapsToItsPath() {
        String b = "/v1/logs/usage/loki/api/v1";
        logs.query(null); assertEquals(b + "/query", lastPath);
        logs.series(null); assertEquals(b + "/series", lastPath);
        logs.detectedFields(null); assertEquals(b + "/detected_fields", lastPath);
        logs.detectedLabels(null); assertEquals(b + "/detected_labels", lastPath);
        logs.patterns(null); assertEquals(b + "/patterns", lastPath);
        logs.indexStats(null); assertEquals(b + "/index/stats", lastPath);
        logs.indexVolume(null); assertEquals(b + "/index/volume", lastPath);
        logs.indexVolumeRange(null); assertEquals(b + "/index/volume_range", lastPath);
        logs.buildInfo(); assertEquals(b + "/status/buildinfo", lastPath);
    }

    @Test
    void nameSegmentsAreEncoded() {
        logs.labelValues("model id", null);
        assertEquals("/v1/logs/usage/loki/api/v1/label/model%20id/values", lastPath);
        logs.detectedFieldValues("a/b", null);
        assertEquals("/v1/logs/usage/loki/api/v1/detected_field/a%2Fb/values", lastPath);
    }

    @Test
    void blankNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> logs.labelValues(" ", null));
    }

    @Test
    void formatQuerySendsQueryParameter() {
        logs.formatQuery("{a=\"b\"}");
        assertEquals("/v1/logs/usage/loki/api/v1/format_query", lastPath);
        assertEquals("{a=\"b\"}", lastQuery.get("query"));
    }
}
