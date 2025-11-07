package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_contains {

	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void login()
	{
		WebElement email=driver.findElement(By.xpath("//input[contains(@id,\"login\")]"));
		email.sendKeys("abc");
		
		WebElement home=driver.findElement(By.xpath("//a[contains(text(),'Rediff Home')]"));
		home.click();
		System.out.println("Success");
	}
	
	@After
	public void teardown()
	{
		driver.quit();
	}
}
