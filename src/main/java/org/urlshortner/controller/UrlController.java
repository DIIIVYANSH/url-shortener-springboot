package org.urlshortner.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.urlshortner.dto.UrlRequest;
import org.urlshortner.dto.UrlResponse;
import org.urlshortner.service.UrlService;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @PostMapping("/shorten")
    public UrlResponse shortenUrl(@RequestBody UrlRequest urlRequest) {
        String code= urlService.shortnerUrl(urlRequest.getLongUrl());
        return new UrlResponse(code);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirectUrl(@PathVariable String code) {
        String originalUrl = urlService.getOriginalUrl(code);
        HttpHeaders headers  = new HttpHeaders();
        headers.setLocation(URI.create(originalUrl));
        return ResponseEntity.status(302).headers(headers).build();
    }
}
