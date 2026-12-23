# Playwright Java Playground

Personal repository dedicated to experimenting with **Playwright** on **Java**.

## Current setup
- Target app: `https://www.saucedemo.com/`
- Initial script: `src/main/java/org/example/Main.java` (launches Chromium, navigates to SauceDemo, and captures a screenshot)

## Run locally
```bash
mvn test-compile exec:java -Dexec.mainClass="org.example.Main"
