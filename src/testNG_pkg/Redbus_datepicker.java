package testNG_pkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Redbus_datepicker {

	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
	}

	@Test
	public void date() throws Exception {
		Thread.sleep(2000);
		WebElement date = driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[1]"));
		date.click();
		Thread.sleep(2000);

		datepick("December 2025", "10");
	}

	private void datepick(String expmonth, String expdate) throws Exception {
		while (true) {
			WebElement txt = driver.findElement(By.xpath("//div[contains(@class,'monthYearHolidayWrap')]/p[contains(@class,'monthYear')]"));
			String month = txt.getText();
			System.out.println(month);

			if (month.equals(expmonth)) {
				break;
			} else {
				WebElement arrow = driver.findElement(By.xpath("//i[contains(@class,'icon-arrow') and contains(@class,'right')]"));
				arrow.click();
			}
		}
		Thread.sleep(2000);

		
		WebElement date=driver.findElement(By.xpath("//div[contains(@aria-label,'December 10')]"));
		date.click();
	}
}
