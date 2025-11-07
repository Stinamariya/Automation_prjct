package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragandDrop {

	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void draganddrop() throws InterruptedException
	{
		WebElement src=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement des=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		
		Actions act=new Actions(driver);
		act.dragAndDrop(src, des);
		act.perform();
		System.out.println("Drag and drop completed");
		Thread.sleep(2000);
		
		WebElement doubleclk=driver.findElement(By.xpath("//*[@id=\"double-click\"]"));
		act.doubleClick(doubleclk);
		act.perform();
		Thread.sleep(2000);
		
		WebElement hover1=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
		act.moveToElement(hover1);
		act.perform();
		Thread.sleep(2000);
		
		WebElement hover2=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[2]/button"));
		act.moveToElement(hover2);
		act.perform();
		Thread.sleep(2000);
		
		WebElement hover3=driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[3]/button"));
		act.moveToElement(hover3);
		act.perform();
		Thread.sleep(2000);
		
		WebElement clkhold=driver.findElement(By.xpath("//*[@id=\"click-box\"]"));
		act.clickAndHold(clkhold);
		act.perform();
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
