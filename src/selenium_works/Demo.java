package selenium_works;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {
		
		 ChromeDriver driver=new ChromeDriver();			//to open browser
		 driver.get("https://www.google.com/");	
		 String actualTitle=driver.getTitle();		//to retrieves the page title
		 System.out.println(actualTitle);
		 String ExpectedTitle="Google";
		 
		 if(actualTitle.equals(ExpectedTitle))		//if(actualTitle.equalsIgnore(ExpectedTitle))
		 {
			 System.out.println("Title matched");
		 }else
		 {
			 System.out.println("Not matched");
		 }
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		// driver.close();		//closes the current browser window
		 driver.quit();		//close all the browser windows or tabs open
		 

	}

}
