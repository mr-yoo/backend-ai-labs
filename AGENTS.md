# Repository Guidelines

## Project Structure & Module Organization

This repository contains independent Java 21 and Spring Boot training labs, grouped in Gradle subprojects. Modules include `0.hello-world`, `1.openai_api`, `2.context`, `3.log-analysis`, `4.agent`, the `lab-mcp-*` and `lab-rag` exercises, and `lab03-insurance-operations-api`. Each module keeps production Java under `src/main/java`, resources under `src/main/resources`, and tests under `src/test/java`. Shared Gradle configuration is at the root and in `gradle/`; sample inputs and evaluation data live in `data/`. Follow the relevant module README when running an exercise.

## Build, Test, and Development Commands

Run commands from the repository root using the Gradle Wrapper:

- `./gradlew build` builds and checks all labs, including formatting and tests.
- `./gradlew test` runs all JUnit tests.
- `./gradlew :2.context:test` tests one module; add `--tests '*PremiumServiceTest'` to select a test class.
- `./gradlew :lab03-insurance-operations-api:bootRun` starts a specific Spring Boot lab.
- `./gradlew spotlessApply` formats Java files; `./gradlew spotlessCheck` checks formatting.

## Coding Style & Naming Conventions

Use Java 21 and the repository’s Spotless configuration with Google Java Format (two-space indentation). Keep packages lowercase, Java types in `UpperCamelCase`, and methods and fields in `lowerCamelCase`. Name tests after the class or behavior they cover, ending in `Test`, such as `PremiumServiceTest`. Preserve each lab’s existing package structure and keep changes scoped to the relevant module.

## Testing Guidelines

Tests use JUnit 5 through Spring Boot’s test starter and live under each module’s `src/test/java`. Run `./gradlew test` for all modules or the module-specific task while iterating. Add tests for changed behavior; `build` also runs verification and formatting checks. Reports are written to each module’s `build/reports/tests/test/` directory.

## Commit & Pull Request Guidelines

Recent history uses short Conventional Commit-style subjects, for example `feat: add ...` and `fix: ...`. Use a clear imperative summary and a relevant prefix (`feat`, `fix`, or `docs`). Pull requests should explain the affected lab and behavior, list validation commands and results, link related issues when applicable, and include screenshots for visible UI changes. Keep unrelated training exercises out of the same change.

## Security & Configuration

Pass credentials such as `OPENAI_API_KEY` through environment variables or the local development environment. Never commit API keys, personal data, or populated secret files. Keep example inputs in `data/` non-sensitive.
