package com.meshapi.sdk.types.websearch;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An image returned by {@code POST /v1/web/search} when
 * {@code include_images} is {@code true}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebSearchImage {

    /** Image URL. */
    @JsonProperty("url")
    public String url;

    /** Image title, if any. */
    @JsonProperty("title")
    public String title;

    /** Image description; present when {@code include_image_descriptions} is {@code true}. */
    @JsonProperty("description")
    public String description;
}
