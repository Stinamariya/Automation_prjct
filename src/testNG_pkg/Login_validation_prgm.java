package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Login_validation_prgm {

	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login()
	{
		WebElement username=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		username.sendKeys("student");
		
		WebElement password=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("Password123");
		
		WebElement submitbtn=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submitbtn.click();
		
		String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
		String actualurl=driver.getCurrentUrl();		//getCurrentUrl- to get the actual url
		System.out.println(actualurl);
		
		if(expectedurl.equals(actualurl))
		{
			System.out.println("Login successful");
		}
		else
		{
			System.out.println("Login failed");
		}
	}
	
//	@AfterTest
//	public void teardown()
//	{
//		driver.quit();
//	}
}
