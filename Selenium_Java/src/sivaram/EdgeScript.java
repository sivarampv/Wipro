package SELENIUM_WEBDRIVER;



import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;
 
public class EdgeScript {
public static void main(String[] args)
	{
	
	WebDriver driver = new EdgeDriver();
 
	try {
		driver.manage().window().minimize();
	    driver.get("https://www.google.com");
	    
	    String title =driver.getTitle();
	    System.out.println("Page Title: " + title);
	
	    if(title.contains("Google"))
	    {
	    	System.out.println("Test Pass");
	    }
	    else
	    {
	    	System.out.println("Test Fail");
	    }
	} catch(Exception e)
	{
	System.out.println("Exception occured : " + e.getMessage());
	}
	finally
	{
		driver.quit();
	}
	}
 
}