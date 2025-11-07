package testNG_pkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations_prgm {

	
	@BeforeTest
	public void setup()
	{
		System.out.println("Beforetest method");
	}
	
	@BeforeMethod
	public void display()
	{
		System.out.println("Beforemethod content");
	}
	
	@Test
	public void test1()
	{
		System.out.println("Test 1 method");
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test 2 method");
	}
	
	@Test
	public void test3()
	{
		System.out.println("Test 3 method");
	}
	
	@AfterMethod
	public void display2()
	{
		System.out.println("Aftermethod content");
	}
	
	@AfterTest
	public void teardown()
	{
		System.out.println("Aftertest");
	}
}
