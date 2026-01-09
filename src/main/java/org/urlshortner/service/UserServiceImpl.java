package org.urlshortner.service;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.urlshortner.entity.UrlMapping;
import org.urlshortner.repository.UrlRepository;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UrlService{

    private final UrlRepository urlRepository;
    private static final String BASE62
            = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    @Override
    public String shortnerUrl(String longUrl) {
        return urlRepository.findByOriginalUrl(longUrl)
                .map(UrlMapping::getShortCode)
                .orElseGet(()-> createAndSave(longUrl) );
    }

    private String createAndSave(String longUrl) {
        try {
            String shortCode = generateShortCode();

            UrlMapping mapping = UrlMapping.builder()
                    .originalUrl(longUrl)
                    .shortCode(shortCode)
                    .build();

            urlRepository.save(mapping);
            return shortCode;

        } catch (DataIntegrityViolationException e) {
            return createAndSave(longUrl); // retry on collision
        }
    }

    @Override
    public String getOriginalUrl(String shortCode){
            return urlRepository.findByShortCode(shortCode)
                    .map(UrlMapping::getOriginalUrl)
                    .orElseThrow(() -> new RuntimeException("Url Not found"));
        }


    private String generateShortCode() {
        long num = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(BASE62.charAt( (int) (num % 62)));
            num /= 62;
        }
        return sb.toString();
    }
    }
