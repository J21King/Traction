package tests;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

public abstract class TestDriver {
	protected static WebDriver driver;
	
	@BeforeClass
	public static void setup() {
		System.setProperty("webdriver.chrome.driver","C:\\cygwin64\\home\\jeffrey.king\\eclipse-mc\\Traction\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	
	@AfterTest
	public void cleanup() {
		driver.manage().deleteAllCookies();
	}
	
	@AfterClass
	public static void teardown() {
		driver.close();
	}
}
