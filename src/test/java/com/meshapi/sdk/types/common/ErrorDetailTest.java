package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesParamReasonAndAcceptedValues() throws Exception {
        String json = "{\"message\":\"Unsupported ratio\",\"type\":\"invalid_request_error\","
                + "\"code\":\"invalid_parameter\",\"param\":\"ratio\","
                + "\"param_reason\":\"not_in_accepted_values\","
                + "\"accepted_values\":[\"16:9\",\"9:16\",\"1:1\"]}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("ratio", detail.getParam());
        assertEquals("not_in_accepted_values", detail.getParamReason());
        assertEquals(List.of("16:9", "9:16", "1:1"), detail.getAcceptedValues());
    }

    @Test
    void acceptedValuesMayHoldNonStringValues() throws Exception {
        String json = "{\"param\":\"generate_audio\",\"accepted_values\":[true,false]}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals(List.of(true, false), detail.getAcceptedValues());
    }

    @Test
    void newFieldsAreNullWhenAbsent() throws Exception {
        String json = "{\"message\":\"Bad request\",\"some_future_field\":1}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("Bad request", detail.getMessage());
        assertNull(detail.getParamReason());
        assertNull(detail.getAcceptedValues());
    }
}
