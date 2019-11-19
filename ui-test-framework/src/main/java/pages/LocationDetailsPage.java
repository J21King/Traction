package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocationDetailsPage extends PageObject {
	
	WebDriverWait wait = new WebDriverWait(driver, 10);

	@FindBy(className = "mdi-arrow-left")
	private WebElement backButton;
	
	@FindBy(xpath = "//button[contains(@ng-click,'saveLocation()')]")
	private WebElement saveButton;
	
	@FindBy(xpath = "//input[contains(@ng-model,'locationDetails.name')]")
	private WebElement nameInput;
	
	@FindBy(xpath = "//input[contains(@ng-model,'locationDetails.location_preference.address')]")
	private WebElement addressInput;
	
	@FindBy(className = "notification__content")
	private WebElement savedNotification;
	
	public LocationDetailsPage(WebDriver driver) {
		super(driver);
	}
	
	public void clickBack() {
		wait.until(ExpectedConditions.elementToBeClickable(backButton));
		backButton.click();
	}
	
	public void clickSave() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();
		wait.until(ExpectedConditions.visibilityOf(savedNotification));
	}
	
	public void editUsername(String name) {
		wait.until(ExpectedConditions.visibilityOf(nameInput));
		this.nameInput.clear();
		this.nameInput.sendKeys(name);
	}
	
	public void editAddress(String address) {
		wait.until(ExpectedConditions.visibilityOf(addressInput));
		this.addressInput.clear();
		this.addressInput.sendKeys(address);
	}
}
