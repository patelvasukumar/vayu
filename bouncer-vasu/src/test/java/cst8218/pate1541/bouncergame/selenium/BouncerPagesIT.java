/*
 * BouncerPagesIT.java
 * Selenium tests for the bouncer JSF pages.
 */

package cst8218.pate1541.bouncergame.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

class BouncerPagesIT extends SeleniumTestBase {

    private static final By BOUNCER_ROWS = By.xpath("//table[@id='bouncerListForm:bouncers']/tbody/tr[count(td)=6]");
    private static final By CREATE_BUTTON = By.cssSelector("input[value='Create Bouncer']");
    private static final By SAVE_BUTTON = By.id("bouncerCreateForm:save");
    private static final By MESSAGES = By.id("bouncerCreateForm:messages");

    /**
     * Checks that a JSFGroup user can open the bouncer list.
     */
    @Test
    void jsfUserCanOpenTheBouncerList() {
        openAs(JSF_USER, JSF_PASSWORD, "/bouncer/List.xhtml");

        assertEquals("Bouncer List", heading());
        assertTrue(driver.findElement(By.id("bouncerListForm:bouncers")).isDisplayed());
    }

    /**
     * Checks that a new bouncer shows in the list and is gone after it is deleted.
     */
    @Test
    void creatingABouncerAddsItToTheListAndDeletingRemovesIt() {
        openAs(JSF_USER, JSF_PASSWORD, "/bouncer/List.xhtml");
        int rowsBefore = driver.findElements(BOUNCER_ROWS).size();

        clickAndWaitForNewPage(CREATE_BUTTON);
        fillCreateForm("123", "10", "0", "37");
        clickAndWaitForNewPage(SAVE_BUTTON);

        assertEquals("Bouncer List", heading());
        assertEquals(rowsBefore + 1, driver.findElements(BOUNCER_ROWS).size());
        List<WebElement> created = driver.findElements(createdRow());
        assertEquals(1, created.size());

        WebElement oldHeading = driver.findElement(By.tagName("h1"));
        created.get(0).findElement(By.cssSelector("input[value='Delete']")).click();
        wait.until(ExpectedConditions.stalenessOf(oldHeading));

        assertEquals(rowsBefore, driver.findElements(BOUNCER_ROWS).size());
        assertTrue(driver.findElements(createdRow()).isEmpty());
    }

    /**
     * Checks that the Create Bouncer page is shown in Vietnamese.
     */
    @Test
    void createPageIsTranslatedToVietnamese() {
        openAs(JSF_USER, JSF_PASSWORD, "/index.xhtml");
        chooseLanguage("vi");
        clickAndWaitForNewPage(By.id("bouncersLink"));
        clickAndWaitForNewPage(CREATE_BUTTON);

        assertEquals("Tạo bouncer", heading());
        assertEquals("Vị trí X", driver.findElement(By.cssSelector("label[for='bouncerCreateForm:x']")).getText().trim());
        assertEquals("Lưu", driver.findElement(SAVE_BUTTON).getDomProperty("value"));
    }

    /**
     * Checks that a missing value shows an error message in Vietnamese.
     */
    @Test
    void missingValueShowsAVietnameseErrorMessage() {
        openAs(JSF_USER, JSF_PASSWORD, "/index.xhtml");
        chooseLanguage("vi");
        clickAndWaitForNewPage(By.id("bouncersLink"));
        clickAndWaitForNewPage(CREATE_BUTTON);

        driver.findElement(By.id("bouncerCreateForm:x")).clear();
        clickAndWaitForNewPage(SAVE_BUTTON);

        assertTrue(driver.findElement(MESSAGES).getText().contains("Vị trí X là bắt buộc."));
    }

    /**
     * Checks that a value out of range shows an error message in Hindi.
     */
    @Test
    void outOfRangeValueShowsAHindiErrorMessage() {
        openAs(JSF_USER, JSF_PASSWORD, "/index.xhtml");
        chooseLanguage("hi");
        clickAndWaitForNewPage(By.id("bouncersLink"));
        clickAndWaitForNewPage(CREATE_BUTTON);

        assertEquals("बाउंसर बनाएँ", heading());
        fillCreateForm("900", "10", "0", "30");
        clickAndWaitForNewPage(SAVE_BUTTON);

        assertEquals("बाउंसर बनाएँ", heading());
        assertTrue(driver.findElement(MESSAGES).getText().contains("X स्थिति 0 से 500 तक की पूर्ण संख्या होनी चाहिए।"));
    }

    /**
     * Fills in all fields of the Create Bouncer form.
     */
    private void fillCreateForm(String x, String y, String ySpeed, String size) {
        type("bouncerCreateForm:x", x);
        type("bouncerCreateForm:y", y);
        type("bouncerCreateForm:ySpeed", ySpeed);
        type("bouncerCreateForm:size", size);
    }

    /**
     * Clears a field and types a new value into it.
     */
    private void type(String id, String value) {
        WebElement field = driver.findElement(By.id(id));
        field.clear();
        field.sendKeys(value);
    }

    /**
     * Finds the table row of the bouncer created by the test.
     */
    private By createdRow() {
        return By.xpath("//table[@id='bouncerListForm:bouncers']/tbody/tr[td[2][normalize-space()='123'] and td[5][normalize-space()='37']]");
    }
}
