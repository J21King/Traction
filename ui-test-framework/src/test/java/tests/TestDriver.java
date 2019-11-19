package tests;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import pages.LoginPage;

public abstract class TestDriver {
	protected static WebDriver driver;
	
	@Parameters({"username", "password", "browser"})
	@BeforeClass
	public static void setup(String username, String password, String browser) {
		switch(browser) {
			case "Chrome":
				System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\..\\chromedriver.exe");
				driver = new ChromeDriver();
				break;
			case "Firefox":
				System.setProperty("webdriver.gecko.driver", System.getProperty("user.dir") + "\\..\\geckodriver.exe");
				driver = new FirefoxDriver();
				break;
			default:
				throw new AssertionError("Invalid browser selection");
		}
		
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
