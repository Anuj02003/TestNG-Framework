package Annotations;
                                            // Annotations --> Before Class,  After Class
                   // Test Case -> 1) login (@BeforeClass),  2) Search (@Test),  3) Advanced Search (@Test),  4) logout (@AfterClass)  

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BeforeClass_AfterClass {
	
	@BeforeClass                                                                 // runs once before class
	void login() {
		System.out.println("This is Login");
	}
	
	@AfterClass                                                                 // runs once after class
	void logout() {
		System.out.println("This is Logout");
	}
	
	@Test(priority = 1)
	void search() {
		System.out.println("This is Search");
	}
	
	@Test(priority = 2)
	void advancedsearch() {
		System.out.println("This is Advanced Search");
	}

}
