package com.meshapi.sdk.types.usage;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SpendTrendParamsTest {

    @Test
    void rendersRepeatedTagParameters() {
        SpendTrendParams p = SpendTrendParams.builder()
                .tag("team", "search")
                .tag("env", "prod")
                .build();
        assertEquals(List.of("team=search", "env=prod"), p.tags());
        assertEquals("tag=team%3Dsearch&tag=env%3Dprod", p.toQueryString());
    }

    @Test
    void tagsFromMapKeepOrder() {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("a", "1");
        m.put("b", "x y");
        SpendTrendParams p = SpendTrendParams.builder().tags(m).build();
        assertEquals("tag=a%3D1&tag=b%3Dx+y", p.toQueryString());
    }

    @Test
    void emptyWhenNoTags() {
        assertEquals("", SpendTrendParams.builder().build().toQueryString());
    }

    @Test
    void rejectsInvalidKey() {
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("", "v"));
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("a=b", "v"));
        assertThrows(NullPointerException.class, () -> SpendTrendParams.builder().tag("a", null));
    }
}
