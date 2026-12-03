package cst8218.pate1541.bouncergame.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

class AccessRulesIT extends SeleniumTestBase {

    @Test
    void apiUserIsForbiddenFromTheBouncerPages() {
        openAs(API_USER, API_PASSWORD, "/bouncer/List.xhtml");

        assertTrue(isForbidden());
        assertTrue(driver.findElements(By.id("bouncerListForm")).isEmpty());
    }

    @Test
    void jsfUserIsForbiddenFromUserAdministration() {
        openAs(JSF_USER, JSF_PASSWORD, "/appuser/List.xhtml");

        assertTrue(isForbidden());
        assertTrue(driver.findElements(By.id("appUserListForm")).isEmpty());
    }

    @Test
    void guestUserIsForbiddenFromTheBouncerPages() {
        openAs(GUEST_USER, GUEST_PASSWORD, "/bouncer/List.xhtml");

        assertTrue(isForbidden());
    }

    @Test
    void guestUserCanStillOpenTheHomePage() {
        openAs(GUEST_USER, GUEST_PASSWORD, "/index.xhtml");

        assertEquals("Bouncer Game", heading());
        assertFalse(isForbidden());
    }

    @Test
    void adminCanOpenUserAdministration() {
        openAs(ADMIN_USER, ADMIN_PASSWORD, "/appuser/List.xhtml");

        assertEquals("User Accounts", heading());
        assertTrue(driver.findElement(By.id("appUserListForm:users")).getText().contains(ADMIN_USER));
    }

    @Test
    void adminCanAlsoOpenTheBouncerPages() {
        openAs(ADMIN_USER, ADMIN_PASSWORD, "/bouncer/List.xhtml");

        assertEquals("Bouncer List", heading());
    }
}
