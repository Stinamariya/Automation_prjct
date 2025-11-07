package testNG_pkg;

import org.testng.annotations.Test;

public class Priority_prgm2 {

	
	@Test(priority=2)
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test(priority=3)
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test(priority=1)
	public void pqr()
	{
		System.out.println("pqr method");
	}
}
