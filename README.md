# Appium + Cucumber starter (Java, Android)

## Quick start
1. Install: JDK 17+, Maven, Node.js 22+, Android Studio (see the guide).
2. `npm install -g appium` then `appium driver install uiautomator2`
3. Put `ApiDemos-debug.apk` into the `apps/` folder.
4. Start an emulator in Android Studio (or plug in a phone with USB debugging on).
5. Check it is visible: `adb devices`
6. Terminal 1: `appium`
7. Terminal 2 (in this folder): `mvn test`
8. Open `target/cucumber-report.html` to see the report.

## Environments (config files)
Settings live in `src/test/resources/config-<env>.properties`.

| Command | Config file used |
| --- | --- |
| `mvn test` | `config-emulator.properties` (default) |
| `mvn test "-Denv=realdevice"` | `config-realdevice.properties` |

To add a new environment (e.g. `tablet`), copy a file to `config-tablet.properties`,
change the values, and run `mvn test "-Denv=tablet"`.

Any single value can still be overridden on the command line:
`mvn test "-Ddevice.udid=R58M12ABCDE"`

In PowerShell keep the quotes around each `-D...` argument.

## Run one test by tag
Put `@TC-1234` above a `Scenario`, then: `mvn test "-Dcucumber.filter.tags=@TC-1234"`

## Where things are
- `src/test/resources/features/` – the scenarios in plain English (Gherkin)
- `src/test/resources/config-*.properties` – device and app settings per environment
- `src/test/java/com/example/steps/` – Java code behind each sentence
- `src/test/java/com/example/pages/` – how to find elements on screen
- `src/test/java/com/example/hooks/` – start/stop the app around each scenario
- `src/test/java/com/example/driver/` – connection to Appium (reads the config)
