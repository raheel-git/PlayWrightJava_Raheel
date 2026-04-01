package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {
	
	@Test
	public void loginTest1() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		
		test.info("Navigating to Login Page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Adding username");
		loginpage.addUsername("Admin");
		
		test.info("Adding password");
		loginpage.addPassword("admin123");
		
		test.info("Clickng Login button");
		loginpage.clickLoginButton();
		
		test.info("Cheking Home page");
		homepage.clickAdminLink();
		
		test.info("All steps completed");
		
		//loginpage.login("Admin", "admin123");
		
	}
	@Test
	public void loginTest2() {
		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
	}
	
	@Test
	public void loginTest3() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		
		test.info("Navigating to Login Page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Adding username");
		loginpage.addUsername("Admin");
		
		test.info("Adding password");
		loginpage.addPassword("admin123");
		
		test.info("Clickng Login button");
		loginpage.clickLoginButton();
		
//		test.info("Cheking Home page");
//		homepage.clickAdminLink();
	}
}
