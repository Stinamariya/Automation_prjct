package junit_pkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecode_fb {

	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		List<WebElement>li=driver.findElements(By.tagName("a"));
		System.out.println("no of links available"+li.size());
		
		int linkcount=li.size();
		System.out.println(linkcount);
		if(linkcount==30)
		{
			System.out.println("matching");
		}
		else
		{
			System.out.println("not matching");
		}
		
		for(WebElement e:li)
		{
			String link=e.getDomAttribute("href");
			System.out.println(link);
			//String linktxt=e.getText();
			//System.out.println(link+"-----"+linktxt);
			verify(link);
		}
	
	
	}

	private void verify(String link) {
		try
		{
			URI obj=new URI(link);
			HttpURLConnection con=(HttpURLConnection)obj.toURL().openConnection();
			if(con.getResponseCode()==200)
			{
				System.out.println("Success response code"+link);
			}
			else if(con.getResponseCode()==404)
			{
				System.out.println("broken link"+link);
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}
