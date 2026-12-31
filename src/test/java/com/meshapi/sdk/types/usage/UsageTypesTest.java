package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UsageTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void usageEventOutReadsSource() throws Exception {
        UsageEventOut e = mapper.readValue("{\"id\":\"u1\",\"source\":\"openai-sdk-python\"}", UsageEventOut.class);
        assertEquals("openai-sdk-python", e.source);
    }

    @Test
    void usageFilterSerializesSource() throws Exception {
        String json = mapper.writeValueAsString(UsageFilter.builder().source("unknown").build());
        assertEquals("{\"source\":\"unknown\"}", json);
    }

    @Test
    void usageFilterOmitsNullSource() throws Exception {
        assertEquals("{}", mapper.writeValueAsString(UsageFilter.builder().build()));
    }

    @Test
    void spendTrendParamsIncludesTag() {
        Map<String, String> q = SpendTrendParams.builder().tag("prod").build().toQueryParams();
        assertEquals(Map.of("tag", "prod"), q);
    }

    @Test
    void spendTrendParamsOmitsNullTag() {
        assertTrue(SpendTrendParams.builder().build().toQueryParams().isEmpty());
    }
}
