package com.testing.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeFormSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Given("I navigate to the Practice Form page")
    public void navigateToPracticeForm() {
        // driver initialized in @Before
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().setSize(new Dimension(1280, 900));
        driver.get("https://demoqa.com/automation-practice-form");
        // close potential fixed banners/ads by scrolling
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
    }

    @When("I fill the required fields with {string} and {string} and email {string} and phone {string}")
    public void fillRequiredFields(String firstName, String lastName, String email, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName"))).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("userNumber")).sendKeys(phone);
    }

    @And("I select gender {word}")
    public void selectGender(String gender) {
        String selector = "label[for='gender-radio-1']"; // default Male
        if (gender.equalsIgnoreCase("Female")) selector = "label[for='gender-radio-2']";
        if (gender.equalsIgnoreCase("Other")) selector = "label[for='gender-radio-3']";
        WebElement label = driver.findElement(By.cssSelector(selector));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", label);
    }

    @And("I select hobby {word}")
    public void selectHobby(String hobby) {
        String selector = "label[for='hobbies-checkbox-1']"; // default Sports
        if (hobby.equalsIgnoreCase("Reading")) selector = "label[for='hobbies-checkbox-2']";
        if (hobby.equalsIgnoreCase("Music")) selector = "label[for='hobbies-checkbox-3']";
        WebElement label = driver.findElement(By.cssSelector(selector));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", label);
    }

    @And("I fill address with {string}")
    public void fillAddress(String address) {
        WebElement addr = driver.findElement(By.id("currentAddress"));
        addr.sendKeys(address);
    }

    @And("I submit the form")
    public void clickSubmit() {
        WebElement submit = driver.findElement(By.id("submit"));
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
        }
    }

    @Then("I should see the confirmation modal")
    public void shouldSeeModal() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
        WebElement modal = driver.findElement(By.id("example-modal-sizes-title-lg"));
        Assertions.assertTrue(modal.isDisplayed(), "Confirmation modal is not displayed");
    }

    @Then("the modal title should be {string}")
    public void modalTitleShouldBe(String expectedTitle) {
        WebElement modal = driver.findElement(By.id("example-modal-sizes-title-lg"));
        Assertions.assertEquals(expectedTitle, modal.getText().trim());
    }

    @Then("the modal should contain the full name {string}")
    public void modalShouldContainFullName(String fullName) {
        WebElement table = driver.findElement(By.cssSelector(".table-responsive table"));
        String tableText = table.getText();
        Assertions.assertTrue(tableText.contains(fullName), "Modal does not contain full name: " + fullName);
    }

    @When("I leave the required fields empty and submit the form")
    public void leaveRequiredEmptyAndSubmit() {
        // Ensure fields are empty
        WebElement fn = driver.findElement(By.id("firstName"));
        WebElement ln = driver.findElement(By.id("lastName"));
        fn.clear(); ln.clear();
        // attempt submit
        clickSubmit();
    }

    @Then("the First Name field should show a required validation \\(red border\\)")
    public void firstNameShouldShowValidation() {
        WebElement fn = driver.findElement(By.id("firstName"));
        // wait a bit for validation styles to apply
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        String border = fn.getCssValue("border-color");
        boolean isRed = border != null && (border.contains("220") || border.contains("255, 0, 0") || border.contains("rgb(255, 0, 0)") || border.toLowerCase().contains("red"));
        Assertions.assertTrue(isRed, "First Name border-color is not red: " + border);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            try { driver.quit(); } catch (Exception ignored) {}
        }
    }
}
