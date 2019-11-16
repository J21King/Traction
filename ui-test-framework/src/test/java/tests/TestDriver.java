package tests;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import pages.LoginPage;

public abstract class TestDriver {
	protected static WebDriver driver;
	
	@Parameters({"username", "password"})
	@BeforeClass
	public static void setup(String username, String password) {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\..\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://dfeqa.tractionguest.ca/#/Login");
		LoginPage loginPage = new LoginPage(driver);
		
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
		loginPage.submit();	
	}
	
	@AfterClass
	public static void teardown() {
		driver.quit();
	}
}
