package com.meshapi.sdk.types;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.common.ErrorDetail;
import com.meshapi.sdk.types.models.ModelOut;
import com.meshapi.sdk.types.models.ModelProviderOut;
import com.meshapi.sdk.types.usage.SpendTrendParams;
import com.meshapi.sdk.types.usage.UsageEventOut;
import com.meshapi.sdk.types.usage.UsageFilter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpecV1_0_457Test {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void errorDetailReadsParameterError() throws Exception {
        ErrorDetail d = mapper.readValue("{\"parameter_error\":{\"param\":\"temperature\"},\"extra\":1}", ErrorDetail.class);
        assertTrue(d.hasParameterError());
        assertEquals("temperature", d.parameterError.get("param").asText());
    }

    @Test
    void errorDetailWithoutParameterError() throws Exception {
        ErrorDetail d = mapper.readValue("{\"parameter_error\":null}", ErrorDetail.class);
        assertFalse(d.hasParameterError());
    }

    @Test
    void modelOutReadsSupportedParameters() throws Exception {
        ModelOut m = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"tools\"],\"providers\":[{\"provider\":\"openai\",\"supported_parameters\":[\"temperature\"]}]}", ModelOut.class);
        assertEquals(List.of("temperature", "tools"), m.supportedParameters);
        assertTrue(m.supportsParameter("tools"));
        assertFalse(m.supportsParameter("seed"));
        ModelProviderOut p = m.providers.get(0);
        assertTrue(p.supportsParameter("temperature"));
        assertFalse(p.supportsParameter("tools"));
    }

    @Test
    void supportedParametersAbsentIsNull() throws Exception {
        ModelProviderOut p = mapper.readValue("{\"provider\":\"openai\"}", ModelProviderOut.class);
        assertNull(p.supportedParameters);
        assertFalse(p.supportsParameter("temperature"));
    }

    @Test
    void usageEventReadsSource() throws Exception {
        UsageEventOut e = mapper.readValue("{\"id\":\"u1\",\"source\":\"unknown\"}", UsageEventOut.class);
        assertEquals("unknown", e.source);
    }

    @Test
    void usageFilterSerializesSource() throws Exception {
        String json = mapper.writeValueAsString(UsageFilter.builder().source("sdk").build());
        assertEquals("{\"source\":\"sdk\"}", json);
    }

    @Test
    void usageFilterOmitsNullSource() throws Exception {
        String json = mapper.writeValueAsString(UsageFilter.builder().build());
        assertEquals("{}", json);
    }

    @Test
    void spendTrendParamsIncludesTag() {
        SpendTrendParams p = SpendTrendParams.builder().tag("prod").build();
        assertEquals("prod", p.toQueryParams().get("tag"));
        assertTrue(SpendTrendParams.builder().build().toQueryParams().isEmpty());
    }
}
