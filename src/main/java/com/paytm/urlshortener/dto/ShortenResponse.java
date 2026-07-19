package com.paytm.urlshortener.dto;

public class ShortenResponse {

    private String shortCode;

    public ShortenResponse(String shortCode) {
        this.shortCode = shortCode;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }
}