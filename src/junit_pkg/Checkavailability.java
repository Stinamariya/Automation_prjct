package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkavailability {

	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display()
	{
		WebElement check=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input"));
		String expectedtext="Check availability";
		String actualtext=check.getDomAttribute("value");
		System.out.println(actualtext);
		if(expectedtext.equals(actualtext))
		{
			System.out.println("Matching");
		}else
		{
			System.out.println("Not matching");
		}
	}
}
