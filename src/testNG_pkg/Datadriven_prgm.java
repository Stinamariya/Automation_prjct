package testNG_pkg;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven_prgm {

	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login() throws Exception
	{
		FileInputStream f=new FileInputStream("C:\\Users\\pauln\\Downloads\\Login details.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);		//XSSFWorkbook  - to open the workbook
		XSSFSheet sh=wb.getSheet("Login");		//Redirect to a specific sheet  //XSSFSheet  - stores the sheet details
		int rowcount=sh.getLastRowNum();		//row count
		
		for(int i=2;i<=rowcount;i++)
		{
			String username=sh.getRow(i).getCell(1).getStringCellValue();
			String password=sh.getRow(i).getCell(2).getStringCellValue();
			
			System.out.println("username="+username);
			System.out.println("password="+password);
			
			driver.navigate().refresh();		//to refresh the page 
			
			driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(username);
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
			
			
			String expurl="https://practicetestautomation.com/logged-in-successfully/";
			String actualurl=driver.getCurrentUrl();
			
			if(expurl.equals(actualurl))
			{
				System.out.println("Login successful");
			}else
			{
				System.out.println("Login failed");
			}
			
			
			
			
			
//to write into the excel file using code. here it write the result of the login as pass or fail in to the corresponding excel sheet. 
			
//			XSSFCell cell=sh.getRow(i).createCell(3);
//			if(expurl.equals(actualurl))
//			{
//				System.out.println("Login successful");
//				cell.setCellValue("Pass");
//			}else
//			{
//				System.out.println("Login failed");
//				cell.setCellValue("Fail");
//			}
//			
//			FileOutputStream outputstream=new FileOutputStream("C:\\\\Users\\\\pauln\\\\Downloads\\\\Login details.xlsx");
//			wb.write(outputstream);
		}
	}
	
}
