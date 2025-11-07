package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_keralaproperty {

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
		WebElement username=driver.findElement(By.xpath("//input[@id=\"ulogin\"]"));
		username.sendKeys("abcd");
		
		WebElement password=driver.findElement(By.xpath("//input[@id=\"upass\"]"));
		password.sendKeys("abc123");
		
		WebElement loginbtn=driver.findElement(By.xpath("//input[@id=\"sub_logbtn\"]"));
		loginbtn.click();
		
		System.out.println("Login successfull");
	}
	
	
	@After
	public void teardown()
	{
		driver.quit();
	}
}
