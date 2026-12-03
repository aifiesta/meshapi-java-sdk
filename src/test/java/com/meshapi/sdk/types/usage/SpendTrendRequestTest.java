package com.meshapi.sdk.types.usage;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpendTrendRequestTest {

    @Test
    void repeatedTagsAreEncoded() {
        SpendTrendRequest req = SpendTrendRequest.builder()
                .tag("team", "search")
                .tag("env", "prod")
                .build();
        assertEquals(List.of("team=search", "env=prod"), req.getTags());
        assertEquals("tag=team%3Dsearch&tag=env%3Dprod", req.toQueryString());
    }

    @Test
    void noTagsGivesEmptyQuery() {
        assertEquals("", SpendTrendRequest.builder().build().toQueryString());
    }

    @Test
    void emptyKeyIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> SpendTrendRequest.builder().tag("", "x"));
        assertThrows(NullPointerException.class,
                () -> SpendTrendRequest.builder().tag("k", null));
    }
}
