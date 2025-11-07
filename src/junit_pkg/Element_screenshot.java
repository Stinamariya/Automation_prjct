package junit_pkg;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class Element_screenshot {

	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenshot() throws Exception
	{
		WebElement btn=driver.findElement(By.xpath("//button[@name=\"login\"]"));
		File s1=btn.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1,new File("./Screenshots/loginbtn.png"));
		System.out.print("Screenshot saved successfully");
	
	
	}
}
