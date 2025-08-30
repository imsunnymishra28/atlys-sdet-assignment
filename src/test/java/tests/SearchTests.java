
package tests;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.HomePage;
import pages.SearchResultsPage;

import java.time.Duration;

public class SearchTests {

    WebDriver driver;
    HomePage homePage;
    SearchResultsPage resultsPage;
    Actions actions;

    @BeforeClass
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.livelyroot.com/");
        Thread.sleep(5000);
        homePage = new HomePage(driver);
        resultsPage = new SearchResultsPage(driver);
        actions = new Actions(driver);
    }

    private void searchAndSubmit(String text) throws InterruptedException {
        homePage.enterSearchText(text);
        Thread.sleep(3000);
        actions.sendKeys(Keys.ENTER).perform();
    }

    @Test
    public void testValidSearchReturnsResults() throws InterruptedException {
        searchAndSubmit("fern");
        Assert.assertTrue(resultsPage.getNumberOfResults() > 0,
                "Expected search results for 'fern'");
    }

    @Test
    public void testInvalidSearchShowsNoResults() throws InterruptedException {
        searchAndSubmit("2314");
        Assert.assertTrue(resultsPage.isNoResultsMessageDisplayed(),
                "Expected no results message for gibberish search");
    }

    @Test
    public void testEmptySearchShowsNoError() throws InterruptedException {
        searchAndSubmit("");
        Assert.assertTrue(driver.getCurrentUrl().contains("page"),
                "Some result will be shown");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

