package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertprgm {

	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/pauln/OneDrive/Desktop/SELENIUM%20WORKS/alert.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display() throws InterruptedException
	{
		
		WebElement alertbtn=driver.findElement(By.xpath("//input[@value=\"Display alert box\"]"));
		alertbtn.click();
		Thread.sleep(2000);
		
		Alert a=driver.switchTo().alert();		//to switch to the alert box
		String text=a.getText();		//to retrive the text of the alert box
		a.accept();		//to click the Ok button of the alert box
		
		WebElement firstname=driver.findElement(By.xpath("//input[@name=\"firstname\"]"));
		firstname.sendKeys("stina");
		
		WebElement lastname=driver.findElement(By.xpath("//input[@name=\"lastname\"]"));
		lastname.sendKeys("mariya");
		
		WebElement submit=driver.findElement(By.xpath("//input[@value=\"Submit\"]"));
		submit.click();
		
		System.out.println("Login successful");
	}
	
//	@After
//	public void teardown()
//	{
//		driver.quit();
//	}
}
