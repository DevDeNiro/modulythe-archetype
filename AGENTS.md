# AGENTS.md

This file provides guidance to WARP (warp.dev) when working with code in this repository.

## Project Overview

This is a **Maven archetype** (not a regular application) for generating multi-module Spring Boot projects using
hexagonal architecture, built on [modulythe-core](https://github.com/DevDeNiro/modulythe-core). The archetype produces
a 4-module project structure.

## Build Commands

```bash
# Build and install the archetype; also generates and verifies the java and kotlin variants
# (src/test/resources/projects/*). Docker is needed for the Testcontainers integration tests.
mvn clean install

# Same without the archetype integration tests
mvn clean install -Darchetype.test.skip=true

# Generate a new project (non-interactive); add -Dkotlin=true for the Kotlin variant
mvn archetype:generate \
    -DarchetypeGroupId=com.modulythe.framework \
    -DarchetypeArtifactId=modulythe-archetype \
    -DarchetypeVersion=1.0.0-SNAPSHOT \
    -DgroupId=com.mycompany \
    -DartifactId=myproject \
    -DinteractiveMode=false
```

## Prerequisites

- Java 25+ (for generated projects)
- Maven 3.9+
- Docker (integration tests of the generated projects)

## Architecture

The archetype generates projects following Hexagonal Architecture (Ports & Adapters):

```
{project}
├── {project}-domain         # Domain models and ports (interfaces) - framework agnostic
├── {project}-application    # Use cases orchestrating domain operations
├── {project}-infrastructure # Adapters implementing ports (JPA, Flyway) and technical configuration (security)
└── {project}-presentation   # REST controllers, Spring Boot main class
```

**Dependency flow**: `presentation → infrastructure → application → domain`

### Module Responsibilities

- **domain**: modulythe `domain-core` building blocks (`BaseRootAggregate`, `BaseValueObject`, `UniqueId`,
  `BusinessException`, `@DDD`). Aggregates are immutable (private constructor, `create()`/`Builder`, `toBuilder()`,
  behaviors returning a new instance, `recordModification()` in `build()`). Ports are named `*RepositoryPort`.
  No Spring dependencies.
- **application**: Use case interfaces and implementations (e.g., `GetMyEntityUseCase`), annotated with `@Service`
  and `@Transactional`. Depends on domain and modulythe `application-core`.
- **infrastructure**: JPA entities (`*Dbo`), Spring Data repositories, handwritten mappers implementing modulythe
  `JpaMapper`, repository adapters, Flyway migrations in `db/migration/`, `config/SecurityConfig` (JWT resource server)
  and `config/ModulytheConfig`. Depends on modulythe `infrastructure-servlet`.
- **presentation**: REST controllers, DTOs, `ApiExceptionHandler`, `Application.java` main class (scans the
  application package first, then `com.modulythe.framework`), `application.yml`, integration tests (`*IT`). The runnable
  module. With `kotlin=true`: kotlinx.html views as well.

## Template Files

Archetype templates are in `src/main/resources/archetype-resources/`; the descriptor is
`src/main/resources/META-INF/maven/archetype-metadata.xml`.

- `__rootArtifactId__-*` directories become `{artifactId}-*`.
- Every sample exists in Java (`src/*/java`) and in Kotlin (`src/*/kotlin`): keep both versions in sync.
- Sources use `packaged="true"` file sets: put them directly under `src/main/java` (or `kotlin`) with their
  sub-package directories; the base package path is added at generation.
- Velocity variables (`${package}`, `${rootArtifactId}`, `$kotlin`...) are substituted. Write Maven/Spring
  placeholders as `${symbol_dollar}{...}`, never use `##` (Velocity comment) nor `#name(` in templates.
- `META-INF/archetype-post-generate.groovy` keeps only the sources of the selected language (`kotlin` property),
  renames `gitignore` to `.gitignore` and makes `mvnw` executable.

## Key Technologies in Generated Projects

- Java 25, Spring Boot 4.1.x (`spring-boot-starter-parent`): Spring libraries are aligned by the Boot BOM
- modulythe-core 0.0.1 (`modulythe-core.version` property)
- PostgreSQL, Spring Data JPA, Flyway
- Spring Security OAuth2 resource server (JWT)
- SpringDoc OpenAPI, Spring Boot Actuator
- JUnit, AssertJ, Testcontainers
- Optional: Kotlin and kotlinx.html (`-Dkotlin=true`)
