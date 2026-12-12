package io.github.jeremybcook.client.garmin;

import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

import io.github.jeremybcook.client.Http;

public class Rest {
    /*-----------------------------------------------------------------------*/
    // Builder
    /*-----------------------------------------------------------------------*/

    public static class Builder<T extends Builder<T>> {
        private Garmin connection;

        protected T self() {
            @SuppressWarnings("unchecked")
            T self = (T) this;
            return self;
        }

        public T connection(Garmin connection) {
            if (connection == null) {
                throw new IllegalArgumentException("connection is required");
            }
            this.connection = connection;
            return self();
        }

        private Garmin requireConnection() {
            if (connection == null) {
                throw new IllegalStateException("connection is required");
            }
            return connection;
        }

        protected String path(String name, Object value) {
            if (value == null || value.toString().isBlank()) {
                throw new IllegalArgumentException(name + " is required");
            }
            return encode(value.toString());
        }

        protected void addQuery(List<String> query, String name, Object value) {
            if (value instanceof Iterable<?>) {
                for (Object item : (Iterable<?>) value) {
                    if (item == null) {
                        throw new IllegalArgumentException(name + " cannot contain null");
                    }
                    query.add(encode(name) + "=" + encode(item.toString()));
                }
            } else if (value != null) {
                query.add(encode(name) + "=" + encode(value.toString()));
            }
        }

        protected String url(String path, List<String> query) {
            String result = requireConnection().getBaseUrl() + path;
            if (!query.isEmpty()) {
                result += "?" + String.join("&", query);
            }
            return result;
        }

        protected <R> R getJson(String url, Type type) throws Exception {
            String json = requireConnection().get(url);
            if (json == null) {
                throw new IllegalStateException("transport returned null");
            }
            R result = new Gson().fromJson(json, type);
            if (result == null) {
                throw new IllegalStateException("Garmin returned an empty JSON response");
            }
            return result;
        }

        protected byte[] getBytes(String url) throws Exception {
            return requireConnection().getBytes(url);
        }

        protected String post(String url, Map<String, String> headers) throws Exception {
            Http.Request request = requireConnection().request(url);
            Http.HeaderBuilder<Http.Request> headerBuilder = request.headers();
            headers.forEach(headerBuilder::header);
            return headerBuilder.done().post().getBody();
        }

        private static String encode(String value) {
            return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
        }
    }
}
