package testNG_pkg;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {

	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}

	@Test
	public void date() throws Exception {
		WebElement datetxt = driver.findElement(By.xpath("//*[@id=\"datepicker2\"]"));
		datetxt.sendKeys("20/10/2025");
		Thread.sleep(2000);

		WebElement date = driver.findElement(By.xpath("//*[@id=\"datepicker1\"]"));
		date.click();

		datePick("August 2026", "15");
	}

	private void datePick(String expmonth, String expdate) {
		
		while(true) {
		WebElement txt=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div"));
		String month=txt.getText();
		
		
		
			if(expmonth.equalsIgnoreCase(month))
				{
					break;
				}
				else
				{
					WebElement arrow=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span"));
					arrow.click();		//click the next button to move to the next month
				}
		}
		
		//select date
		
		List<WebElement>date=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));		////*[@id="ui-datepicker-div"]/table/tbody/tr[3]/td[4]/a  - to get the xpath of all 31 date's remove tr[3] and td[4]. then we get 1 of 31 in inspect
		
		for(WebElement d:date)
		{
			String datetext=d.getText();
			System.out.println(datetext);
			if(datetext.equals(expdate))
			{
				d.click();
				System.out.println("Date selected");
				break;
			}
		}
		
	}

//	@AfterTest
//	public void teardown()
//	{
//		driver.quit();
//	}
}
