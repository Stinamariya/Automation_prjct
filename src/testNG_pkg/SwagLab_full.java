package testNG_pkg;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SwagLab_full {

	ChromeDriver driver;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void login() throws Exception {

		FileInputStream f = new FileInputStream("C:\\Users\\pauln\\Downloads\\swaglab login.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(f);
		XSSFSheet sh = wb.getSheet("login");
		int rowcount = sh.getLastRowNum();

		for (int i = 1; i <= rowcount; i++) {
			String username = sh.getRow(i).getCell(0).getStringCellValue();
			String password = sh.getRow(i).getCell(1).getStringCellValue();

			System.out.println("username=" + username);
			System.out.println("password=" + password);

			driver.navigate().refresh();

			driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
			Thread.sleep(2000);

			String expurl = "https://www.saucedemo.com/inventory.html";
			String actualurl = driver.getCurrentUrl();

			if (expurl.equals(actualurl)) {
				System.out.println("Login successful");

				String title = driver.getTitle();
				System.out.println("Page title:" + title);
				Thread.sleep(2000);

				WebElement dropdownbtn = driver
						.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));
				Select se = new Select(dropdownbtn);
				se.selectByIndex(2);
				Thread.sleep(2000);

				WebElement addcart = driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]"));
				addcart.click();
				System.out.println("Item added successfully");
				Thread.sleep(2000);

				WebElement carticon = driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
				carticon.click();
				Thread.sleep(2000);

				WebElement checkout = driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
				checkout.click();
				Thread.sleep(2000);

				WebElement fname = driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
				fname.sendKeys("abc");
				Thread.sleep(2000);

				WebElement lname = driver.findElement(By.xpath("//*[@id=\"last-name\"]"));
				lname.sendKeys("sdf");
				Thread.sleep(2000);

				WebElement pstcode = driver.findElement(By.xpath("//*[@id=\"postal-code\"]"));
				pstcode.sendKeys("1234");
				Thread.sleep(2000);

				WebElement continuebtn = driver.findElement(By.xpath("//*[@id=\"continue\"]"));
				continuebtn.click();
				Thread.sleep(2000);

				WebElement finish = driver.findElement(By.xpath("//*[@id=\"finish\"]"));
				finish.click();
				Thread.sleep(2000);

				File s = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(s,
						new File("C:\\Users\\pauln\\OneDrive\\Desktop\\SELENIUM WORKS\\Screenshot\\swaglab.png"));
				System.out.println("Screenshot saved successfully");
				Thread.sleep(2000);

				WebElement homebtn = driver.findElement(By.xpath("//*[@id=\"back-to-products\"]"));
				homebtn.click();
				Thread.sleep(2000);

				WebElement btn = driver.findElement(By.xpath("//*[@id=\"react-burger-menu-btn\"]"));
				btn.click();
				Thread.sleep(2000);

				WebElement logout = driver.findElement(By.xpath("//a[contains(text(),'Logout')]"));
				logout.click();
				System.out.println("Logout successfully");

			} else {
				System.out.println("Login failed");
			}
		}

	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
