package io.github.jeremybcook.client.garmin;

import java.net.URI;

import io.github.jeremybcook.client.Http;

public class Garmin {
    public static final String DEFAULT_BASE_URL = "https://personal.connectapi.garmin.com";

    private final String baseUrl;
    private final Http http;

    Garmin(String baseUrl, Http http) {
        this.baseUrl = baseUrl;
        this.http = http;
    }

    public void setToken(String token) {
        http.setAuthentication(Http.Authentication.bearer(token));
    }

    String getBaseUrl() {
        return baseUrl;
    }

    String get(String url) throws Exception {
        return http.get(url);
    }

    byte[] getBytes(String url) throws Exception {
        return http.getBytes(url);
    }

    Http.Request request(String url) {
        return http.request().url(url);
    }

    public static class Builder extends Http.OptionsBuilder<Builder, Garmin> {
        private String baseUrl = DEFAULT_BASE_URL;

        @Override
        protected Builder self() {
            return this;
        }

        public Builder baseUrl(String baseUrl) {
            if (baseUrl == null) {
                throw new IllegalArgumentException("baseUrl is required");
            }
            URI uri = URI.create(baseUrl);
            if (!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null
                    || uri.getRawQuery() != null || uri.getRawFragment() != null
                    || uri.getUserInfo() != null
                    || (uri.getPath() != null && !uri.getPath().isEmpty() && !"/".equals(uri.getPath()))) {
                throw new IllegalArgumentException("baseUrl must be an HTTPS origin");
            }
            this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
            return this;
        }

        @Override
        public Garmin build() {
            return new Garmin(baseUrl, buildHttp());
        }
    }
}
