package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class InvalidLoginSteps {

    WebDriver driver;

    @Given("user opens the login screen")
    public void user_opens_the_login_screen() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @When("user types wrong username {string} and password {string}")
    public void user_types_wrong_username_and_password(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();
    }

    @Then("user should see error message {string}")
    public void user_should_see_error_message(String expectedError) {
        String actualError = driver.findElement(By.id("error")).getText();
        Assert.assertEquals(actualError, expectedError);
        driver.quit();
    }
}