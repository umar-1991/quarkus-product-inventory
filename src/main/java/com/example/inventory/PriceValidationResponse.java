package com.example.inventory;

public class PriceValidationResponse {
    public boolean valid;
    public String reason;
    public Double recommendedPrice;

    public PriceValidationResponse() {}
    public PriceValidationResponse(boolean valid, String reason, Double recommendedPrice) {
        this.valid = valid;
        this.reason = reason;
        this.recommendedPrice = recommendedPrice;
    }
}
