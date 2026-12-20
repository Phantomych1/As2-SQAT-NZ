package kz.aitu.se2427.nuraly.sqat.a2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SearchFunctionalityTest extends BaseTest {

    private static final String BASE_URL = "https://demowebshop.tricentis.com/";

    private static final By SEARCH_INPUT = By.id("small-searchterms");
    private static final By SEARCH_BUTTON = By.cssSelector("input.search-box-button");
    private static final By PRODUCT_ITEMS = By.cssSelector("div.product-grid div.item-box");
    private static final By PRODUCT_TITLES = By.cssSelector("h2.product-title a");
    private static final By SEARCH_HEADING = By.xpath("//h1[normalize-space()='Search']");
    private static final By EMPTY_RESULT_MSG = By.xpath("//strong[@class='result']");

    @Test
    void testValidProductSearch() {
        String query = "laptop";
        driver.get(BASE_URL);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        input.clear();
        input.sendKeys(query);

        driver.findElement(SEARCH_BUTTON).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_HEADING));
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertTrue(
                currentUrl.contains("q=" + query),
                "Expected URL to contain query parameter, actual: " + currentUrl
        );

        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_ITEMS));
        Assertions.assertFalse(items.isEmpty(), "Expected at least one product for query: " + query);

        List<WebElement> titles = driver.findElements(PRODUCT_TITLES);
        boolean hasMatch = titles.stream()
                .anyMatch(el -> el.getText().toLowerCase().contains(query));

        System.out.println("TC-SEARCH-01 | Items found: " + items.size());
        titles.forEach(el -> System.out.println(" - " + el.getText()));

        Assertions.assertTrue(hasMatch, "No product title contained '" + query + "'");
    }

    @Test
    void testNonExistingProductSearch() {
        String query = "nonexistent_item_nz_2026";
        driver.get(BASE_URL);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        input.clear();
        input.sendKeys(query);

        driver.findElement(SEARCH_BUTTON).click();

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(EMPTY_RESULT_MSG));
        String actualText = message.getText();
        System.out.println("TC-SEARCH-02 | Message: " + actualText);

        Assertions.assertTrue(
                actualText.contains("No products were found"),
                "Unexpected empty search message: " + actualText
        );
    }
}