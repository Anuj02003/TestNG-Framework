package Assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assertion {
	
	@Test
	void test() {
		
		//Assert.assertEquals("xyz", "xyz");                            // it compares 2 values (passed)
		//Assert.assertEquals(123, 456);                                // (failed)
		//Assert.assertEquals("abc", 123);                              // (failed)
		//Assert.assertEquals("123",123);                               // (failed)
		
		//Assert.assertNotEquals(123, 123);                               // (failed)
		//Assert.assertNotEquals(123, 345);                               // (passed)
		
		//Assert.assertTrue(true);                                         // (paased)
		//Assert.assertTrue(false);                                        // (failed)
		//Assert.assertTrue(1==2);                                         // (failed)
		//Assert.assertTrue(1==1);                                         // (passed)
		
		//Assert.assertFalse(1==2);                                         // (passed)
		//Assert.assertFalse(1==1);                                        // (failed)
		
		Assert.fail();                                                     // to fail test method
		
	}

}
