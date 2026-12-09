package com.meshapi.sdk.types;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.usage.SpendTrendParams;
import com.meshapi.sdk.types.usage.UsageEventOut;
import com.meshapi.sdk.types.usage.UsageFilter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsageTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void usageEventReadsNewFields() throws Exception {
        String json = "{\"id\":\"evt_1\",\"error_param\":\"top_p\",\"error_param_reason\":\"value_not_supported\",\"source\":\"openai-sdk-python\"}";
        UsageEventOut e = mapper.readValue(json, UsageEventOut.class);
        assertEquals("top_p", e.errorParam);
        assertEquals("value_not_supported", e.errorParamReason);
        assertEquals("openai-sdk-python", e.source);
    }

    @Test
    void usageEventNewFieldsAreNullWhenAbsent() throws Exception {
        UsageEventOut e = mapper.readValue("{\"id\":\"evt_2\",\"extra\":1}", UsageEventOut.class);
        assertNull(e.errorParam);
        assertNull(e.errorParamReason);
        assertNull(e.source);
    }

    @Test
    void usageFilterSerialisesSource() throws Exception {
        String json = mapper.writeValueAsString(UsageFilter.builder().source("sdk").build());
        assertEquals("{\"source\":\"sdk\"}", json);
    }

    @Test
    void usageFilterOmitsUnsetSource() throws Exception {
        assertEquals("{}", mapper.writeValueAsString(UsageFilter.builder().build()));
    }

    @Test
    void spendTrendTagIsEncoded() {
        assertEquals("?tag=team+a%2Fb", SpendTrendParams.builder().tag("team a/b").build().toQueryString());
        assertEquals("", SpendTrendParams.builder().build().toQueryString());
    }
}
