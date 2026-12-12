# Garmin Connect Personal API client

A Java 21 Maven client for the 28 GET operations in Garmin's
[Personal API Swagger documentation](https://developer.garmin.com/gc-developer-program/personal/swagger-docs/).
Each operation has a fluent `Get` builder, and JSON responses are deserialized
into the documented models in `io.github.jeremybcook.client.garmin.model`. Optional parameters
are omitted unless set; date parameters use `YYYY-MM-DD` strings.

Command classes are grouped by Garmin service in lowercase Java packages, such
as `io.github.jeremybcook.client.garmin.activityservice` and `io.github.jeremybcook.client.garmin.downloadservice`.
Shared models and `Rest` remain in their existing packages.

## Building

The project downloads `io.github.jeremybcook:client-http:0.1.0` and its
`nestedbuilder` dependency from GitHub Packages. Authentication is required
even for public packages. Create a GitHub personal access token **(classic)**
with `read:packages` and an appropriate expiration; keep it out of source
control and chat. Set it in the `GITHUB_PACKAGES_TOKEN` environment variable.

Add these server entries to your user Maven settings (`~/.m2/settings.xml`):

```xml
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0">
  <servers>
    <server>
      <id>github-client-http</id>
      <username>jeremybcook</username>
      <password>${env.GITHUB_PACKAGES_TOKEN}</password>
    </server>
    <server>
      <id>github-java-libraries</id>
      <username>jeremybcook</username>
      <password>${env.GITHUB_PACKAGES_TOKEN}</password>
    </server>
  </servers>
</settings>
```

If settings or a server entry already exist, merge only the missing entries.
The IDs must match those in the projects' POMs. With Maven 3.10 or later,
consider restricting each server's credentials to the GitHub Packages origin
using `repositoryOrigins`; see the
[Maven settings reference](https://maven.apache.org/settings.html#Server_Repository_Origins).
Environment-variable storage and visibility depend on how your system sets it.

Build and test with `mvn verify`. Maven may use previously cached packages;
other projects consuming `client-garmin` also need access to these registries.

## Automated builds and releases

GitHub Actions builds and tests on Java 21 and 25 for pushes to `main` and
pull requests targeting `main`. It uses `GITHUB_TOKEN` to download dependencies
from GitHub Packages; the token must have access to the other repositories.

To publish a release, set a new three-part numeric version in the POM and push
it to `main`. After both checks pass, Actions publishes to GitHub Packages and
creates a tag such as `client-garmin-v0.1.0`. Pull requests do not publish.
Existing tagged packages are not overwritten. If a package or tag is missing
or incomplete after a failed release, inspect both before resolving the
inconsistency and rerunning the job.

If publication succeeded but tagging failed, verify the published artifacts
and release commit before creating the missing tag for that exact commit.

## Usage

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
