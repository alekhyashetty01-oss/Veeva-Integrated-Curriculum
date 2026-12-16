
package first;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class Dropdownbox {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(5));

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://practice.expandtesting.com/dropdown");

        // --------------------------------
        // 1. SELECT DROPDOWN

        WebElement selectElement =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("dropdown")));

        Select select = new Select(selectElement);

        // Select by visible text
        select.selectByVisibleText("Option 1");

        // Select by value
        // select.selectByValue("1");

        // Select by index
        // select.selectByIndex(1);

        System.out.println("Select Dropdown handled");


        // --------------------------------
        // 2. BOOTSTRAP DROPDOWN
  

        // Example: Bootstrap dropdown button
        WebElement bootstrapButton =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.id("bootstrapDropdown")));

        bootstrapButton.click();

        // Select an option from opened dropdown
        WebElement bootstrapOption =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[text()='Option 2']")));

        bootstrapOption.click();

        System.out.println("Bootstrap Dropdown handled");


     // 3. HIDDEN DROPDOWN
     // --------------------------------

     // First click dropdown to make options visible
     try {

         WebElement hiddenDropdown = wait.until(
             ExpectedConditions.elementToBeClickable(
                 By.id("hiddenDropdown")
             )
         );

         hiddenDropdown.click();

         // Wait until hidden option becomes visible
         WebElement hiddenOption = wait.until(
             ExpectedConditions.elementToBeClickable(
                 By.xpath("//li[normalize-space()='Option 3']")
             )
         );

         // Select option
         hiddenOption.click();

         System.out.println("Hidden Dropdown handled successfully");

     } catch (Exception e) {

         System.out.println("Hidden Dropdown failed: " + e.getMessage());

     } finally {

         // Close browser
         driver.quit();

         System.out.println("Browser closed successfully");
     }
    }
}
