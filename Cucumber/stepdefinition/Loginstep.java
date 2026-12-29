package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Loginstep {
	
	WebDriver driver;
	
	@Given("user is on login page")
	public void user_is_on_login_page()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
        driver.get("https://www.saucedemo.com/");
        
	}
	
	@When("user enters username{string}")
	public void user_enters_username(String username)
	{
		driver.findElement(By.id("user-name")).sendKeys("Alekhya");
		
	}
	
	@When("user enters password{string}")
	public void user_enters_password(String password) {
		driver.findElement(By.id("password")).sendKeys("Alekhya");
	}
	
	@When("user clicks the login button")
		
	public void user_click_the_login_button() {
		driver.findElement(By.id("login-button")).click();
		
	}
		@Then("user should see successful login")
		public void user_should_see_successful_login() {
			boolean result = driver.getCurrentUrl().contains("inventory,html");
			Assert.assertTrue(result, "Login successfuk!");
			driver.quit();
		}
	}
	
