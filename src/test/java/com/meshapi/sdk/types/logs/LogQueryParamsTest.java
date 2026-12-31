package com.meshapi.sdk.types.logs;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LogQueryParamsTest {

    @Test
    void emptyBuilderSendsNoParameters() {
        assertTrue(LogQueryParams.builder().build().toQueryMap().isEmpty());
    }

    @Test
    void setFieldsAreSentInStableOrder() {
        Map<String, String> m = LogQueryParams.builder()
            .step("60s")
            .query("{service=\"usage\"}")
            .limit(25)
            .since("1h")
            .direction("backward")
            .build()
            .toQueryMap();
        assertEquals(List.of("query", "since", "limit", "direction", "step"), List.copyOf(m.keySet()));
        assertEquals("25", m.get("limit"));
        assertEquals("{service=\"usage\"}", m.get("query"));
    }

    @Test
    void rejectsNonPositiveLimit() {
        assertThrows(IllegalArgumentException.class, () -> LogQueryParams.builder().limit(0));
    }

    @Test
    void queryMapIsUnmodifiable() {
        Map<String, String> m = LogQueryParams.builder().query("x").build().toQueryMap();
        assertThrows(UnsupportedOperationException.class, () -> m.put("a", "b"));
    }
}
