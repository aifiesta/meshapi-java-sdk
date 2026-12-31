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

class SupportedParametersAndSourceTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void modelOutReadsSupportedParameters() throws Exception {
        ModelOut m = mapper.readValue(
                "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"tools\"],\"extra\":1}",
                ModelOut.class);
        assertEquals("openai/gpt-4o-mini", m.id);
        assertEquals(List.of("temperature", "tools"), m.supportedParameters);
    }

    @Test
    void modelOutWithoutSupportedParametersIsNull() throws Exception {
        ModelOut m = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\"}", ModelOut.class);
        assertNull(m.supportedParameters);
    }

    @Test
    void modelProviderOutReadsSupportedParameters() throws Exception {
        ModelProviderOut p = mapper.readValue(
                "{\"provider\":\"openai\",\"supported_parameters\":[\"dimensions\"]}",
                ModelProviderOut.class);
        assertEquals(List.of("dimensions"), p.supportedParameters);
    }

    @Test
    void errorDetailReadsParameterError() throws Exception {
        ErrorDetail e = mapper.readValue(
                "{\"code\":\"invalid_request\",\"message\":\"bad\",\"parameter_error\":{\"param\":\"temperature\"}}",
                ErrorDetail.class);
        assertNotNull(e.parameterError);
        assertEquals("temperature", e.parameterError.get("param").asText());
    }

    @Test
    void usageEventOutReadsSource() throws Exception {
        UsageEventOut u = mapper.readValue("{\"id\":\"e1\",\"source\":\"openai-sdk-python\"}", UsageEventOut.class);
        assertEquals("openai-sdk-python", u.source);
    }

    @Test
    void usageFilterSerialisesSourceAndOmitsNulls() throws Exception {
        String json = mapper.writeValueAsString(UsageFilter.builder().source("openai-sdk-python").build());
        assertEquals("{\"source\":\"openai-sdk-python\"}", json);
    }

    @Test
    void spendTrendParamsIncludesTagOnlyWhenSet() {
        assertEquals("team-a", SpendTrendParams.builder().tag("team-a").build().toQueryParams().get("tag"));
        assertTrue(SpendTrendParams.builder().build().toQueryParams().isEmpty());
    }
}
