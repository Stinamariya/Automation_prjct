package testNG_pkg;

//import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker_prgm2 {

	
//	ChromeDriver driver;
//	
//	@BeforeTest
//	public void setup() 
//	{
//		driver=new ChromeDriver();
//		driver.get("https://www.trivago.in/");
//		driver.manage().window().maximize();
//	}
//	
//	@Test
//	public void date() throws Exception
//	{
//		Thread.sleep(4000);
//		WebElement date=driver.findElement(By.xpath("//button[@data-testid=\"search-form-calendar\"]"));
//		date.click();
//		System.out.println("Date picker opened successfully");
//		
//		Thread.sleep(2000);
//		
//		datepick("April 2026","10");
//	}
//
//	private void datepick(String expmonth, String expdate) {
//		while(true)
//		{
//			WebElement txt=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[2]/div/div/div[1]/h3"));
//			String month=txt.getText();
//			System.out.println(month);
//			
//			
//			if(expmonth.equals(month))
//			{
//				break;
//			}
//			else
//			{
//				WebElement arrow=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[2]/div/button[2]"));
//				arrow.click();
//				System.out.println("arrow clicked successfully");
//			}
//		}
//		
//		WebElement checkin=driver.findElement(By.xpath("//*[@id=\"overlay-root\"]/div/section/main/div/div/div/div[2]/div[7]/div/button[12]/time"));
//		checkin.click();
//		
//		WebElement checkout=driver.findElement(By.xpath("//*[@id=\"overlay-root\"]/div/section/main/div/div/div/div[2]/div[7]/div/button[14]/time"));
//		checkout.click();
//
//		
//	}
//}

	
	
	
	
	
	
		ChromeDriver driver;

		@BeforeTest
		public void setup()
		{
			driver = new ChromeDriver();
			driver.get("https://www.trivago.in/");
			driver.manage().window().maximize();
		}
		
		@Test
		public void date() throws Exception
		{
			Thread.sleep(3000);
			 
			 WebElement picker=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[1]/fieldset/button/span/span[2]/span[2]"));
			 picker.click();
			 Thread.sleep(3000);		 
			 WebElement txt = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div/div[1]/h3"));
			 System.out.println(txt.getText());
			 
			 datepick("October 2026", "25");
		}

			
		private void datepick(String expmonth, String expdate) throws Exception 
		{
			while (true) 
			{
				WebElement txt = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div/div[1]/h3"));
				String month = txt.getText();
				

				if (month.equalsIgnoreCase(expmonth)) 
				{
					break;
				} else 
				{
					WebElement arrow = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/button[2]"));
					arrow.click(); // clicks the next button to move to the next months
					
				}
			}
			Thread.sleep(3000);

			driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div/div[1]/div[2]/button[28]/time")).click();
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div/div[2]/div[2]/button[7]/time")).click();
			Thread.sleep(3000);
			
			WebElement apply=driver.findElement(By.xpath("//button[@data-testid='guest-selector-apply']"));
			apply.click();
			Thread.sleep(3000);
			
			WebElement search=driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/button/span/span[1]"));
			search.click();
//			Thread.sleep(3000);

			
			}
		
//		@AfterTest
//		public void tearDown() {
//			driver.quit();
//		}
	}