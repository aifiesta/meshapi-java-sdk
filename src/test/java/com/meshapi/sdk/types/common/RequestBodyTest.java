package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RequestBodyTest {

    @Test
    void serialisesFieldsAndSkipsNulls() throws Exception {
        RequestBody body = RequestBody.builder()
                .field("scope", "org")
                .field("dropped", "x")
                .field("dropped", null)
                .build();
        assertEquals("{\"scope\":\"org\"}", new ObjectMapper().writeValueAsString(body));
    }
}
