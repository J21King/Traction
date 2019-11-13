package tests;

import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginPageTest extends TestDriver {
	
	@Test
	public void signIn() {
		driver.get("https://dfeqa.tractionguest.ca/#/Login");
		
		LoginPage loginPage = new LoginPage(driver);
		
		loginPage.enterUsername("qatractionguest+demo@gmail.com");
		loginPage.enterPassword("temp0R@ry");
		loginPage.submit();
		
		//assertTrue(login was successful)
	}
}
