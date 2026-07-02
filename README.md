# Appium Mobile Automation Framework (Android + iOS)

Cross-platform mobile test automation framework built on **Appium 2** (Selenium-based) with **Java**, **TestNG**, and the **Page Object Model** — one codebase driving both **Android (UiAutomator2)** and **iOS (XCUITest)**.

Demo app: [Sauce Labs Sample App (Swag Labs)](https://github.com/saucelabs/sample-app-mobile/releases) — it ships the same accessibility IDs on both platforms, which is exactly the cross-platform locator strategy this framework demonstrates.

## Best practices baked in

- **Thread-safe driver management** — `ThreadLocal` drivers, safe for parallel platform runs
- **Config-driven capabilities** — per-platform `.properties`, overridable via `-D` system properties; no hardcoded devices
- **Cross-platform Page Objects** — `@AndroidFindBy` + `@iOSXCUITFindBy` on one field; accessibility-ID-first locator strategy
- **Screens expose behaviour, not elements** — tests read like user flows
- **Explicit waits only** — centralised in `BaseScreen`; no `Thread.sleep`, no implicit waits
- **Failure evidence** — TestNG listener captures a screenshot + page source on every failure
- **Suite-per-intent** — `android.xml`, `ios.xml`, `smoke.xml`

## Requirements

- JDK 17+, Maven 3.8+
- Node.js + Appium 2: `npm i -g appium`
- Drivers: `appium driver install uiautomator2` (Android), `appium driver install xcuitest` (iOS, macOS only)
- Android SDK + emulator, and/or Xcode + iOS simulator
- The demo app binaries in `apps/` (see `apps/README.md`)

## Running

```bash
appium                                   # start the Appium server first

mvn test -Dsuite=android                 # Android suite
mvn test -Dsuite=ios                     # iOS suite (macOS)
mvn test -Dsuite=smoke -Dplatform=android

# Override any capability from the CLI:
mvn test -Dsuite=android -Ddevice.name=Pixel_8 -Dplatform.version=14
```

## Structure

```
src/main/java/com/framework/
├── config/        # ConfigLoader — layered properties + -D overrides
├── driver/        # DriverManager (ThreadLocal) + DriverFactory (platform options)
src/test/java/com/framework/
├── base/          # BaseTest — driver lifecycle per test
├── listeners/     # Screenshot + page source on failure
├── screens/       # Page objects (cross-platform annotations)
└── tests/         # TestNG test classes
src/test/resources/
├── config/        # config, android, ios properties
└── suites/        # TestNG suite XMLs
```
