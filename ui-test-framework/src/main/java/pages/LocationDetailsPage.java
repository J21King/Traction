package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocationDetailsPage extends PageObject {
	
	@FindBy(className = "mdi-arrow-left")
	private WebElement backButton;
	
	@FindBy(xpath = "//button[contains(@ng-click,'saveLocation()')]")
	private WebElement saveButton;
	
	@FindBy(xpath = "//input[contains(@ng-model,'locationDetails.name')]")
	private WebElement nameInput;
	
	@FindBy(xpath = "//input[contains(@ng-model,'locationDetails.location_preference.address')]")
	private WebElement addressInput;
	
	public LocationDetailsPage(WebDriver driver) {
		super(driver);
	}
	
	public void clickBack() {
		backButton.click();
	}
	
	public void clickSave() {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();
	}
}
