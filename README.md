# immo-api

![CI](https://github.com/stochjja/immo-api/actions/workflows/ci.yml/badge.svg)

REST API on French real-estate transactions (DVF open data), built with
Spring Boot 4 and PostgreSQL. The project is also a performance lab: a
simple baseline version is measured, then optimized step by step.

## Status
Work in progress. Currently: pagination endpoint, Flyway migrations,
tests, CI. Next: DVF import, filters, statistics, then performance work.

## Tech stack
Java 25, Spring Boot 4, Spring Data JPA, PostgreSQL 17, Flyway,
Testcontainers, Docker Compose, GitHub Actions.

## Getting started
Prerequisites: JDK 25, Docker.

    git clone https://github.com/stochjja/immo-api.git
    cd immo-api
    ./mvnw spring-boot:run

Spring Boot starts the PostgreSQL container from `compose.yaml` itself.

## Data
Source: "Demandes de valeurs foncières" (data.gouv.fr).
Licence Ouverte / Open Licence version 2.0
How to download and import a department: (to be completed).

## API
    GET /transactions?page=0&size=20

Other endpoints (filters, commune statistics) will be added.

## Tests
    ./mvnw verify

Requires Docker (Testcontainers).

## Performance
Baseline measurements and before/after results: coming soon.

## License
MIT, see [LICENSE](LICENSE).