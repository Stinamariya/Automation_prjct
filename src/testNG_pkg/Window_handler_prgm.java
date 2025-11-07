package testNG_pkg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Window_handler_prgm {

	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/?zx=1760613172737&no_sw_cr=1");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws Exception 
	{
		String parentwindow=driver.getWindowHandle();		//details of parent window (single window)
		System.out.println("title of google "+ driver.getTitle());
		
		//driver.switchTo().newWindow()(WindowType.WINDOW);
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println(driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		System.out.println(driver.getTitle());
		
		ArrayList<String>windowdetails=new ArrayList<>(driver.getWindowHandles());		//to store all open browser      //window handles in a list
		driver.switchTo().window(windowdetails.get(1));
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		driver.switchTo().window(parentwindow);
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
