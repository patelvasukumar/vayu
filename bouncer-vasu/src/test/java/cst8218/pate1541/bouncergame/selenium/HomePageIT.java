package cst8218.pate1541.bouncergame.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

class HomePageIT extends SeleniumTestBase {

    @Test
    void homePageOpensWithoutSigningIn() {
        open("/index.xhtml");

        assertEquals("Bouncer Game", heading());
        assertTrue(driver.findElement(By.id("notSignedIn")).isDisplayed());
        assertTrue(driver.findElement(By.id("languageForm:language")).isDisplayed());
    }

    @Test
    void choosingHindiTranslatesTheHomePage() {
        open("/index.xhtml");

        chooseLanguage("hi");

        assertEquals("बाउंसर गेम", heading());
        assertEquals("hi", driver.findElement(By.tagName("html")).getDomAttribute("lang"));
    }

    @Test
    void choosingVietnameseTranslatesTheHomePage() {
        open("/index.xhtml");

        chooseLanguage("vi");

        assertEquals("Trò chơi Bouncer", heading());
    }

    @Test
    void chosenLanguageIsRememberedOnTheNextVisit() {
        open("/index.xhtml");
        chooseLanguage("vi");

        open("/index.xhtml");

        assertEquals("Trò chơi Bouncer", heading());
    }
}
