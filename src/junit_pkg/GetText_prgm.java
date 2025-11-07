package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText_prgm {

ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display()
	{
		WebElement heading=driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/div/div[1]/h2"));		//to get xpath --> inspect -locate the line -right click -copy -xpath
		System.out.println(heading.getText());
		
	
	}
	
}
