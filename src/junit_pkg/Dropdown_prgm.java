package junit_pkg;

import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_prgm {

	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dropdownmthd()
	{
		
		WebElement day=driver.findElement(By.xpath("//select[@class=\"day\"]"));
		Select se=new Select(day);
		//se.selectByIndex(3);
		//se.selectByValue("05");
		se.selectByVisibleText("10");
		
		WebElement month=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[2]"));
		Select se1=new Select(month);
		se1.selectByIndex(4);
		
		WebElement year=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[3]"));
		Select se2=new Select(year);
		se2.selectByValue("2002");
		
	}
}
