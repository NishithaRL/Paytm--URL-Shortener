package com.paytm.urlshortener.controller;

import com.paytm.urlshortener.dto.ShortenRequest;
import com.paytm.urlshortener.dto.ShortenResponse;
import com.paytm.urlshortener.service.UrlShortenerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/")
public class UrlShortenerController {

    private final UrlShortenerService service;

    public UrlShortenerController(UrlShortenerService service) {
        this.service = service;
    }

    @PostMapping("/shorten")
    public ShortenResponse shortenUrl(@Valid @RequestBody ShortenRequest request) {

        String shortCode = service.shortenUrl(request.getUrl());

        return new ShortenResponse(shortCode);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {

        String originalUrl = service.getOriginalUrl(code);

        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY)
                .location(URI.create(originalUrl))
                .build();
    }
}