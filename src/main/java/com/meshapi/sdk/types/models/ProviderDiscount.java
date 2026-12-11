package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Optional {@code pricing.provider_discount} on a model listing: a discount that applies when
 * the request is served by the named provider (the default provider for this caller).
 *
 * <p>It does not change {@code discount_pct}, {@code discounted}, or the listed rates.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProviderDiscount {

    /** Provider slug (e.g. {@code "bedrock"}). */
    @JsonProperty("provider")
    public String provider;

    /** Discount percentage as a decimal string (e.g. {@code "10.00"}). */
    @JsonProperty("discount_pct")
    public String discountPct;
}
