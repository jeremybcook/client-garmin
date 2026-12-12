package io.github.jeremybcook.client.garmin;

import static org.junit.Assert.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;

import org.junit.Test;

import com.sun.net.httpserver.HttpsConfigurator;
import com.sun.net.httpserver.HttpsServer;

import io.github.jeremybcook.client.garmin.personalapitokenservice.AccessToken;
import io.github.jeremybcook.client.garmin.weightservice.WeightAll;

public class AccessTokenTest {
    @Test
    public void validatesApiKeyAndUsesConnectionOrigin() throws Exception {
        Garmin garmin = new Garmin.Builder()
            .baseUrl("https://personal.connectapi.garmin.cn").build();
        AccessToken.Post request = new AccessToken.Post().connection(garmin);
        assertEquals("https://personal.connectapi.garmin.cn/personalapitoken-service/personal-api/personal-api-key/token",
            request.getUrl());
        try {
            request.post();
            fail("Missing API key should fail");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("apikey"));
        }
        for (String invalid : new String[] { null, "", " ", "bad\r\nkey" }) {
            try {
                request.apikey(invalid);
                fail("Invalid API key should fail");
            } catch (IllegalArgumentException expected) {
                assertTrue(expected.getMessage().contains("API key"));
            }
        }
        try {
            new AccessToken.Post().apikey("key").getUrl();
            fail("Missing connection should fail");
        } catch (IllegalStateException expected) {
            assertTrue(expected.getMessage().contains("connection"));
        }
    }

    @Test
    public void exchangesKeyAndReusesConnectionWithoutChangingAuthentication() throws Exception {
        Path directory = Files.createTempDirectory("garmin-token-test");
        Path serverStore = directory.resolve("server.p12");
        Path trustStore = directory.resolve("trust.p12");
        HttpsServer server = null;
        try {
            String executable = System.getProperty("os.name").startsWith("Windows") ? "keytool.exe" : "keytool";
            Process process = new ProcessBuilder(Path.of(System.getProperty("java.home"), "bin", executable).toString(),
                "-genkeypair", "-alias", "server", "-keyalg", "RSA", "-keysize", "2048",
                "-validity", "1", "-dname", "CN=localhost", "-ext", "SAN=ip:127.0.0.1",
                "-storetype", "PKCS12", "-keystore", serverStore.toString(),
                "-storepass", "test-password", "-keypass", "test-password", "-noprompt")
                .redirectErrorStream(true).start();
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(output, 0, process.waitFor());

            KeyStore keys = KeyStore.getInstance("PKCS12");
            try (java.io.InputStream in = Files.newInputStream(serverStore)) {
                keys.load(in, "test-password".toCharArray());
            }
            KeyStore trusted = KeyStore.getInstance("PKCS12");
            trusted.load(null, "test-password".toCharArray());
            trusted.setCertificateEntry("server", keys.getCertificate("server"));
            try (java.io.OutputStream out = Files.newOutputStream(trustStore)) {
                trusted.store(out, "test-password".toCharArray());
            }
            KeyManagerFactory managers = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            managers.init(keys, "test-password".toCharArray());
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(managers.getKeyManagers(), null, null);
            server = HttpsServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.setHttpsConfigurator(new HttpsConfigurator(context));

            AtomicReference<String> authorization = new AtomicReference<>();
            AtomicReference<String> method = new AtomicReference<>();
            AtomicReference<String> requestBody = new AtomicReference<>();
            AtomicReference<String> clientHeader = new AtomicReference<>();
            AtomicReference<String> tokenBody = new AtomicReference<>(" example-token\n");
            AtomicInteger tokenStatus = new AtomicInteger(200);
            AtomicInteger tokenRequests = new AtomicInteger();
            server.createContext("/", exchange -> {
                authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
                clientHeader.set(exchange.getRequestHeaders().getFirst("X-Example"));
                method.set(exchange.getRequestMethod());
                requestBody.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
                boolean tokenRequest = exchange.getRequestURI().getPath()
                    .equals("/personalapitoken-service/personal-api/personal-api-key/token");
                if (tokenRequest) {
                    tokenRequests.incrementAndGet();
                }
                byte[] body = (tokenRequest ? tokenBody.get() : "[]").getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
                exchange.sendResponseHeaders(tokenRequest ? tokenStatus.get() : 200, body.length);
                exchange.getResponseBody().write(body);
                exchange.close();
            });
            server.start();
            Garmin garmin = new Garmin.Builder()
                .baseUrl("https://127.0.0.1:" + server.getAddress().getPort())
                .ssl().trustStore(trustStore.toString()).trustStorePassword("test-password").done()
                .timeouts().connect(Duration.ofSeconds(5)).request(Duration.ofSeconds(15)).done()
                .headers().header("X-Example", "connection-setting").done()
                .build();
            AccessToken.Post request = new AccessToken.Post().connection(garmin).apikey("example-key");

            tokenStatus.set(401);
            try {
                request.post();
                fail("An unsuccessful exchange must fail");
            } catch (IOException expected) {
                assertTrue(expected.getMessage().contains("401"));
            }
            tokenStatus.set(200);
            tokenBody.set(" \n");
            try {
                request.post();
                fail("An empty token must fail");
            } catch (IllegalStateException expected) {
                assertTrue(expected.getMessage().contains("invalid access token"));
            }
            tokenBody.set("bad token");
            try {
                request.post();
                fail("A token containing whitespace must fail");
            } catch (IllegalStateException expected) {
                assertTrue(expected.getMessage().contains("invalid access token"));
            }
            tokenBody.set(" example-token\n");
            String token = request.post();
            assertEquals("example-token", token);
            assertEquals("POST", method.get());
            assertEquals("ApiKey example-key", authorization.get());
            assertEquals("", requestBody.get());
            assertEquals("connection-setting", clientHeader.get());

            WeightAll.Get weights = new WeightAll.Get().connection(garmin)
                .startDate("2026-01-01").endDate("2026-01-31");
            assertEquals(0, weights.get().getWeightCount());
            assertNull(authorization.get());

            garmin.setToken(token);
            assertEquals(0, weights.get().getWeightCount());
            assertEquals("Bearer example-token", authorization.get());
            int previousRequests = tokenRequests.get();
            try {
                request.post();
                fail("API key must not override configured authentication");
            } catch (IllegalStateException expected) {
                assertTrue(expected.getMessage().contains("conflicts"));
            }
            assertEquals(previousRequests, tokenRequests.get());
            weights.get();
            assertEquals("Bearer example-token", authorization.get());
        } finally {
            if (server != null) {
                server.stop(0);
            }
            Files.deleteIfExists(serverStore);
            Files.deleteIfExists(trustStore);
            Files.deleteIfExists(directory);
        }
    }
}
