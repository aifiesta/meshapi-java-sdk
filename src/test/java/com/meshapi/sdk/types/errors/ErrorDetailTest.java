package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserialisesAcceptedValuesAndParamReason() throws Exception {
        String json = "{\"accepted_values\":[\"1K\",\"2K\"],\"param_reason\":\"unsupported value\"}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals(List.of("1K", "2K"), detail.getAcceptedValues());
        assertEquals("unsupported value", detail.getParamReason());
    }

    @Test
    void missingFieldsAreNull() throws Exception {
        ErrorDetail detail = mapper.readValue("{}", ErrorDetail.class);

        assertNull(detail.getAcceptedValues());
        assertNull(detail.getParamReason());
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"param_reason\":\"too large\",\"some_future_field\":true}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("too large", detail.getParamReason());
    }
}
