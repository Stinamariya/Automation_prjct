package testNG_pkg;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping_prgm2 {

	
	@BeforeTest(alwaysRun=true)
	public void dispaly()
	{
		System.out.println("Before test method");
	}
	
	@Test(priority=1,groups="sanity")
	public void test1()
	{
		System.out.println("test 1 method");
	}
	
	@Test(priority=3,groups="sanity")
	public void test2()
	{
		System.out.println("test 2 method");
	}
	
	@Test(priority=4,groups="smoke")
	public void test3()
	{
		System.out.println("test 3 method");
	}
	
	@Test(priority=2,groups="smoke")
	public void test4()
	{
		System.out.println("test 4 method");
	}
	
	@Test(priority=5,groups= {"regression","smoke"})
	public void test5()
	{
		System.out.println("test 5 method");
	}
	
	@AfterTest(alwaysRun=true)
	public void teardown()
	{
		System.out.println("After test method");
	}
}
