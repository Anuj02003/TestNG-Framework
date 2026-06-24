package BT_AT__BS_AS;
                                            // Annotations --> Before Test
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class beforetest {
	
	@Test
	void abc() {
		System.out.println(" This is abc from Beforetest");
	}
	
	@BeforeTest                                                   // runs before <test> tag in xml          
	void bt() {
		System.out.println("This is Beforetest method..");
	}

}
