
package first;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class autosuggestive{

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

            // Open Google
            driver.get("https://www.google.com/");

            // Locate search box
            WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.name("q")
                )
            );

            // Enter search text
            searchBox.sendKeys("Selenium");

            // Wait for suggestions
            WebElement suggestion = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//li[@role='presentation']//div[@role='option']")
                )
            );

            // Click first suggestion
            suggestion.click();

            System.out.println("Suggestion selected successfully");

        } catch (Exception e) {

            System.out.println("Test failed: " + e.getMessage());

        } finally {
        	Thread.sleep(4000);
            driver.quit();

            System.out.println("Browser closed");
        }
    }
}
