package com.meshapi.sdk.types.usage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpendTrendParamsTest {

    @Test
    void emptyParamsBuildEmptyQuery() {
        assertEquals("", SpendTrendParams.builder().build().toQueryString());
    }

    @Test
    void eachTagIsARepeatedTagParameter() {
        SpendTrendParams params = SpendTrendParams.builder()
                .tag("team", "search")
                .tag("env", "prod")
                .build();
        assertEquals("tag=team%3Dsearch&tag=env%3Dprod", params.toQueryString());
        assertEquals(2, params.tags().size());
    }

    @Test
    void valuesAreUrlEncoded() {
        SpendTrendParams params = SpendTrendParams.builder().tag("owner", "a b&c").build();
        assertEquals("tag=owner%3Da+b%26c", params.toQueryString());
    }

    @Test
    void blankKeyIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> SpendTrendParams.builder().tag(" ", "x"));
        assertThrows(NullPointerException.class, () -> SpendTrendParams.builder().tag("k", null));
    }
}
