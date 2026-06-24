package Assertions;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assertion {
	

	@Test
	void test() {
		System.out.println("First test");
		System.out.println("Second test");
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("abc", "def");
		
		System.out.println("Third test");
		System.out.println("Fourth test");
		
		sa.assertAll();
		
	}

}
