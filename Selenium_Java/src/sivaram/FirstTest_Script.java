package sivaram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest_Script {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver",
                "/Users/sivaram/Desktop/Selenium integration/chromedriver");

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}
