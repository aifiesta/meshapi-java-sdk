package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesParamReasonAndAcceptedValues() throws Exception {
        String json = "{\"message\":\"Unsupported ratio\",\"type\":\"invalid_request_error\","
                + "\"code\":\"invalid_parameter\",\"param\":\"ratio\","
                + "\"param_reason\":\"unsupported_value\","
                + "\"accepted_values\":[\"16:9\",\"9:16\",\"1:1\"]}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("ratio", detail.param);
        assertEquals("unsupported_value", detail.paramReason);
        assertEquals("unsupported_value", detail.getParamReason());
        assertTrue(detail.hasAcceptedValues());
        assertEquals(List.of("16:9", "9:16", "1:1"), detail.getAcceptedValues());
    }

    @Test
    void keepsJsonTypesOfAcceptedValues() throws Exception {
        String json = "{\"param\":\"generate_audio\",\"accepted_values\":[true,false]}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals(List.of(Boolean.TRUE, Boolean.FALSE), detail.getAcceptedValues());
    }

    @Test
    void newFieldsAreOptional() throws Exception {
        String json = "{\"message\":\"Bad request\",\"type\":\"invalid_request_error\"}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertNull(detail.paramReason);
        assertNull(detail.acceptedValues);
        assertFalse(detail.hasAcceptedValues());
        assertTrue(detail.getAcceptedValues().isEmpty());
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"message\":\"x\",\"something_new\":42}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("x", detail.message);
    }
}
