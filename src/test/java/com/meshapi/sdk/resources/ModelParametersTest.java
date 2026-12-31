package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.models.ModelParameter;
import com.meshapi.sdk.types.models.ModelParameters;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void parametersPathKeepsSlashLiteral() {
        assertEquals("/v1/models/openai/gpt-4o-mini/parameters",
                ModelsResource.parametersPath("openai/gpt-4o-mini"));
    }

    @Test
    void parametersPathEncodesReservedCharacters() {
        assertEquals("/v1/models/a%20b%3Fc/parameters", ModelsResource.parametersPath("a b?c"));
    }

    @Test
    void parametersPathRejectsEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(null));
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(""));
    }

    @Test
    void deserializesParametersAndIgnoresUnknownFields() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":false,\"extra\":1,"
                + "\"parameters\":["
                + "{\"name\":\"temperature\",\"description\":\"Sampling temperature\","
                + "\"schema\":{\"type\":\"number\"},\"defaults\":{\"chat\":1.0},"
                + "\"support\":\"all\",\"providers\":[\"openai\"],\"future\":true},"
                + "{\"name\":\"seed\",\"support\":\"unknown\",\"providers\":[]}"
                + "]}";

        ModelParameters result = MAPPER.readValue(json, ModelParameters.class);

        assertEquals("openai/gpt-4o-mini", result.modelId);
        assertFalse(result.published);
        assertEquals(2, result.parameters.size());

        ModelParameter temperature = result.parameters.get(0);
        assertEquals("temperature", temperature.name);
        assertNotNull(temperature.schema);
        assertEquals("number", temperature.schema.get("type").asText());
        assertEquals(1.0, ((Number) temperature.defaults.get("chat")).doubleValue());
        assertTrue(temperature.isSupportedEverywhere());

        ModelParameter seed = result.parameters.get(1);
        assertEquals(ModelParameter.SUPPORT_UNKNOWN, seed.support);
        assertTrue(seed.providers.isEmpty());
        assertFalse(seed.isSupportedEverywhere());
    }
}
