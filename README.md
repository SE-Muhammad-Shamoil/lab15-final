# lab15-final

Selenium + JUnit 5 tests for Swag Labs (https://www.saucedemo.com), Lab 15 of Software Testing.

- `mvn clean test` runs all tests as `standard_user` (baseline)
- `mvn clean test -Dapp.user=problem_user` runs them against the release candidate
- `mvn clean test -Dgroups=smoke` runs only the smoke tests (TC-01, TC-03)
- add `-Dheadless=true` to run Chrome without a window

The GitHub Actions pipeline in `.github/workflows/ci.yml` runs the smoke job first and the regression job only if smoke passes.
