# Playwright Java Playground

Personal repository dedicated to experimenting with **Playwright** on **Java**.

## Current setup
- Target app: `https://www.saucedemo.com/`
- Initial script: `src/main/java/org/example/Main.java` (launches Chromium, navigates to SauceDemo, and captures a screenshot)
- Record and Play: mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen https://www.saucedemo.com/"

## Run locally
```bash
mvn test-compile exec:java -Dexec.mainClass="org.example.Main"
