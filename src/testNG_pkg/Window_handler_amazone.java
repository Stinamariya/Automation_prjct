package testNG_pkg;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Window_handler_amazone {

	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
	}
	
	@Test
	public void log()
	{
		WebElement bt1=driver.findElement(By.xpath("//*[@id=\"tabButton\"]"));
		bt1.click();
		
		ArrayList<String>windowdetails=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windowdetails.get(1));
		WebElement text=driver.findElement(By .xpath("//*[@id=\"sampleHeading\"]"));
		System.out.println(text.getText());
		
		
		
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
