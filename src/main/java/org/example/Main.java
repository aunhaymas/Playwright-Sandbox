package org.example;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.KeyboardModifier;

import java.nio.file.Paths;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch();

            Page page = browser.newPage();

            page.navigate("https://www.saucedemo.com/");

            page.screenshot(
                    new Page.ScreenshotOptions()
                            .setPath(Paths.get("test.png"))
            );

            browser.close();
        }*/
                try (Playwright playwright = Playwright.create()) {
                    Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                            .setHeadless(false));
                    BrowserContext context = browser.newContext();
                    Page page = context.newPage();
                    page.navigate("https://www.saucedemo.com/");
                    page.screenshot(
                            new Page.ScreenshotOptions()
                                    .setPath(Paths.get("testLogin.png"))
                    );
                    page.locator("[data-test=\"login-credentials\"]").click();
                    page.locator("body").press("ControlOrMeta+c");
                    page.locator("[data-test=\"username\"]").click();
                    page.locator("[data-test=\"username\"]").fill("standard_user");
                    page.locator("[data-test=\"login-password\"]").click();
                    page.locator("body").press("ControlOrMeta+c");
                    page.locator("[data-test=\"password\"]").click(new Locator.ClickOptions()
                            .setModifiers(Arrays.asList(KeyboardModifier.CONTROLORMETA)));
                    page.locator("[data-test=\"password\"]").fill("secret_sauce");
                    page.locator("[data-test=\"login-button\"]").click();
                    page.locator("[data-test=\"add-to-cart-sauce-labs-backpack\"]").click();
                    page.locator("[data-test=\"add-to-cart-sauce-labs-bike-light\"]").click();
                    page.screenshot(
                            new Page.ScreenshotOptions()
                                    .setPath(Paths.get("testMainPage.png"))
                    );

        }
    }
}
