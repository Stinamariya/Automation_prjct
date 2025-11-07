package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void titleverification()
	{
		String actualtitle=driver.getTitle();
		System.out.println(actualtitle);
		String expectedtitle="Facebook – log in or sign up";
		if(actualtitle.equals(expectedtitle))
		{
			System.out.println("Title matched");
		}else
		{
			System.out.println("Not matched");
		}
	}
	
	
	
	@After
	public void teardown()
	{
		driver.quit();
	}
	
}
