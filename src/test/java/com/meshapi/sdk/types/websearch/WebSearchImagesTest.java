package com.meshapi.sdk.types.websearch;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WebSearchImagesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serialisesImageFlags() throws Exception {
        WebSearchRequest req = WebSearchRequest.builder()
                .query("aurora")
                .includeImages(true)
                .includeImageDescriptions(true)
                .build();
        String json = mapper.writeValueAsString(req);
        assertTrue(json.contains("\"include_images\":true"));
        assertTrue(json.contains("\"include_image_descriptions\":true"));
    }

    @Test
    void omitsUnsetImageFlags() throws Exception {
        String json = mapper.writeValueAsString(WebSearchRequest.builder().query("aurora").build());
        assertFalse(json.contains("include_images"));
        assertFalse(json.contains("include_image_descriptions"));
    }

    @Test
    void deserialisesImages() throws Exception {
        String body = "{\"results\":[],\"images\":[{\"url\":\"https://example.com/a.jpg\",\"title\":\"A\",\"description\":\"An aurora\",\"extra\":1}]}";
        WebSearchResponse resp = mapper.readValue(body, WebSearchResponse.class);
        assertEquals(1, resp.images.size());
        assertEquals("https://example.com/a.jpg", resp.images.get(0).url);
        assertEquals("A", resp.images.get(0).title);
        assertEquals("An aurora", resp.images.get(0).description);
    }

    @Test
    void imagesNullWhenNotRequestedAndEmptyWhenNoneFound() throws Exception {
        WebSearchResponse absent = mapper.readValue("{\"results\":[]}", WebSearchResponse.class);
        assertNull(absent.images);
        WebSearchResponse empty = mapper.readValue("{\"results\":[],\"images\":[]}", WebSearchResponse.class);
        assertTrue(empty.images.isEmpty());
    }
}
