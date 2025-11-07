package junit_pkg;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;		//@Test -> ctrl+space bar ->select juint(not jupitar)

public class Annotations_prgm {

	@BeforeClass
	public static void mthd1()
	{
		System.out.println("Beforeclass Annotation");
	}
	
	
	@Before
	public void mthd2()
	{
		System.out.println("Before Annotation");
	}
	
	
	@Test
	public void mthd3()
	{
		System.out.println("@Test 1");
	}
	
	@Test
	public void mthd4()
	{
		System.out.println("@Test 2");
	}
	
	
	@After
	public void mthd5()
	{
		System.out.println("After Annotation");
	}
	
	
	@AfterClass
	public static void mthd6()
	{
		System.out.println("AfterClass Annotation");
	}
}
