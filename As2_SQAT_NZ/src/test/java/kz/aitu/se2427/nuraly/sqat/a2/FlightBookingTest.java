package kz.aitu.se2427.nuraly.sqat.a2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class FlightBookingTest extends BaseTest {

    private static final String BASE_URL = "https://blazedemo.com/";

    private static final By FROM_PORT = By.name("fromPort");
    private static final By INPUT_NAME = By.id("inputName");
    private static final By INPUT_ADDRESS = By.id("address");
    private static final By INPUT_CITY = By.id("city");
    private static final By INPUT_STATE = By.id("state");
    private static final By INPUT_ZIP = By.id("zipCode");
    private static final By CARD_NUMBER = By.id("creditCardNumber");
    private static final By CARD_MONTH = By.id("creditCardMonth");
    private static final By CARD_YEAR = By.id("creditCardYear");
    private static final By NAME_ON_CARD = By.id("nameOnCard");

    private static final By TO_PORT = By.cssSelector("select[name='toPort']");
    private static final By FIND_FLIGHTS_BTN = By.cssSelector("input[type='submit'][value='Find Flights']");
    private static final By FLIGHTS_TABLE_ROWS = By.cssSelector("table.table tbody tr");
    private static final By CARD_TYPE = By.cssSelector("select#cardType");

    private static final By FIRST_FLIGHT_BTN = By.xpath("//table[@class='table']/tbody/tr[1]//input[@type='submit']");
    private static final By PURCHASE_BTN = By.xpath("//input[@type='submit' and @value='Purchase Flight']");
    private static final By CONFIRM_HEADING = By.xpath("//h1[contains(text(),'Thank you for your purchase')]");
    private static final By BOOKING_ID_CELL = By.xpath("//table[@class='table']/tbody/tr[td[1]='Id']/td[2]");

    @Test
    void testBookFlightWithTitleCheckpoints() {
        driver.get(BASE_URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(FROM_PORT));
        Assertions.assertEquals("BlazeDemo", driver.getTitle(), "Homepage title mismatch");
        System.out.println("Title checkpoint #1 passed: " + driver.getTitle());

        new Select(driver.findElement(FROM_PORT)).selectByVisibleText("Boston");
        new Select(driver.findElement(TO_PORT)).selectByVisibleText("London");
        driver.findElement(FIND_FLIGHTS_BTN).click();

        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(FLIGHTS_TABLE_ROWS));
        Assertions.assertEquals("BlazeDemo - reserve", driver.getTitle(), "Reserve page title mismatch");
        Assertions.assertFalse(rows.isEmpty(), "Expected available flights in the table");
        System.out.println("Title checkpoint #2 passed: " + driver.getTitle() + " | Flights found: " + rows.size());

        driver.findElement(FIRST_FLIGHT_BTN).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(INPUT_NAME));
        Assertions.assertEquals("BlazeDemo Purchase", driver.getTitle(), "Purchase page title mismatch");
        System.out.println("Title checkpoint #3 passed: " + driver.getTitle());

        driver.findElement(INPUT_NAME).sendKeys("Nuraly Zhandossov");
        driver.findElement(INPUT_ADDRESS).sendKeys("Mangilik El C1");
        driver.findElement(INPUT_CITY).sendKeys("Astana");
        driver.findElement(INPUT_STATE).sendKeys("AKM");
        driver.findElement(INPUT_ZIP).sendKeys("010000");

        new Select(driver.findElement(CARD_TYPE)).selectByValue("visa");
        driver.findElement(CARD_NUMBER).sendKeys("1234567890123456");

        WebElement month = driver.findElement(CARD_MONTH);
        month.clear();
        month.sendKeys("12");

        WebElement year = driver.findElement(CARD_YEAR);
        year.clear();
        year.sendKeys("2028");

        driver.findElement(NAME_ON_CARD).sendKeys("Nuraly Zhandossov");
        driver.findElement(PURCHASE_BTN).click();

        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(CONFIRM_HEADING));
        Assertions.assertEquals("BlazeDemo Confirmation", driver.getTitle(), "Confirmation page title mismatch");

        String bookingId = driver.findElement(BOOKING_ID_CELL).getText().trim();
        Assertions.assertFalse(bookingId.isEmpty(), "Generated booking ID should not be empty");

        System.out.println("Title checkpoint #4 passed: " + driver.getTitle());
        System.out.println("Confirmation heading: " + heading.getText());
        System.out.println("Generated Booking ID: " + bookingId);
    }
}