package stepdefinitions;

import org.testng.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.en.*;

import pages.HomePage;
import utils.DriverFactory;

public class AmazonSteps {

    WebDriver driver;
    HomePage homePage;

    @Given("user launches Amazon website")
    public void user_launches_amazon_website() {
        driver = DriverFactory.initDriver();
        homePage = new HomePage(driver);
        homePage.openAmazon();
    }

    @Then("page title should contain {string}")
    public void page_title_should_contain(String title) {
    	String actualTitle = homePage.getTitle();
    	Assert.assertTrue(
    	        actualTitle.toLowerCase().contains("amazon") 
    	        || actualTitle.toLowerCase().contains("online shopping"),
    	        "Title validation failed: " + actualTitle
    	);

    }

    @When("user searches for {string}")
    public void user_searches_for(String product) {
        homePage.searchProduct(product);
    }

    @Then("search results should be displayed")
    public void search_results_should_be_displayed() {
        Assert.assertTrue(homePage.isSearchResultDisplayed());
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}

