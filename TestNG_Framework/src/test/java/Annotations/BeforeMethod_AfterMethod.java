package Annotations;
                                                   // Annotations --> Before Method,  After Method
           // Test Case -> 1) login (@BeforeMethod),  2) Search (@Test),  3) logout (@AfterMethod),  4) login,  5) Advanced Search (@Test),  6) Logout  

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BeforeMethod_AfterMethod {
	

	@BeforeMethod                                                        // runs before each test method
	void login() {
		System.out.println("This is Login..");
	}
	
	@AfterMethod                                                        // runs after each test method
	void logout() {
		System.out.println("This is Logout");
	}
	
	@Test(priority = 1)
	void search() {
		System.out.println("This is Search");
	}
	
	@Test(priority = 2)
	void advancedsearch(){
		System.out.println("This is Advanced Search");
		
	}

}
