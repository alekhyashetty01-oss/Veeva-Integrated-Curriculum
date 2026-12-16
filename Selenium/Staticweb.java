
package first;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Staticweb {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            // STEP 1: Open BlazeDemo
            driver.get("https://blazedemo.com/");

            // STEP 2: Select departure city
            WebElement departure =
                    driver.findElement(By.name("fromPort"));

            Select fromCity = new Select(departure);
            fromCity.selectByVisibleText("Boston");

            // STEP 3: Select destination city
            WebElement destination =
                    driver.findElement(By.name("toPort"));

            Select toCity = new Select(destination);
            toCity.selectByVisibleText("London");

            // STEP 4: Click Find Flights
            driver.findElement(
                    By.cssSelector("input[type='submit']")).click();

            // STEP 5: Get all flight rows
            List<WebElement> rows = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.cssSelector("table tbody tr")
                    )
            );

            // STEP 6: Find the lowest-price flight
            double lowestPrice = Double.MAX_VALUE;
            WebElement cheapestFlight = null;

            for (WebElement row : rows) {

                String priceText =
                        row.findElement(By.xpath("./td[6]")).getText();

                double price = Double.parseDouble(
                        priceText.replace("$", "").trim()
                );

                if (price < lowestPrice) {
                    lowestPrice = price;
                    cheapestFlight = row;
                }
            }

            System.out.println("Lowest Flight Price: $" + lowestPrice);

            // STEP 7: Select the cheapest flight
            cheapestFlight.findElement(
                    By.cssSelector("input[type='submit']")
            ).click();

            // STEP 8: Enter passenger details
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("inputName")
            ));

            driver.findElement(By.id("inputName"))
                    .sendKeys("Test User");

            driver.findElement(By.id("address"))
                    .sendKeys("123 Test Street");

            driver.findElement(By.id("city"))
                    .sendKeys("Hyderabad");

            driver.findElement(By.id("state"))
                    .sendKeys("Telangana");

            driver.findElement(By.id("zipCode"))
                    .sendKeys("500001");

            // STEP 9: Select card type
            Select card = new Select(
                    driver.findElement(By.id("cardType"))
            );

            card.selectByVisibleText("Visa");

            // STEP 10: Enter dummy payment details
            driver.findElement(By.id("creditCardNumber"))
                    .sendKeys("1234567890123456");

            driver.findElement(By.id("creditCardMonth"))
                    .sendKeys("12");

            driver.findElement(By.id("creditCardYear"))
                    .sendKeys("2028");

            driver.findElement(By.id("nameOnCard"))
                    .sendKeys("Test User");

            // STEP 11: Click Purchase Flight
            driver.findElement(
                    By.cssSelector("input[type='submit']")
            ).click();

            // STEP 12: Verify thank-you message
            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.tagName("h1")
                    )
            );

            System.out.println("Confirmation: " + message.getText());

        } catch (Exception e) {

            System.out.println("Test failed: " + e.getMessage());

        } finally {
        	Thread.sleep(5000);
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
