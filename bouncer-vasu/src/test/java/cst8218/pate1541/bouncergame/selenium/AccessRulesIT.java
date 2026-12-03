/*
 * AccessRulesIT.java
 * Selenium tests that check which groups can open which pages.
 */

package cst8218.pate1541.bouncergame.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

class AccessRulesIT extends SeleniumTestBase {

    /**
     * Checks that an APIGroup user cannot open the bouncer pages.
     */
    @Test
    void apiUserIsForbiddenFromTheBouncerPages() {
        openAs(API_USER, API_PASSWORD, "/bouncer/List.xhtml");

        assertTrue(isForbidden());
        assertTrue(driver.findElements(By.id("bouncerListForm")).isEmpty());
    }

    /**
     * Checks that a JSFGroup user cannot open the user administration pages.
     */
    @Test
    void jsfUserIsForbiddenFromUserAdministration() {
        openAs(JSF_USER, JSF_PASSWORD, "/appuser/List.xhtml");

        assertTrue(isForbidden());
        assertTrue(driver.findElements(By.id("appUserListForm")).isEmpty());
    }

    /**
     * Checks that a user in another group cannot open the bouncer pages.
     */
    @Test
    void guestUserIsForbiddenFromTheBouncerPages() {
        openAs(GUEST_USER, GUEST_PASSWORD, "/bouncer/List.xhtml");

        assertTrue(isForbidden());
    }

    /**
     * Checks that a user in another group can still open the home page.
     */
    @Test
    void guestUserCanStillOpenTheHomePage() {
        openAs(GUEST_USER, GUEST_PASSWORD, "/index.xhtml");

        assertEquals("Bouncer Game", heading());
        assertFalse(isForbidden());
    }

    /**
     * Checks that an AdmGroup user can open the user administration pages.
     */
    @Test
    void adminCanOpenUserAdministration() {
        openAs(ADMIN_USER, ADMIN_PASSWORD, "/appuser/List.xhtml");

        assertEquals("User Accounts", heading());
        assertTrue(driver.findElement(By.id("appUserListForm:users")).getText().contains(ADMIN_USER));
    }

    /**
     * Checks that an AdmGroup user can also open the bouncer pages.
     */
    @Test
    void adminCanAlsoOpenTheBouncerPages() {
        openAs(ADMIN_USER, ADMIN_PASSWORD, "/bouncer/List.xhtml");

        assertEquals("Bouncer List", heading());
    }
}
