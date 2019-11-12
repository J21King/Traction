package tests;

import org.junit.Test;

public class LoginPageTest extends TestDriver {
	
	@Test
	public void signIn() {
		driver.get("https://dfeqa.tractionguest.ca/#/Login");
		
		LoginPage loginPage = new LoginPage(driver);
		
		loginPage.enterUsername("testname");
		loginPage.enterPassword("password");
		loginPage.submit();		
	}
}
