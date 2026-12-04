package com.meshapi.sdk.types.usage;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpendTrendParamsTest {

    @Test
    void emptyByDefault() {
        assertEquals("", SpendTrendParams.builder().build().toQueryString());
    }

    @Test
    void repeatsTagParameter() {
        SpendTrendParams p = SpendTrendParams.builder()
                .tag("team", "search")
                .tag("env", "prod")
                .build();
        assertEquals(List.of("team=search", "env=prod"), p.getTags());
        assertEquals("tag=team%3Dsearch&tag=env%3Dprod", p.toQueryString());
    }

    @Test
    void encodesSpecialCharacters() {
        SpendTrendParams p = SpendTrendParams.builder().tag("name", "a b&c").build();
        assertEquals("tag=name%3Da+b%26c", p.toQueryString());
    }

    @Test
    void rejectsEmptyKey() {
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("", "v"));
    }
}
