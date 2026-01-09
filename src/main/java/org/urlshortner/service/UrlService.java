package org.urlshortner.service;

public interface UrlService {

    String shortnerUrl(String longUrl);
    String getOriginalUrl(String shortCode);
}
