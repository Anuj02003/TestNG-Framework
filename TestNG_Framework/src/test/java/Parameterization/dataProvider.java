package Parameterization;
                       // Data driven testing using @DataProvider annotation (run test data repeatedly with diff. input) without using looping statements

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class dataProvider {
	
	WebDriver driver;
	
	@BeforeClass
	void setup(){
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test(dataProvider = "dp")
	void testlogin(String email, String pwd) throws InterruptedException {
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		Thread.sleep(2000);
		
		boolean status = driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();         // to verify my account page is displayed or not
		
		if(status==true) {
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			Assert.assertTrue(true);
		}
		else {
			Assert.fail();
		}
		
	}
	
	
    @AfterClass
	void tearDown(){
    	
    	driver.close();
		
	}
    
    @DataProvider(name = "dp", indices = {0,1})                                                                       // creation and returning data
    Object[][] loginData() {                                                                                         // 2 dimensional array data
    	
    	Object data[][]= {
    		              	{"max.378214@gmail.com", "test@123"},
    		             	{"xyz@gmail.com", "test@023"},
    			            {"john@gmail.com", "test@123"},
    			            {"pavanol123@gmail.com", "test@123"},
    		             	{"johncanedy@gmail.com", "test"},
    			
    	                 };
    	return data;
    	
    }
    

}
