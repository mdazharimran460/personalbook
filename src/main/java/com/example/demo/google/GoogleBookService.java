package com.example.demo.google;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class GoogleBookService {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    public GoogleBookService(@Value("${google.books.base-url:https://www.googleapis.com/books/v1}") String baseUrl) {
        this.baseUrl = baseUrl;
        this.restTemplate = new RestTemplate();
    }

    public GoogleBook searchBooks(String query, Integer maxResults, Integer startIndex) {
        String url = String.format("%s/volumes?q=%s&maxResults=%d&startIndex=%d",
                baseUrl, query, maxResults != null ? maxResults : 10, startIndex != null ? startIndex : 0);
        return restTemplate.getForObject(url, GoogleBook.class);
    }

    public GoogleBook.Item getVolumeById(String googleId) {
        try {
            String url = String.format("%s/volumes/%s", baseUrl, googleId);
            VolumeResponse response = restTemplate.getForObject(url, VolumeResponse.class);
            if (response == null || response.id() == null || response.volumeInfo() == null) {
                return null;
            }
            return new GoogleBook.Item(
                    response.id(),
                    response.selfLink(),
                    response.volumeInfo(),
                    response.searchInfo()
            );
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public static record VolumeResponse(
            String id,
            String selfLink,
            GoogleBook.VolumeInfo volumeInfo,
            GoogleBook.SearchInfo searchInfo
    ) {}
}