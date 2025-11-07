package testNG_pkg;

import org.testng.annotations.Test;

public class InvocationCount_prgm {

	
	@Test(priority=2, invocationCount=2)		//by using invocationCount=2, abc will be print 2 times
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test
	public void pqr()
	{
		System.out.println("pqr method");
	}
}
