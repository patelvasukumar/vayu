/*
 * SeleniumTestBase.java
 * Shared setup for the Selenium tests. It opens Chrome, signs in users and has helper methods.
 */

package cst8218.pate1541.bouncergame.selenium;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

abstract class SeleniumTestBase {

    protected static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:8080/bouncer-vasu");

    protected static final String ADMIN_USER = System.getProperty("adminUser", "admin");
    protected static final String ADMIN_PASSWORD = System.getProperty("adminPassword", "admin");
    protected static final String JSF_USER = System.getProperty("jsfUser", "jsfuser");
    protected static final String JSF_PASSWORD = System.getProperty("jsfPassword", "jsfpass");
    protected static final String API_USER = System.getProperty("apiUser", "apiuser");
    protected static final String API_PASSWORD = System.getProperty("apiPassword", "apipass");
    protected static final String GUEST_USER = System.getProperty("guestUser", "guestuser");
    protected static final String GUEST_PASSWORD = System.getProperty("guestPassword", "guestpass");

    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Opens a new Chrome window before each test.
     */
    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1280,900", "--lang=en-US");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Opens a page of the application without signing in.
     */
    protected void open(String path) {
        driver.get(BASE_URL + path);
    }

    /**
     * Opens a page of the application signed in as the given user.
     */
    protected void openAs(String user, String password, String path) {
        URI base = URI.create(BASE_URL);
        String credentials = encode(user) + ":" + encode(password);
        driver.get(base.getScheme() + "://" + credentials + "@" + base.getRawAuthority() + base.getRawPath() + path);
    }

    /**
     * Returns the main heading of the current page.
     */
    protected String heading() {
        return driver.findElement(By.tagName("h1")).getText().trim();
    }

    /**
     * Chooses a language on the home page and waits for the page to reload.
     */
    protected void chooseLanguage(String languageCode) {
        WebElement oldHeading = driver.findElement(By.tagName("h1"));
        new Select(driver.findElement(By.id("languageForm:language"))).selectByValue(languageCode);
        wait.until(ExpectedConditions.stalenessOf(oldHeading));
    }

    /**
     * Clicks an element and waits for the next page to load.
     */
    protected void clickAndWaitForNewPage(By locator) {
        WebElement oldHeading = driver.findElement(By.tagName("h1"));
        driver.findElement(locator).click();
        wait.until(ExpectedConditions.stalenessOf(oldHeading));
    }

    /**
     * Returns true if the server answered with 403 Forbidden.
     */
    protected boolean isForbidden() {
        String page = driver.getTitle() + " " + driver.getPageSource();
        return page.contains("403") && page.contains("Forbidden");
    }

    /**
     * Encodes a user name or password so it can be used in a URL.
     */
    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
