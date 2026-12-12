# Garmin Connect Personal API client

A Java 21 Maven client for the 28 GET operations in Garmin's
[Personal API Swagger documentation](https://developer.garmin.com/gc-developer-program/personal/swagger-docs/).
Each operation has a fluent `Get` builder, and JSON responses are deserialized
into the documented models in `io.github.jeremybcook.client.garmin.model`. Optional parameters
are omitted unless set; date parameters use `YYYY-MM-DD` strings.

Command classes are grouped by Garmin service in lowercase Java packages, such
as `io.github.jeremybcook.client.garmin.activityservice` and `io.github.jeremybcook.client.garmin.downloadservice`.
Shared models and `Rest` remain in their existing packages.

The project depends on `io.github.jeremybcook:client-http:1.0-SNAPSHOT`. Install that project
and its local dependencies into your Maven repository before building with
`mvn test`.

Garmin requires a personal API key to obtain an access token, and the access
token to call these endpoints. Obtain a key using Garmin's
[Personal API instructions](https://developer.garmin.com/gc-developer-program/personal/personal-api/),
and supply it securely through the `GARMIN_PERSONAL_API_KEY` environment
variable.

Create a connection, exchange the key for an access token, and set the token
on the connection:

```java
import java.time.Duration;
import io.github.jeremybcook.client.garmin.Garmin;
import io.github.jeremybcook.client.garmin.personalapitokenservice.AccessToken;
import io.github.jeremybcook.client.garmin.weightservice.WeightAll;

String apiKey = System.getenv("GARMIN_PERSONAL_API_KEY");
if (apiKey == null || apiKey.isBlank()) {
    throw new IllegalStateException("Set GARMIN_PERSONAL_API_KEY");
}

Garmin garmin = new Garmin.Builder()
    .timeouts()
        .connect(Duration.ofSeconds(10))
        .request(Duration.ofSeconds(30))
        .done()
    .build();

String accessToken = new AccessToken.Post()
    .connection(garmin)
    .apikey(apiKey)
    .post();

garmin.setToken(accessToken);

WeightAll weights = new WeightAll.Get()
    .connection(garmin)
    .startDate("2026-01-01")
    .endDate("2026-01-31")
    .get();
```

The token command uses the connection's HTTP settings but does not change its
authentication. Access tokens expire after 24 hours or when the API key expires,
whichever is first; tokens are not refreshed automatically. To obtain a
replacement, use a separate unauthenticated Garmin connection for the token
command, then call `setToken` on the existing connection. An API-key
`Authorization` header cannot be combined with configured authentication.

When Garmin returns a non-2xx response, commands propagate
`Http.ResponseException`. Its message includes the HTTP status and response
body; `getResponse()` also exposes the response headers and raw bytes. Server
responses may contain sensitive information, so take care when logging them.

To set or replace the bearer token after creating a connection, call
`garmin.setToken(accessToken)`. This replaces the connection's previous
authentication for subsequent requests, while preserving its other settings.
An invalid token is rejected without changing the existing authentication.

`Garmin.Builder` also supports the shared HTTP client options, including
`.ssl()`, `.headers()`, timeouts, user agent, content type, and redirect policy.
For example:

```java
Garmin garmin = new Garmin.Builder()
    .ssl()
        .trustStore(trustStorePath)
        .trustStorePassword(trustStorePassword)
        .done()
    .headers()
        .header("X-Example", "value")
        .done()
    .build();
```

These settings apply to the connection's internal HTTP client. See the
`client-http` README for validation and redirect behavior.

`WeightAll` provides `getWeights()`, `getWeight(index)`, and `getWeightCount()`.
Reuse the connection with other request builders, including `ActivityFile.Get`
for binary ZIP data. Set
`.baseUrl("https://personal.connectapi.garmin.cn")` on `Garmin.Builder` for
the China server when appropriate. Commands use that connection's origin.
Never hard-code API keys or access tokens.

The shared HTTP client also supports Basic and no authentication. Garmin's
Personal API documents bearer authentication; Basic and no-auth configurations
are not a substitute for a Garmin access token. Windows authentication is
reserved for future implementation and fails explicitly if selected. Call
`.done()` for every nested auth builder, including `Auth.NONE`.
