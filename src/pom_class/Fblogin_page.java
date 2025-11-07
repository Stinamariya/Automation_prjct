package pom_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fblogin_page {

	
	WebDriver driver;
	
	//object repository without using page factory
	
	By fbemail=By.id("email");		//By.id("email")  inspect email field and locate the value of id .we can also use xpath as   (By.xpath("//*[@id="email"]")
	By fbpassword=By.id("pass");
	By fblogin=By.name("login");
	
	
	//constructor
	
	public Fblogin_page(WebDriver driver)
	{
		this.driver=driver;		//browser details will pass into the instance variables
	}
	
	
	
	public void setvalues(String email,String password)
	{
		driver.findElement(fbemail).sendKeys(email);
		driver.findElement(fbpassword).sendKeys(password);
		
	}
	
	public void login()
	{
		driver.findElement(fblogin).click();
	}
	
}
