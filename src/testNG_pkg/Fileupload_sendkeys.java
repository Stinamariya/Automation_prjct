package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload_sendkeys {

	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void fileupload()
	{
		WebElement textbox=driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
		textbox.sendKeys("C:\\Users\\pauln\\Downloads\\Interview Questions.pdf");
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
