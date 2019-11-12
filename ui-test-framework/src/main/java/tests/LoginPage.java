package tests;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {
	
	@FindBy(tagName = "input#username")
	private WebElement username;
	
	@FindBy(tagName = "pword")
	private WebElement password;
	
	@FindBy(id="btn")
    private WebElement submitButton;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		assertTrue(username.isDisplayed() && password.isDisplayed());
	}
	
	public void enterUsername(String name) {
		this.username.clear();
		this.username.sendKeys(name);
	}
	
	public void enterPassword(String pass) {
		this.password.clear();
		this.password.sendKeys(pass);
	}
	
	public void submit() {
		submitButton.click();
	}
}
