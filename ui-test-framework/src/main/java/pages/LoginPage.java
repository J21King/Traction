package pages;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {
	
	@FindBy(id = "username")
	private WebElement usernameField;
	
	@FindBy(id = "pword")
	private WebElement passwordField;
	
	@FindBy(className = "btn--l")
    private WebElement submitButton;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		assertTrue(usernameField.isDisplayed() && passwordField.isDisplayed());
	}
	
	public void enterUsername(String name) {
		this.usernameField.clear();
		this.usernameField.sendKeys(name);
	}
	
	public void enterPassword(String pass) {
		this.passwordField.clear();
		this.passwordField.sendKeys(pass);
	}
	
	public void submit() {
		submitButton.click();
	}
}
