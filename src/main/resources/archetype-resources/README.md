${rootArtifactId}
====

Hexagonal (ports and adapters) Spring Boot application generated with
[modulythe-archetype](https://github.com/DevDeNiro/modulythe-archetype) and built on
[modulythe-core](https://github.com/DevDeNiro/modulythe-core).

Modules
-------

Dependency flow: `presentation -> infrastructure -> application -> domain`

- `${rootArtifactId}-domain`: aggregates, value objects and ports (modulythe `modulythe-domain`). No Spring.
- `${rootArtifactId}-application`: use cases, transaction boundaries (modulythe `modulythe-application`).
- `${rootArtifactId}-infrastructure`: adapters (JPA, Flyway migrations) and the Spring MVC integration of modulythe
  (`modulythe-servlet`: OAuth2 resource server and problem details, auto-configured).
#if( $kotlin == "true" )
- `${rootArtifactId}-presentation`: REST controllers, kotlinx.html views and the runnable Spring Boot application.
#else
- `${rootArtifactId}-presentation`: REST controllers and the runnable Spring Boot application.
#end

The `MyEntity` sample crosses every layer: rename or replace it.
#if( $kotlin == "true" )

Sources are written in Kotlin: `src/main/kotlin` and `src/test/kotlin` in every module.
#end

Prerequisites
-------------

- JDK 25
- Docker (local database and integration tests)

Run locally
-----------

```bash
docker compose up -d
./mvnw install -DskipTests
./mvnw -pl ${rootArtifactId}-presentation spring-boot:run
```

#if( $kotlin == "true" )
- Home page (kotlinx.html): http://localhost:8080/
#end
- Swagger UI: http://localhost:8080/swagger-ui.html
- Health: http://localhost:8080/actuator/health

Tests
-----

```bash
./mvnw verify
```

Integration tests use Testcontainers (PostgreSQL). They are skipped when Docker is not available.

Security
--------

The application is a stateless OAuth2 resource server, configured by modulythe: every request but the public paths
requires a JWT issued by the provider configured with `OAUTH2_ISSUER_URI` (Keycloak realm by default). The public
paths are listed in `modulythe.security.public-paths` (`application.yml`); to go further, declare your own
`SecurityFilterChain` and modulythe's one backs off. Errors are rendered as RFC 9457 problem details, with the business
error codes in `errors[].code`.

Configuration
-------------

Environment variables: `POSTGRES_HOST`, `POSTGRES_PORT`, `POSTGRES_DB`, `POSTGRES_USER`, `POSTGRES_PASSWORD`,
`OAUTH2_ISSUER_URI`. modulythe-core properties (`modulythe.*`) are documented in its
[reference](https://github.com/DevDeNiro/modulythe-core/blob/main/docs/CONFIGURATION.md).
