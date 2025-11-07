package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty_prgm {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login()
	{
		System.out.println("Login page");
		driver.findElement(By.id("ulogin")).sendKeys("user");
		driver.findElement(By.id("upass")).sendKeys("user123");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	
	@After
	public void teardown()
	{
		driver.quit();
	}
}
