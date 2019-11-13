package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LocationsPage extends PageObject {
	
	@FindBy(className = "mdi plus")
	private WebElement addLocationButton;
	
	public LocationsPage(WebDriver driver) {
		super(driver);
	}
	
	public void addLocation() {
		addLocationButton.click();
	}
}
