package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesParamReasonAndAcceptedValues() throws Exception {
        String json = "{\"message\":\"Unsupported aspect ratio\","
                + "\"type\":\"invalid_request_error\","
                + "\"code\":\"invalid_parameter\","
                + "\"param\":\"aspect_ratio\","
                + "\"param_reason\":\"not_supported\","
                + "\"accepted_values\":[\"16:9\",\"9:16\"]}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("aspect_ratio", detail.param);
        assertEquals("not_supported", detail.paramReason);
        assertEquals(List.of("16:9", "9:16"), detail.acceptedValues);
    }

    @Test
    void acceptedValuesKeepsNonStringElements() throws Exception {
        String json = "{\"param\":\"generate_audio\",\"accepted_values\":[true,false]}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals(List.of(true, false), detail.acceptedValues);
    }

    @Test
    void newFieldsAreNullWhenAbsent() throws Exception {
        String json = "{\"message\":\"Invalid or missing API key.\",\"code\":\"unauthorized\"}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("unauthorized", detail.code);
        assertNull(detail.param);
        assertNull(detail.paramReason);
        assertNull(detail.acceptedValues);
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"message\":\"x\",\"some_future_field\":1}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("x", detail.message);
    }
}
