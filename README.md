# Modulythe Archetype

Maven archetype generating a multi-module **hexagonal (ports and adapters)** Spring Boot application built on
[modulythe-core](https://github.com/DevDeNiro/modulythe-core).

## What you get

- Java 25, Spring Boot 4.2 (Spring MVC, Security, Data JPA, all aligned by the Spring Boot BOM), PostgreSQL and Flyway.
- modulythe-core 1.0: `BaseAggregateRoot`, `BaseValueObject`, `UniqueId`, `BusinessException` and `@DDD`
  annotations in the domain; an auto-configured OAuth2 resource server (JWT) and RFC 9457 error responses.
- An end-to-end sample (`MyEntity`): immutable aggregate, use cases, JPA adapter and REST controller.
- Public health and OpenAPI endpoints, declared with `modulythe.security.public-paths`.
- Tests: a domain unit test and an integration test running on PostgreSQL (Testcontainers).
- A `compose.yaml` (PostgreSQL) and the Maven Wrapper.
- Optional (`-Dkotlin=true`): a Kotlin project (samples and tests in Kotlin, under `src/main/kotlin`) with a
  server-side rendered page written with [kotlinx.html](https://github.com/Kotlin/kotlinx.html).

## Prerequisites

- JDK 25 and Maven 3.9+
- Docker, for the integration tests and the local database
- modulythe-core `1.0.0-RC1-SNAPSHOT` in the local Maven repository (`./mvnw install` in modulythe-core) until
  `1.0.0-RC1` is published: the generated `pom.xml` sets it in the `modulythe.version` property

## Architecture

Each yellow block corresponds to a generated module.

![Hexagonal architecture modules](documentation/hexa_architecture_modules_black.svg)

Dependency flow: `presentation -> infrastructure -> application -> domain`

```
my-app
├── my-app-domain          # aggregates, value objects and ports (no Spring)
├── my-app-application     # use cases (transaction boundaries)
├── my-app-infrastructure  # JPA adapters, Flyway migrations, modulythe Spring MVC integration
└── my-app-presentation    # REST controllers, Spring Boot application and configuration
```

## Usage

### 1. Install the archetype

```bash
mvn clean install
```

The build also generates and verifies both variants (Java and Kotlin) as integration tests.
Skip them with `-Darchetype.test.skip=true`.

### 2. Generate a project

```bash
mvn archetype:generate \
    -DarchetypeGroupId=com.modulythe.framework \
    -DarchetypeArtifactId=modulythe-archetype \
    -DarchetypeVersion=1.0.0-SNAPSHOT \
    -DgroupId=com.mycompany \
    -DartifactId=my-app \
    -DinteractiveMode=false
```

Remove `-DinteractiveMode=false` to be prompted for the properties:

- `groupId` (required)
- `artifactId` (required): project name, also used as module prefix
- `version`: defaults to `1.0.0-SNAPSHOT`
- `package`: defaults to `groupId` + `artifactId` without dashes (`com.mycompany.myapp`)
- `kotlin`: `false` (default, Java) or `true` (Kotlin: sources in `src/main/kotlin`, kotlinx.html sample page)

### 3. Run the generated project

```bash
cd my-app
docker compose up -d
./mvnw install -DskipTests
./mvnw -pl my-app-presentation spring-boot:run
```

The generated `README.md` details the endpoints, the tests and the configuration.

## Troubleshooting

Integration tests are skipped with `Could not find a valid Docker environment` while Docker is running (OrbStack,
Colima...): expose the Docker socket to Testcontainers, for instance
`export DOCKER_HOST=unix://$HOME/.orbstack/run/docker.sock`.

## License

[Apache License 2.0](LICENSE)
