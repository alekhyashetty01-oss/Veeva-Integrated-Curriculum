package first;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdowm {
    
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
   
        WebElement dropdown = driver.findElement(By.xpath("//select[@id='dropdowm-menu-1']"));
        
       
        Select select1 = new Select(dropdown);
        
       
        select1.selectByVisibleText("Python");
        
       
        System.out.println("Selected value: " + select1.getFirstSelectedOption().getText());
        
        Thread.sleep(3000); 
        driver.quit();
    }
}