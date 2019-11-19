package tests;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {
	
	@Parameters({"username", "password", "browser"})
	@Test(groups = {"signIn"})
	public static void signIn(String username, String password, String browser) {
		WebDriver driver;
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
		
		try {
			driver.findElement(By.className("menuContainer"));
		} catch(NoSuchElementException e) {
			throw new AssertionError("Invalid login credentials");
		} finally {
			driver.quit();
		}
	}
}
