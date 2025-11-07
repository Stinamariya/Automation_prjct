package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_prgm_eg {

	
	ChromeDriver driver;
	
	@Before
	public void setu()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void display() throws InterruptedException
	{
		WebElement alertbtn=driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
		alertbtn.click();
		Thread.sleep(2000);
		
		Alert a=driver.switchTo().alert();
		String text1=a.getText();
		a.accept();
		
		WebElement okcancel =driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
		okcancel.click();
		
		WebElement alertbtn2 =driver.findElement(By.xpath("//*[@id=\"CancelTab\"]/button"));
		alertbtn2.click();
		Thread.sleep(2000);
		
		Alert b=driver.switchTo().alert();
		b.dismiss();
		
		
		WebElement alerttextbox =driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a"));
		alerttextbox.click();
		
		WebElement alertbtn3 =driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button"));
		alertbtn3.click();
		Thread.sleep(2000);
		
		Alert c=driver.switchTo().alert();
		c.sendKeys("Stinamariya");
		c.accept();
	}
}
