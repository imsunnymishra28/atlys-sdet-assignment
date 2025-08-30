package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultsPage {
    WebDriver driver;

    By productTitles = By.xpath("//div[@id='snize-search-results-grid-mode']//span[@class='snize-title']");
    By noResultsMessage = By.xpath("//div[@class='snize-no-products-found-text']");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getNumberOfResults() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> items = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        productTitles, 0
                )
        );
        System.out.println(items.size());
        return items.size();
    }

    public boolean isNoResultsMessageDisplayed() {
        return driver.findElements(noResultsMessage).size() > 0;

    }
}

