package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UsageTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void usageEventOutReadsNewFields() throws Exception {
        String json = "{\"error_param\":\"reasoning_effort\","
                + "\"error_param_reason\":\"parameter_not_supported\","
                + "\"source\":\"openai-sdk-python\"}";
        UsageEventOut event = mapper.readValue(json, UsageEventOut.class);
        assertEquals("reasoning_effort", event.errorParam);
        assertEquals("parameter_not_supported", event.errorParamReason);
        assertEquals("openai-sdk-python", event.source);
    }

    @Test
    void usageEventOutErrorParamsAreNullable() throws Exception {
        UsageEventOut event = mapper.readValue(
                "{\"error_param\":null,\"error_param_reason\":null,\"source\":\"unknown\"}",
                UsageEventOut.class);
        assertNull(event.errorParam);
        assertNull(event.errorParamReason);
        assertEquals("unknown", event.source);
    }

    @Test
    void usageFilterSerializesSource() throws Exception {
        UsageFilter filter = UsageFilter.builder().source("unknown").build();
        assertEquals("{\"source\":\"unknown\"}", mapper.writeValueAsString(filter));
    }

    @Test
    void usageFilterOmitsUnsetSource() throws Exception {
        assertEquals("{}", mapper.writeValueAsString(UsageFilter.builder().build()));
    }

    @Test
    void spendTrendParamsIncludesTag() {
        SpendTrendParams params = SpendTrendParams.builder().tag("production").build();
        assertEquals(Map.of("tag", "production"), params.toQueryParams());
    }

    @Test
    void spendTrendParamsOmitsUnsetTag() {
        assertTrue(SpendTrendParams.builder().build().toQueryParams().isEmpty());
    }
}
