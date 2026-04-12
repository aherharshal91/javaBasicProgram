package locator;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator4 {

    public static void main (String [] args)
    {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/v1/");
        WebElement username=driver.findElement(By.id("user-name"));
        username.sendKeys("Harshal");
        //driver.findElement(withTagName("input")).above(username).sendKeys("Aher");

    }
}
