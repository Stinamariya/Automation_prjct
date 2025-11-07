package pom_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pom_class.Fblogin_page;

public class Fblogin_test {

	
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		Fblogin_page obj=new Fblogin_page(driver);
		obj.setvalues("abc@gmail.com","abc123");		//setvalues is the method name used in the fblogin class
		obj.login();
	}
}
