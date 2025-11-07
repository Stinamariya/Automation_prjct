package pom_class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Fblogin_pf {

	
	WebDriver driver;
	
	//object repository with page factory
	@FindBy(id="email") WebElement fbemail;
	@FindBy(id="pass") WebElement fbpassword;
	@FindBy(name="login") WebElement fblogin;
	
	
	//constructor
	public Fblogin_pf(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void setvalues(String email,String password)
	{
		fbemail.sendKeys(email);		// by using this,we can replace - driver.findElementById(By.id("email));
		fbpassword.sendKeys(password);
		
	}
	
	public void login()
	{
		fblogin.click();
	}
}
