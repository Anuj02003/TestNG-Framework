package Annotations;
                                                   // All Annotations

import org.testng.annotations.*;


public class AllAnnotations {
	         
	@BeforeSuite                                                                        // runs before entire test suite  
	void bs() {
		System.out.println("This is Before suite method....");
	}
	
	@AfterSuite                                                                       // runs after entire test suite  
	void as() {
		System.out.println("This is After suite method....");
	}


	@BeforeTest                                                                   // runs before <test> tag in xml   
	void bt() {
		System.out.println("  This is Before test method...");
	}
	
	@AfterTest                                                                    // runs after <test> tag in xml   
	void at() {
		System.out.println("  This is After test method...");
	}

	@BeforeClass                                                                 // runs once before class
	void bc() {
		System.out.println("   This is Before class method..");
	}
	
	@AfterClass                                                                 // runs once after class
	void ac() {
		System.out.println("   This is After class method..");
	}

	@BeforeMethod                                                              // runs before each test method
	void bm() {
		System.out.println("    This is Before method.");
	}
	
	@AfterMethod                                                             // runs after each test method
	void am() {
		System.out.println("    This is After method.");
	}
	

	@Test(priority = 1)
	void tm1() {
		System.out.println("      This is Test Method1");
	}
	
	@Test(priority = 2)
	void tm2(){
		System.out.println("      This is Test Method2");
		
	}
	
	

}
