package com.meshapi.sdk.types.usage;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpendTrendParamsTest {

    @Test
    void encodesRepeatedTags() {
        SpendTrendParams params = SpendTrendParams.builder()
                .tag("team", "search")
                .tag("env", "prod")
                .build();
        assertEquals(List.of("team=search", "env=prod"), params.getTags());
        assertEquals("tag=team%3Dsearch&tag=env%3Dprod", params.toQueryString());
    }

    @Test
    void emptyWhenNoTags() {
        assertEquals("", SpendTrendParams.builder().build().toQueryString());
    }

    @Test
    void rejectsInvalidKey() {
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("", "x"));
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("a=b", "x"));
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("a", null));
    }
}
