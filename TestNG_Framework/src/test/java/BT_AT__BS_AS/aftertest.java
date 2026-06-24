package BT_AT__BS_AS;
                                                        // Annotations -->  After Test
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class aftertest {
	
	@Test
	void xyz() {
		System.out.println(" This is xyz from Aftertest");
	}
	
	@AfterTest                                                   // runs after <test> tag in xml   
	void at() {
		System.out.println("This is Aftertest method..");
	}


}
