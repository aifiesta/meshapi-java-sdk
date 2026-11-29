package com.meshapi.sdk.types.websearch;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Response body for {@code POST /v1/web/search}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebSearchResponse {

    /**
     * Images found for the query. {@code null} when images were not requested,
     * empty when none were found.
     */
    public List<WebSearchImage> images;
}
