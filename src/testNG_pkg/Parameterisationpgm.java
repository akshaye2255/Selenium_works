package testNG_pkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisationpgm {
	
	@Parameters("s")
	@Test
	public void test1(String s) {
		System.out.println("test1 mthd");
		System.out.println(s);
	}

}
