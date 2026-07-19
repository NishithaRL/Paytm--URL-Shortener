package com.paytm.urlshortener.service;

import com.paytm.urlshortener.entity.UrlMapping;
import com.paytm.urlshortener.exception.UrlNotFoundException;
import com.paytm.urlshortener.repository.UrlMappingRepository;
import com.paytm.urlshortener.util.ShortCodeGenerator;
import org.springframework.stereotype.Service;

import java.net.URL;
import java.util.Optional;

@Service
public class UrlShortenerService {

    private final UrlMappingRepository repository;

    public UrlShortenerService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    public String shortenUrl(String originalUrl) {

        // Validate empty URL
        if (originalUrl == null || originalUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("URL cannot be empty");
        }

        // Validate URL format
        try {
            new URL(originalUrl).toURI();
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid URL");
        }

        // Check if URL already exists
        Optional<UrlMapping> existing = repository.findByOriginalUrl(originalUrl);

        if (existing.isPresent()) {
            return existing.get().getShortCode();
        }

        // Generate unique short code
        String shortCode;

        do {
            shortCode = ShortCodeGenerator.generateShortCode();
        } while (repository.findByShortCode(shortCode).isPresent());

        // Save mapping
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        mapping.setShortCode(shortCode);

        repository.save(mapping);

        return shortCode;
    }

    public String getOriginalUrl(String shortCode) {

        Optional<UrlMapping> mapping = repository.findByShortCode(shortCode);

        if (mapping.isPresent()) {
            return mapping.get().getOriginalUrl();
        }

        throw new UrlNotFoundException("Short URL not found");
    }
}