package SELENIUM_WEBDRIVER;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumSearch {
    public static void main(String[] args) {
       
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            
      
            driver.get("https://www.google.com");

           
           
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("selenium");
            searchBox.sendKeys(Keys.ENTER);

        
            WebElement officialLink = driver.findElement(By.partialLinkText("Selenium"));
            officialLink.click();

           
            Thread.sleep(2000); 
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Final Page Title: " + driver.getTitle());

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
         
            driver.quit();
        }
    }
}