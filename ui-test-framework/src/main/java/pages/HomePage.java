package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends PageObject {

	@FindBy(id = "MenuLocations")
	private WebElement locationsButton;
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	public void clickLocations() {
		locationsButton.click();
	}
}
