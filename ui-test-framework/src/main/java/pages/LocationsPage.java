package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocationsPage extends PageObject {
	
	WebDriverWait wait = new WebDriverWait(driver, 10);
	
	@FindBy(xpath = "//button[contains(@lx-tooltip,'Add Location')]")
	private WebElement addLocationButton;
	
	@FindBy(className = "layout-sidebar_primary")
	protected WebElement locationsList;
	
	@FindBy(xpath = "//input[contains(@ng-model,'createDialog.name')]")
	private WebElement inputLocationName;
	
	@FindBy(xpath = "//button[contains(@ng-click,'save()')]")
	private WebElement submitLocation;
		
	public LocationsPage(WebDriver driver) {
		super(driver);
		HomePage homePage = new HomePage(driver);
		homePage.clickLocations();
	}
	
	public void addLocation() {
		wait.until(ExpectedConditions.elementToBeClickable(addLocationButton));
		addLocationButton.click();
	}
	
	public void enterLocationName(String name) {
		this.inputLocationName.clear();
		this.inputLocationName.sendKeys(name);
	}
	
	public void addNewLocation() {
		wait.until(ExpectedConditions.elementToBeClickable(submitLocation));
		submitLocation.click();
	}
	
	public void deleteLocation(WebElement location) throws InterruptedException {
		Actions action = new Actions(driver);
		action.moveToElement(location);
		WebElement deleteButton = location.findElement(By.cssSelector("i[class*='mdi-delete']"));
		action.moveToElement(deleteButton);
		action.click().perform();
		
		Thread.sleep(2000);
		WebElement confirmDelete = driver.findElement(By.xpath("//button[contains(text(),'Delete')]"));
		confirmDelete.click();
	}
	
	public void createInvite(WebElement location) throws InterruptedException {
		Actions action = new Actions(driver);
		action.moveToElement(location);
		WebElement inviteButton = location.findElement(By.cssSelector("i[class*='mdi-account-plus']"));
		action.moveToElement(inviteButton);
		action.click().perform();
	}
	
	public void isLocationListVisible() {
		wait.until(ExpectedConditions.visibilityOf(locationsList));
	}
}
