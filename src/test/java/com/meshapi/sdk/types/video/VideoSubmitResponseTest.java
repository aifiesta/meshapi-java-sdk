package com.meshapi.sdk.types.video;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VideoSubmitResponseTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesAdjustedParameters() throws Exception {
        String json = "{\"adjusted_parameters\":[{\"name\":\"resolution\",\"requested\":\"360p\",\"served\":\"720p\"}]}";

        VideoSubmitResponse response = mapper.readValue(json, VideoSubmitResponse.class);

        assertTrue(response.hasAdjustedParameters());
        assertEquals(1, response.adjustedParameters.size());
        AdjustedParameter p = response.adjustedParameters.get(0);
        assertEquals("resolution", p.name);
        assertEquals("360p", p.requested);
        assertEquals("720p", p.served);
    }

    @Test
    void missingAdjustedParametersIsNull() throws Exception {
        VideoSubmitResponse response = mapper.readValue("{}", VideoSubmitResponse.class);

        assertNull(response.adjustedParameters);
        assertFalse(response.hasAdjustedParameters());
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"unknown\":1,\"adjusted_parameters\":[{\"name\":\"resolution\",\"requested\":\"360p\",\"served\":\"720p\",\"extra\":true}]}";

        VideoSubmitResponse response = mapper.readValue(json, VideoSubmitResponse.class);

        assertEquals("720p", response.adjustedParameters.get(0).served);
    }
}
