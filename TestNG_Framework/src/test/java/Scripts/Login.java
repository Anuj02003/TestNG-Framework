package Scripts;
                                  // to create test case in tesNG style (open app, login, logout)

import org.testng.annotations.Test;
public class Login {
	
	@Test(priority = 1)                                                  // to execute method, priority to control oeder of execution
	void openapp() {
		System.out.println("Opening Application");
	}
	
	@Test(priority = 2)
	void login() {
		System.out.println("Login to Application");
	}
	
	@Test(priority = 3)
	void logout() {
		System.out.println("Logout from Application");
	}

}
