package com.meshapi.sdk.types.usage;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SpendTrendParamsTest {

    @Test
    void emptyParamsGiveEmptyQuery() {
        assertEquals("", SpendTrendParams.builder().build().toQueryString());
    }

    @Test
    void tagsAreRepeatedAndEncoded() {
        SpendTrendParams params = SpendTrendParams.builder()
                .tag("team", "search")
                .tag("env", "prod eu")
                .build();
        assertEquals("tag=team%3Dsearch&tag=env%3Dprod%20eu", params.toQueryString());
    }

    @Test
    void tagsFromMapKeepOrder() {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("a", "1");
        map.put("b", "2");
        SpendTrendParams params = SpendTrendParams.builder().tags(map).build();
        assertEquals(map, params.getTags());
        assertEquals("tag=a%3D1&tag=b%3D2", params.toQueryString());
    }

    @Test
    void invalidKeyIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("", "v"));
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag("a=b", "v"));
        assertThrows(NullPointerException.class, () -> SpendTrendParams.builder().tag("a", null));
    }
}
