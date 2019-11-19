package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InviteDetailsPage extends PageObject {

	WebDriverWait wait = new WebDriverWait(driver, 10);
	
	@FindBy(xpath = "//span[contains(text(),'Invites')]")
	private WebElement inviteTab;
	
	@FindBy(className = "mdi-account-plus")
	private WebElement singleInvite;
	
	@FindBy(className = "mdi-upload")
	private WebElement bulkInvite;
	
	@FindBy(className = "mdi-filter-variant")
	private WebElement filter;
	
	@FindBy(xpath = "//button[text()='Filter']")
	private WebElement filterButton;
	
	@FindBy(name = "guestEmail")
	private WebElement guestEmail;
	
	@FindBy(xpath = "//input[contains(@ng-model,'invite.first_name')]")
	private WebElement firstName;
	
	@FindBy(xpath = "//input[contains(@ng-model,'invite.last_name')]")
	private WebElement lastName;
	
	@FindBy(xpath = "//button[contains(@ng-click,'createInvitedGuest(false)')]")
	private WebElement saveButton;
	
	@FindBy(className = "input-file__input")
	private WebElement browseBulk;
	
	@FindBy(xpath = "//button[contains(text(),'Upload')]")
	private WebElement uploadButton;
	
	public InviteDetailsPage(WebDriver driver) {
		super(driver);
	}
	
	public void createSingleInvite() {
		singleInvite.click();
	}
	
	public void createBulkInvite() {
		bulkInvite.click();
	}
	
	public void input(String email, String first, String last) {
		this.guestEmail.clear();
		this.guestEmail.sendKeys(email);

		this.firstName.clear();
		this.firstName.sendKeys(first);

		this.lastName.clear();
		this.lastName.sendKeys(last);
	}
	
	public void save() {
		wait.until(ExpectedConditions.elementToBeClickable(saveButton));
		saveButton.click();
	}
	
	public void switchTab() {
		inviteTab.click();
	}
	
	public void inputFile(String filename) {
		browseBulk.sendKeys(filename);
	}
	
	public void upload() {
		uploadButton.click();
	}
	
	public void updateFilter() {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("no-scroll-dialog-896CA939-1902-48FC-892E-FFBF7DF46BE9")));
		filter.click();
		filterButton.click();
	}
}
