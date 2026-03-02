package sivaram;

import org.openqa.selenium.By;

package com.sivaram.Maven;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {
            // STEP 1: Open Website
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/upload");

            Thread.sleep(2000);

            // STEP 2: Locate File Upload Input
            // <input type="file" id="file-upload">
            driver.findElement(By.id("file-upload"))
                  .sendKeys("C:\\Users\\YourUserName\\Downloads\\1.png");

            Thread.sleep(2000);

            // STEP 3: Click Upload Button
            driver.findElement(By.id("file-submit")).click();

            Thread.sleep(5000);

            System.out.println("File Uploaded Successfully");

        } finally {
            driver.quit();
        }
    }
}