/*
 * HomePageIT.java
 * Selenium tests for the home page and the language selector.
 */

package cst8218.pate1541.bouncergame.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

class HomePageIT extends SeleniumTestBase {

    /**
     * Checks that the home page opens without signing in.
     */
    @Test
    void homePageOpensWithoutSigningIn() {
        open("/index.xhtml");

        assertEquals("Bouncer Game", heading());
        assertTrue(driver.findElement(By.id("notSignedIn")).isDisplayed());
        assertTrue(driver.findElement(By.id("languageForm:language")).isDisplayed());
    }

    /**
     * Checks that choosing Hindi translates the home page.
     */
    @Test
    void choosingHindiTranslatesTheHomePage() {
        open("/index.xhtml");

        chooseLanguage("hi");

        assertEquals("बाउंसर गेम", heading());
        assertEquals("hi", driver.findElement(By.tagName("html")).getDomAttribute("lang"));
    }

    /**
     * Checks that choosing Vietnamese translates the home page.
     */
    @Test
    void choosingVietnameseTranslatesTheHomePage() {
        open("/index.xhtml");

        chooseLanguage("vi");

        assertEquals("Trò chơi Bouncer", heading());
    }

    /**
     * Checks that the chosen language is kept when the page is opened again.
     */
    @Test
    void chosenLanguageIsRememberedOnTheNextVisit() {
        open("/index.xhtml");
        chooseLanguage("vi");

        open("/index.xhtml");

        assertEquals("Trò chơi Bouncer", heading());
    }
}
