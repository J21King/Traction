package tests;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {
	
	@Parameters({"username", "password"})
	@Test(groups = {"signIn"})
	public static void signIn(String username, String password) {
		
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\..\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://dfeqa.tractionguest.ca/#/Login");
		LoginPage loginPage = new LoginPage(driver);
		
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
		loginPage.submit();
		
		try {
			driver.findElement(By.className("menuContainer"));
		} catch(NoSuchElementException e) {
			throw new AssertionError("Invalid login credentials");
		} finally {
			driver.quit();
		}
	}
}
