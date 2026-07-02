# Contributing

## Workflow

1. Branch from `main`: `feat/<short-name>` or `fix/<short-name>`.
2. `mvn test-compile` must pass before you push; run the smoke suite on a local emulator/simulator when you touch screens or driver code.
3. Open a PR — CI compiles on every PR and runs the Android emulator smoke suite on `main` and manual dispatch.

## Locator strategy (in order of preference)

1. **Accessibility ID** (`@AndroidFindBy(accessibility = …)` / `@iOSXCUITFindBy(accessibility = …)`) — fast, stable, and identical across platforms when the app sets them consistently.
2. Resource ID (Android) / name predicate (iOS).
3. XPath — last resort only, never index-based (`//View[3]`).

Ask developers to add accessibility IDs rather than writing a clever XPath.

## Framework rules

- **Screens expose behaviour, not elements.** Tests never touch `WebElement` or locators.
- **No sleeps.** Use the explicit-wait helpers in `BaseScreen` (`visible`, `tap`, `type`); add new wait helpers there, not in screens.
- **No hardcoded capabilities.** New settings go in the `.properties` files and are read through `ConfigLoader`, so they stay CLI-overridable.
- **Driver access only via `DriverManager`** — never store a driver in a field or static; it breaks thread isolation.
- **One behaviour per test**, tagged with a TestNG group (`smoke`, `login`, `products`, …) so suites can slice by intent.
- Test data that isn't secret lives as constants near the tests; secrets come from environment variables — never commit them.

## Adding a platform-specific quirk

Prefer solving it in the screen with the platform annotations. If behaviour (not locators) must differ, branch on `ConfigLoader.platform()` inside the screen method — tests must stay platform-agnostic.
