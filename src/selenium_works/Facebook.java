package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		
		String expectedTitle="Facebook";
		if(actualTitle.equals(expectedTitle))
		{
			System.out.println("Title matched");
		}else
		{
			System.out.println("Not matched");
		}
		
		
		
		System.out.println();
		
		String src=driver.getPageSource();
		
		String expectedText="Facebook";
		
		if(src.contains(expectedText))
		{
			System.out.println("Text is present");
		}else
		{
			System.out.println("Not present");
		}

		driver.close();
	}
	

}
