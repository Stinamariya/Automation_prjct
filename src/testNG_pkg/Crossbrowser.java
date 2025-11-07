package testNG_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowser {

	WebDriver driver;		//to access all drivers
	
	@Parameters("browser")
	@BeforeTest
	public void setup(String browser)
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
			System.out.println("Chrome browser loaded succesfully");
		}
		
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
			System.out.println("Edge browser loaded succesfully");
		}
		
		else
		{
			driver=new FirefoxDriver();
			System.out.println("Firefox browser loaded succesfully");
		}
		
	}
	
	@Test
	public void dis()
	{
		driver.get("https://www.facebook.com/");
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
