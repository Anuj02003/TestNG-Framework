package Assertions;
                                                // how assertion will work / how to use
import org.testng.Assert;
import org.testng.annotations.Test;

public class example {
	
	@Test
	void testTitle() {
		
		String exp_title = "Opencart";
		String act_title = "Openshot";
		
		/*
		if(exp_title.equals(act_title)) {
			System.out.println("test passed");
		}
		else {
			System.out.println("test failed");
		}
		*/
		
		// 1st method
		//Assert.assertEquals(exp_title, act_title);                                // it compares 2 values
		
		//2nd method
		
		if(exp_title.equals(act_title)) {
			System.out.println("test passed");
			Assert.assertTrue(true);
		}
		else {
			System.out.println("test failed");
			Assert.assertTrue(false);
		}
		
	}

}
