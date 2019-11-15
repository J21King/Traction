package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LocationsPage extends PageObject {
	
	@FindBy(xpath = "//button[contains(@lx-tooltip,'Add Location')]")
	private WebElement addLocationButton;
	
	@FindBy(xpath = "//input[contains(@ng-model,'createDialog.name')]")
	private WebElement inputLocationName;
	
	@FindBy(xpath = "//button[contains(@ng-click,'save()')]")
	private WebElement submitLocation;
	
	public LocationsPage(WebDriver driver) {
		super(driver);
	}
	
	public void addLocation() {
		addLocationButton.click();
	}
	
	public void enterLocationName(String name) {
		this.inputLocationName.clear();
		this.inputLocationName.sendKeys(name);
	}
	
	public void addNewLocation() {
		submitLocation.click();
	}
}
