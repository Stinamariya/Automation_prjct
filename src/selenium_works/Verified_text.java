package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Verified_text {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");	
		driver.manage().window().maximize();		//to maximize the window
		String src=driver.getPageSource();		//to get the source code
		String expectedText="Google";
		
		if(src.contains(expectedText))
		{
			System.out.println("Text is present");
		}else
		{
			System.out.println("Text is not present");
		}
		
		driver.quit();
		

	}

}
