package locator;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class locator2 {
    public static void main(String[] args) throws InterruptedException {

// TODO Auto-generated method stub
       // System.setProperty("webdriver.chrome.driver", "/Users/rahulshetty/Documents/chromedriver");
        WebDriver driver = new ChromeDriver();
// Sibling - Child to parent traverse
//header/div/button[1]/following-sibling::button[1]
       // driver.get("https://rahulshettyacademy.com/AutomationPractice/");
      //  System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText());
        //System.out.println(driver.findElement(By.xpath("//header/div/button[1]/parent::div/button[2]")).getText());
/*Path
input[@name=“search”]
input[@name=“search”] [placehoder=“search_text”] - multi attribute
input[@name=“search” and @placeholder=“search_text”]
input[@name=“search” or @placehoder=“search_text”]

Path with inner text
//a[text()=“desktop”]
//*[text()=“MacBook”]

//input[contains[@placeholder ,’sea’]
//input[starts-with[@placeholder,’sea’]
//input[@name="search"]//parent::button]
//tagname[@attribute='value']//parent::tagname
//tagname[@attribute='value']//child::tagname
//tagname[@attribute='value']//self::tagname
//tagname[@attribute='value']//descendant::tagname
//tagname[@attribute='value']//descendant-or-self::tagname
//tagname[@attribute='value']//ancestor::tagname
//tagname[@attribute='value']//ancestor-or-self::tagname
//tagname[@attribute='value']//following::tagname
//tagname[@attribute='value']//following-sibling::tagname
//tagname[@attribute='value']//preceding::tagname
//tagname[@attribute='value']//preceding-sibling::tagname

 CSS
 tagname#elementID
 tagname.class
 tagname[attributename='value']
 tagname.class[attributename='value']


Driver.findelement(withtagname(“input”).above(password).sendkeys(“testing”)
*/

driver.get("https://www.amazon.in/");
driver.findElement(By.xpath("//input[@id='twotabsearchtextbox' and @placeholder='Search Amazon.in']")).click();
driver.findElement(By.xpath("//input[@id='twotabsearchtextbox' or @placeholder='Search Amazon.in']")).sendKeys("mobile");
driver.findElement(By.xpath("//input[@id='nav-search-submit-button' and @value='Go']")).click();



driver.close();
    }
}
