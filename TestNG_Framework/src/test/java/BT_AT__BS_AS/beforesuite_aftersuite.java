package BT_AT__BS_AS;
                                                 // Annotations --> Before Suite,  After Suite
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class beforesuite_aftersuite {
	
	@Test
	void pqr() {
		System.out.println(" This is pqr from suite");
	}
	
	@BeforeSuite                                                                // runs before entire test suite  
	void bs() {
		System.out.println("This is Beforesuite method....");
	}
	
	@AfterSuite                                                                  // runs after entire test suite  
	void as() {
		System.out.println("This is Aftersuite method....");
	}
}
