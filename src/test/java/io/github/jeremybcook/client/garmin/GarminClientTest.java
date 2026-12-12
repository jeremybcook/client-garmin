package io.github.jeremybcook.client.garmin;

import static org.junit.Assert.*;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.HttpClientBuilder;

import com.sun.net.httpserver.HttpServer;

import io.github.jeremybcook.client.Auth;
import io.github.jeremybcook.client.Http;
import io.github.jeremybcook.client.garmin.activitylistservice.Activities;
import io.github.jeremybcook.client.garmin.activityservice.Activity;
import io.github.jeremybcook.client.garmin.activityservice.ActivityTypes;
import io.github.jeremybcook.client.garmin.downloadservice.ActivityFile;
import io.github.jeremybcook.client.garmin.hrvservice.Hrv;
import io.github.jeremybcook.client.garmin.model.ActivitySummaryDTO;
import io.github.jeremybcook.client.garmin.model.SimpleActivityTypeDTO;
import io.github.jeremybcook.client.garmin.userprofileservice.UserSettings;
import io.github.jeremybcook.client.garmin.weightservice.WeightAll;
import io.github.jeremybcook.client.garmin.weightservice.WeightRange;

public class GarminClientTest {
    private HttpServer server;
    private Garmin connection;
    private final AtomicReference<String> authorization = new AtomicReference<>();
    private final AtomicReference<String> customHeader = new AtomicReference<>();
    private final AtomicReference<String> userAgent = new AtomicReference<>();
    private final AtomicReference<String> contentType = new AtomicReference<>();

