package junit_pkg;

import java.io.File;
import java.io.IOException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Rediff_screenshot {

	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenshot() throws Exception
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("C:\\Users\\pauln\\OneDrive\\Desktop\\SELENIUM WORKS\\Screenshot\\redifflogin.png"));
		System.out.println("Screenshot saved successfully");
		
		
		WebElement female=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]/input"));
		female.click();
		Thread.sleep(1000);
		
		if(female.isSelected())
		{
			System.out.println("Female radio button is selected");
		}else
		{
			System.out.println("Female radio button is not selected");
		}
		
	}
	
	@After
	public void teardown()
	{
		driver.quit();
	}
}
