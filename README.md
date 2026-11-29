# Selenium + TestNG + Allure framework

Page-object UI test framework against https://www.saucedemo.com (login, cart, checkout).

## Requirements
- JDK 17+, Maven 3.8+, Chrome/Firefox (Selenium Manager fetches the driver automatically)

## Run
```
mvn clean test                                       # full regression, headless Chrome, env=qa, 3 threads
mvn clean test -Dsuite=smoke.xml                     # smoke suite only
mvn clean test -Dbrowser=firefox -Dheadless=false    # headed Firefox
mvn clean test -Denv=staging                         # picks config/staging.properties
mvn clean test -Dremote.url=http://localhost:4444    # run on Selenium Grid
mvn clean test -Dretry.count=0                       # disable retries
```

## Report
```
mvn allure:serve      # build and open in the browser
mvn allure:report     # static report in target/site/allure-maven-plugin
```

## Framework components

| Component | Responsibility | Where |
|---|---|---|
| Test classes | Scenarios, assertions, execution flow; tagged with `@Epic/@Feature/@Story/@Severity` and groups `smoke`/`regression` | `tests/`, `base/BaseTest` |
| Page objects | Locators and page-specific actions only; `BasePage` wraps waits/click/type; methods return the next page (fluent) | `pages/` |
| Driver management | `DriverFactory` builds a browser (chrome/firefox/edge, local or Grid); `DriverManager` holds it in a `ThreadLocal` and quits it | `driver/` |
| Data providers | `TestDataProvider` feeds inputs + expected outcomes from JSON into tests | `data/`, `resources/testdata/` |
| Configuration | `ConfigReader`: system property > env var > `config/{env}.properties` > `default.properties` | `config/`, `resources/config/` |
| Utilities | `WaitUtils` (explicit waits only), `ScreenshotUtils`, SLF4J logging (`simplelogger.properties`) | `utils/` |
| Reporting | Allure `@Step`s, `TestListener` (log + screenshot + URL on failure), `EnvironmentWriter` (env widget) | `listeners/`, `reporting/` |
| CI integration | GitHub Actions: browser matrix, smoke on PRs, nightly regression, Allure report + screenshots uploaded as artifacts | `.github/workflows/ci.yml` |

## Design decisions (interview talking points)
- **Thread safety**: one WebDriver per thread via `ThreadLocal`; suite runs `parallel="methods"` and data providers are parallel.
- **No assertions in page objects**: pages expose state (`title()`, `errorMessage()`), tests assert. Keeps pages reusable.
- **Explicit waits only**; implicit wait stays 0 to avoid unpredictable combined timeouts.
- **Listeners vs base class**: failure evidence lives in a TestNG listener, so teardown stays simple and evidence is captured while the browser is still open.
- **Retry**: `RetryTransformer` applies `RetryAnalyzer` to every test via `IAnnotationTransformer`; count is configurable per environment.
- **Secrets**: config files hold non-sensitive values only. Real credentials go in environment variables / CI secrets; `ConfigReader.get("some.key")` reads `SOME_KEY` automatically. (SauceDemo's demo credentials in `users.json` are public.)
- **Data-driven**: negative cases are JSON rows, so adding a case needs no Java change.
