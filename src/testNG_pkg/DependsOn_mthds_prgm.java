package testNG_pkg;

import org.testng.annotations.Test;

public class DependsOn_mthds_prgm {

	@Test
	public void reg()
	{
		System.out.println("Registration method");
	}
	
	@Test(dependsOnMethods = "reg",enabled=false)		//by using dependsOnMethod ,it execute the contents in the reg page before login
	public void log()
	{
		System.out.println("Login method");
	}
	
	@Test(dependsOnMethods = {"reg","log"})		//execute reg and log before home
	public void home()
	{
		System.out.println("Home method");
	}
	
}
