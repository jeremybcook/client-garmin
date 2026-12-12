package io.github.jeremybcook.client.garmin.personalapitokenservice;

import java.util.Collections;
import java.util.Map;

import io.github.jeremybcook.client.garmin.Rest;

public class AccessToken {
    public static class Post extends Rest.Builder<Post> {
        private String apiKey;

        public Post apikey(String apiKey) {
            if (apiKey == null || apiKey.isBlank() || apiKey.chars().anyMatch(Character::isWhitespace)) {
                throw new IllegalArgumentException("An API key without whitespace is required");
            }
            this.apiKey = apiKey;
            return this;
        }

        public String getUrl() {
            return url("/personalapitoken-service/personal-api/personal-api-key/token", Collections.emptyList());
        }

        public String post() throws Exception {
            if (apiKey == null) {
                throw new IllegalStateException("apikey is required");
            }
            String token = post(getUrl(), Map.of("Authorization", "ApiKey " + apiKey)).trim();
            if (token.isEmpty() || token.chars().anyMatch(Character::isWhitespace)) {
                throw new IllegalStateException("Garmin returned an invalid access token");
            }
            return token;
        }
    }
}
