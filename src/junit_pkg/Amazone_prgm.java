package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazone_prgm {

	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_g50zekzm1_e&adgrpid=155259812313&hvpone=&hvptwo=&hvadid=774088017553&hvpos=&hvnetw=g&hvrand=2280031516865754053&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9149272&hvtargid=kwd-29089120&hydadcr=5496_2466962&gad_source=1");
		driver.manage().window().maximize();
	}
	
	@Test
	public void amzon()
	{
		WebElement search=driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
		search.sendKeys("Mobiles");
		
		
		WebElement searchbtn=driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]"));
		//searchbtn.click();
		searchbtn.sendKeys("Mobiles",Keys.ENTER);		//directly click the ENTER key in keyboard
		
		WebElement addcart=driver.findElement(By.xpath("//button[@id=\"a-autoid-3-announce\"]"));
		addcart.click();
		
		WebElement menu=driver.findElement(By.xpath("//a[@href=\"/deals?ref_=nav_cs_gb\"]"));
		menu.click();
		
		
		WebElement cart=driver.findElement(By.xpath("//a[@id='nav-cart']"));
		cart.click();
		
		WebElement signin=driver.findElement(By.xpath("//span[contains(text(),\"Hello, sign in\")]"));
		signin.click();
		
		driver.navigate().back();		//to navigate to back
		
	}
	
}
