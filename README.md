# Flaky Demo (Spring Boot, Java 17, Maven, Windows)

This project is a small Spring Boot app with a few **intentionally flaky** JUnit 5 tests, tagged with `@Tag("flaky")`.
Use it to demonstrate flaky-test quarantine in Jenkins.

## Run locally (Windows)

### Run ALL tests
```bat
mvn -q clean test
```

### Run ONLY flaky tests (quarantine set)
```bat
mvn -q -Dgroups=flaky test
```

### Run everything EXCEPT flaky tests (main lane)
```bat
mvn -q -DexcludedGroups=flaky test
```

JUnit XML reports:
- `target\surefire-reports\TEST-*.xml`

## Jenkins
Use the included `Jenkinsfile`:
- Main stage excludes flaky tests
- Quarantine stage runs flaky tests and marks the stage as UNSTABLE if failures happen
