package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copy_paste_prgm {

	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception
	{
		WebElement firstname=driver.findElement(By.xpath("//input[@placeholder=\"Enter your full name\"]"));
		firstname.sendKeys("abc");
		
		Actions act=new Actions(driver);
		act.keyDown(firstname,Keys.CONTROL).sendKeys("a");		//keys.control - to press control key
		act.keyUp(Keys.CONTROL);								//to release the control key
		act.keyDown(firstname,Keys.CONTROL).sendKeys("c");		//sendkeys("c") - to press ctrl+c
		act.keyUp(Keys.CONTROL);
		
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		act.keyDown(mail,Keys.CONTROL).sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.perform();											//to execute the methods in the action class
		
		Thread.sleep(2000);
		System.out.println("Successfully copy paste");
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
