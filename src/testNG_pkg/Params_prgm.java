package testNG_pkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Params_prgm {

	@Parameters("s")
	@Test
	public void display(String s) {
		System.out.println(s);
	}

}
