package kz.aitu.se2427.nuraly.sqat.a2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginLogoutTest extends BaseTest {

    private static final String BASE_URL = "https://www.saucedemo.com/";

    private static final By USERNAME_INPUT = By.id("user-name");
    private static final By PASSWORD_INPUT = By.name("password");
    private static final By PAGE_TITLE = By.className("title");
    private static final By LOGIN_BUTTON = By.cssSelector("input[data-test='login-button']");
    private static final By ERROR_BANNER = By.cssSelector("h3[data-test='error']");
    private static final By BURGER_MENU_BUTTON = By.xpath("//button[@id='react-burger-menu-btn']");
    private static final By LOGOUT_LINK = By.xpath("//a[@id='logout_sidebar_link' and normalize-space()='Logout']");

    @Test
    void testValidLoginAndLogout() {
        driver.get(BASE_URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_INPUT)).sendKeys("standard_user");
        driver.findElement(PASSWORD_INPUT).sendKeys("secret_sauce");
        driver.findElement(LOGIN_BUTTON).click();

        wait.until(ExpectedConditions.urlContains("inventory.html"));
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_TITLE));
        Assertions.assertEquals("Products", title.getText(), "Unexpected heading after login");
        System.out.println("TC-LOGIN-01 | Logged in, heading: " + title.getText());

        driver.findElement(BURGER_MENU_BUTTON).click();
        wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_LINK)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
        Assertions.assertEquals(BASE_URL, driver.getCurrentUrl(), "Expected redirect back to login page");
        System.out.println("TC-LOGIN-01 | Logged out, URL: " + driver.getCurrentUrl());
    }

    @Test
    void testInvalidLoginShowsErrorMessage() {
        driver.get(BASE_URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_INPUT)).sendKeys("standard_user");
        driver.findElement(PASSWORD_INPUT).sendKeys("wrong_password_nz");
        driver.findElement(LOGIN_BUTTON).click();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR_BANNER));
        String actualError = error.getText();
        System.out.println("TC-LOGIN-02 | Error banner: " + actualError);

        Assertions.assertTrue(
                actualError.contains("Username and password do not match"),
                "Unexpected error message: " + actualError
        );
    }
}