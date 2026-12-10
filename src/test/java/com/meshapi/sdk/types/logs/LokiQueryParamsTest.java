package com.meshapi.sdk.types.logs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LokiQueryParamsTest {

    @Test
    void buildsEndpointPaths() {
        assertEquals("/v1/logs/usage/loki/api/v1/query_range", LokiQueryParams.path("query_range"));
        assertEquals("/v1/logs/usage/loki/api/v1/index/stats", LokiQueryParams.path("/index/stats"));
        assertEquals("/v1/logs/usage/loki/api/v1/label/end_user_id/values",
            LokiQueryParams.labelValuesPath("end_user_id"));
        assertEquals("/v1/logs/usage/loki/api/v1/detected_field/cost_usd/values",
            LokiQueryParams.detectedFieldValuesPath("cost_usd"));
    }

    @Test
    void rejectsEmptyNames() {
        assertThrows(IllegalArgumentException.class, () -> LokiQueryParams.labelValuesPath(""));
        assertThrows(IllegalArgumentException.class, () -> LokiQueryParams.path(null));
    }

    @Test
    void rendersEncodedQueryStringInOrder() {
        String qs = LokiQueryParams.builder()
            .query("{status=\"error\"}")
            .limit(50)
            .direction("backward")
            .build()
            .toQueryString();
        assertEquals("?query=%7Bstatus%3D%22error%22%7D&limit=50&direction=backward", qs);
    }

    @Test
    void emptyParamsRenderNothing() {
        assertEquals("", LokiQueryParams.builder().build().toQueryString());
    }

    @Test
    void nullValueRemovesParam() {
        LokiQueryParams params = LokiQueryParams.builder().step("1m").step(null).build();
        assertEquals(0, params.asMap().size());
    }
}
