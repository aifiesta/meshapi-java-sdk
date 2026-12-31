package com.meshapi.sdk.types;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.errors.ErrorDetail;
import com.meshapi.sdk.types.models.ModelOut;
import com.meshapi.sdk.types.usage.SpendTrendParams;
import com.meshapi.sdk.types.usage.UsageEventOut;
import com.meshapi.sdk.types.usage.UsageFilter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParameterFieldsSerializationTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void errorDetailReadsParameterError() throws Exception {
        ErrorDetail d = mapper.readValue("{\"code\":\"invalid_request\",\"parameter_error\":{\"param\":\"temperature\"}}", ErrorDetail.class);
        assertNotNull(d.getParameterError());
        assertEquals("temperature", d.getParameterError().get("param").asText());
    }

    @Test
    void errorDetailWithoutParameterErrorIsNull() throws Exception {
        ErrorDetail d = mapper.readValue("{\"code\":\"x\"}", ErrorDetail.class);
        assertNull(d.getParameterError());
    }

    @Test
    void modelReadsSupportedParameters() throws Exception {
        ModelOut m = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"top_p\"],\"providers\":[{\"provider\":\"openai\",\"supported_parameters\":[\"temperature\"]}]}", ModelOut.class);
        assertEquals(List.of("temperature", "top_p"), m.getSupportedParameters());
        assertEquals(List.of("temperature"), m.providers.get(0).getSupportedParameters());
    }

    @Test
    void usageEventReadsNewFields() throws Exception {
        UsageEventOut e = mapper.readValue("{\"id\":\"e1\",\"error_param\":\"top_p\",\"error_param_reason\":\"value_not_supported\",\"source\":\"openai-sdk-python\",\"extra\":1}", UsageEventOut.class);
        assertEquals("top_p", e.getErrorParam());
        assertEquals("value_not_supported", e.getErrorParamReason());
        assertEquals("openai-sdk-python", e.getSource());
    }

    @Test
    void usageFilterSerializesSourceAndOmitsNull() throws Exception {
        assertEquals("{\"source\":\"sdk\"}", mapper.writeValueAsString(UsageFilter.builder().source("sdk").build()));
        assertEquals("{}", mapper.writeValueAsString(UsageFilter.builder().build()));
    }

    @Test
    void spendTrendParamsIncludesTag() {
        assertEquals("prod", SpendTrendParams.builder().tag("prod").build().toQueryParams().get("tag"));
        assertTrue(SpendTrendParams.builder().build().toQueryParams().isEmpty());
    }
}