    @Before
    public void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
            customHeader.set(exchange.getRequestHeaders().getFirst("X-Example"));
            userAgent.set(exchange.getRequestHeaders().getFirst("User-Agent"));
            contentType.set(exchange.getRequestHeaders().getFirst("Content-Type"));
            String path = exchange.getRequestURI().getPath();
            byte[] body;
            if (path.equals("/activity-service/activity/42")) {
                body = "{\"activityId\":42,\"activityTypeDTO\":{\"typeKey\":\"running\"}}".getBytes(StandardCharsets.UTF_8);
            } else if (path.equals("/activity-service/activity/activityTypes/simple")) {
                body = "[{\"key\":\"running\",\"parent\":\"fitness\"}]".getBytes(StandardCharsets.UTF_8);
            } else if (path.equals("/weight-service/weight/all/2024-02-01/2024-02-29")) {
                body = "[{\"calendarDate\":\"2024-02-10\",\"weight\":75000}]".getBytes(StandardCharsets.UTF_8);
            } else if (path.equals("/weight-service/weight/all/2024-01-01/2024-01-31")) {
                body = "[]".getBytes(StandardCharsets.UTF_8);
            } else if (path.equals("/weight-service/weight/all/2016-01-01/2026-01-01")) {
                byte[] error = "{\"message\":\"example weight error\"}".getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(400, error.length);
                exchange.getResponseBody().write(error);
                exchange.close();
                return;
            } else if (path.equals("/download-service/files/activity/9")) {
                body = new byte[] { 0, (byte) 0xff, 10 };
            } else {
                byte[] error = "{\"message\":\"example server error\"}".getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(401, error.length);
                exchange.getResponseBody().write(error);
                exchange.close();
                return;
            }
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        String baseUrl = "http://127.0.0.1:" + server.getAddress().getPort();
        Http http = new Http.Builder()
            .authentication((builder, request) -> request.setHeader("Authorization", "Test connection"))
            .build();
        connection = new Garmin(baseUrl, http);
    }

    @After
    public void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    public void buildsEncodedQueryWithRepeatedParametersAndNoAccumulation() {
        Garmin garmin = new Garmin.Builder().auth(Auth.NONE).done().build();
        Activities.Get request = new Activities.Get()
            .connection(garmin)
            .search("run & walk")
            .excludeChildren(false)
            .excludedActivitySubType(Arrays.asList("trail running", "road&cycling"))
            .requiredField(Arrays.asList("distance", "duration"));
        String expected = Garmin.DEFAULT_BASE_URL + "/activitylist-service/activities/search/activities"
            + "?excludeChildren=false&search=run%20%26%20walk"
            + "&excludedActivitySubType=trail%20running&excludedActivitySubType=road%26cycling"
            + "&requiredField=distance&requiredField=duration";
        assertEquals(expected, request.getUrl());
        assertEquals(expected, request.getUrl());
    }

    @Test
    public void validatesPathAndConnection() throws Exception {
        Garmin garmin = new Garmin.Builder().build();
        assertEquals(Garmin.DEFAULT_BASE_URL + "/hrv-service/hrv/2026-01-01%2Fother",
            new Hrv.Get().connection(garmin).calendarDate("2026-01-01/other").getUrl());
        try {
            new Hrv.Get().connection(garmin).getUrl();
            fail("Missing path parameter should fail");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("calendarDate"));
        }

        try {
            new ActivityTypes.Get().get();
            fail("Missing connection should fail");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("connection"));
        }
    }

    @Test
    public void requestsAllWeightMetricsForRange() {
        Garmin garmin = new Garmin.Builder().build();
        assertEquals(Garmin.DEFAULT_BASE_URL + "/weight-service/weight/range/2024-01-01/2024-01-30?includeAll=true",
            new WeightRange.Get().connection(garmin).startDate("2024-01-01")
                .endDate("2024-01-30").includeAll(true).getUrl());
    }

    @Test
    public void usesSameConnectionForJsonWeightAndBinaryResponses() throws Exception {
        ActivitySummaryDTO activity = new Activity.Get().connection(connection).activityId(42L).get();
        assertEquals(Long.valueOf(42), activity.getActivityId());
        assertEquals("running", activity.getActivityTypeDTO().getTypeKey());
        assertEquals("Test connection", authorization.get());

        List<SimpleActivityTypeDTO> types = new ActivityTypes.Get().connection(connection).get();
        assertEquals("running", types.get(0).getKey());
        assertEquals("fitness", types.get(0).getParent());

        WeightAll weights = new WeightAll.Get().connection(connection)
            .startDate("2024-02-01").endDate("2024-02-29").get();
        assertEquals(1, weights.getWeightCount());
        assertEquals("2024-02-10", weights.getWeight(0).getCalendarDate());
        assertEquals(Double.valueOf(75000), weights.getWeight(0).getWeight());
        assertEquals(weights.getWeight(0), weights.getWeights().get(0));
        try {
            weights.getWeights().clear();
            fail("Results should not be mutable");
        } catch (UnsupportedOperationException expected) {
            assertEquals(1, weights.getWeightCount());
        }
        WeightAll empty = new WeightAll.Get().connection(connection)
            .startDate("2024-01-01").endDate("2024-01-31").get();
        assertEquals(0, empty.getWeightCount());
        assertTrue(empty.getWeights().isEmpty());

        byte[] bytes = new ActivityFile.Get().connection(connection).activityId(9L).get();
        assertArrayEquals(new byte[] { 0, (byte) 0xff, 10 }, bytes);
        assertEquals("Test connection", authorization.get());
    }

    @Test
    public void propagatesHttpErrors() throws Exception {
        try {
            new UserSettings.Get().connection(connection).get();
            fail("HTTP error should propagate");
        } catch (Http.ResponseException expected) {
            assertTrue(expected.getMessage().contains("401"));
            assertEquals("{\"message\":\"example server error\"}", expected.getResponse().getBody());
        }
        try {
            new WeightAll.Get().connection(connection)
                .startDate("2016-01-01").endDate("2026-01-01").get();
            fail("Weight errors should propagate");
        } catch (Http.ResponseException expected) {
            assertEquals(400, expected.getResponse().getStatusCode());
            assertTrue(expected.getMessage().contains("example weight error"));
        }
    }

    @Test
    public void supportsChinaServerAndRejectsUnsafeBaseUrls() {
        Garmin garmin = new Garmin.Builder().baseUrl("https://personal.connectapi.garmin.cn/").build();
        assertEquals("https://personal.connectapi.garmin.cn/userprofile-service/userprofile/settings",
            new UserSettings.Get().connection(garmin).getUrl());
        try {
            new Garmin.Builder().baseUrl("http://example.com");
            fail("HTTP base URL should be rejected");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("HTTPS"));
        }
    }

    @Test
    public void configuresSharedHttpOptionsOnGarminConnection() throws Exception {
        Path store = Files.createTempFile("garmin-truststore", ".p12");
        try {
            KeyStore keys = KeyStore.getInstance(KeyStore.getDefaultType());
            keys.load(null, "test-password".toCharArray());
            try (java.io.OutputStream out = Files.newOutputStream(store)) {
                keys.store(out, "test-password".toCharArray());
            }
            Garmin garmin = new Garmin.Builder()
                .userAgent("Garmin test")
                .contentType("application/example")
                .timeouts().connect(Duration.ofSeconds(2)).request(Duration.ofMillis(500)).done()
                .ssl().trustStore(store.toString()).trustStorePassword("test-password").done()
                .headers().header("X-Example", "value").done()
                .auth(Auth.NONE).done()
                .baseUrl("https://personal.connectapi.garmin.cn")
                .build();
            String localUrl = "http://127.0.0.1:" + server.getAddress().getPort();
            garmin.get(localUrl + "/activity-service/activity/42");
            assertEquals("value", customHeader.get());
            assertEquals("Garmin test", userAgent.get());
            assertEquals("application/example", contentType.get());
            assertEquals("https://personal.connectapi.garmin.cn", garmin.getBaseUrl());
            server.createContext("/slow", exchange -> {
                try {
                    Thread.sleep(1000);
                    exchange.sendResponseHeaders(200, -1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    exchange.close();
                }
            });
            try {
                garmin.get(localUrl + "/slow");
                fail("Configured request timeout must apply to the connection");
            } catch (SocketTimeoutException expected) {
                assertTrue(expected.getMessage().contains("timed out"));
            }
        } finally {
            Files.deleteIfExists(store);
        }
    }

    @Test
    public void sharedNestedBuildersMustBeCompleted() {
        Garmin.Builder ssl = new Garmin.Builder();
        ssl.ssl();
        try {
            ssl.build();
            fail("Unfinished SSL builder must fail");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("ssl"));
        }
        Garmin.Builder timeouts = new Garmin.Builder();
        timeouts.timeouts().request(Duration.ofSeconds(1));
        try {
            timeouts.build();
            fail("Unfinished timeouts builder must fail");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("timeouts"));
        }
        Garmin.Builder headers = new Garmin.Builder();
        headers.headers().header("X-Example", "value");
        try {
            headers.build();
            fail("Unfinished headers builder must fail");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("headers"));
        }
    }

    @Test
    public void nestedAuthenticationIsInstalledOnConnection() throws Exception {
        Garmin bearer = new Garmin.Builder()
            .auth(Auth.BEARER_TOKEN).token("example-token").done().build();
        Garmin basic = new Garmin.Builder()
            .auth(Auth.BASIC_AUTH).username("user").password("pass").done().build();
        String insecureUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/test";
        for (Garmin garmin : new Garmin[] { bearer, basic }) {
            try {
                garmin.get(insecureUrl);
                fail("Configured authentication must require HTTPS");
            } catch (IllegalArgumentException expected) {
                assertTrue(expected.getMessage().contains("HTTPS"));
            }

        }
        try {
            new Garmin.Builder().auth(Auth.WINDOWS).done();
            fail("Windows authentication has not been implemented");
        } catch (UnsupportedOperationException expected) {
            assertTrue(expected.getMessage().contains("not implemented"));
        }
        Garmin.Builder incomplete = new Garmin.Builder();
        incomplete.auth(Auth.BEARER_TOKEN).token("example-token");
        try {
            incomplete.build();
            fail("An unfinished auth builder must not silently omit credentials");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("done()"));
        }
    }

    @Test
    public void setTokenReplacesAuthenticationAndRejectsInvalidTokens() throws Exception {
        Http http = new Http.Builder()
            .auth(Auth.BASIC_AUTH).username("user").password("pass").done().build();
        Garmin garmin = new Garmin("https://example.com", http);
        Field field = Http.class.getDeclaredField("authentication");
        field.setAccessible(true);

        garmin.setToken("first-token");
        HttpGet request = new HttpGet("https://example.com");
        ((Http.Authentication) field.get(http)).configure(HttpClientBuilder.create(), request);
        assertEquals("Bearer first-token", request.getFirstHeader("Authorization").getValue());

        garmin.setToken("second-token");
        try {
            garmin.setToken("bad token");
            fail("Invalid token should be rejected");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("bearer token"));
        }
        request = new HttpGet("https://example.com");
        ((Http.Authentication) field.get(http)).configure(HttpClientBuilder.create(), request);
        assertEquals("Bearer second-token", request.getFirstHeader("Authorization").getValue());
    }
}
