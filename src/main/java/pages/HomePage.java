package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    By searchBox = By.id("twotabsearchtextbox");
    By searchButton = By.id("nav-search-submit-button");
    By searchResults = By.cssSelector("div.s-main-slot");

    // Amazon cookies / continue button (appears sometimes)
    By acceptCookies = By.id("sp-cc-accept");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openAmazon() {
        driver.get("https://www.amazon.in/");
        handleCookies();
    }

    private void handleCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(acceptCookies)).click();
        } catch (Exception e) {
            // cookie popup not present - ignore
        }
    }

    public String getTitle() {
        wait.until(ExpectedConditions.titleContains("Online"));
        return driver.getTitle();
    }

    public void searchProduct(String product) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox))
            .sendKeys(product);

        driver.findElement(searchButton).click();
    }

    public boolean isSearchResultDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults))
                   .isDisplayed();
    }
}





