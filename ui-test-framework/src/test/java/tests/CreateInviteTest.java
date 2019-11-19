package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.InviteDetailsPage;
import pages.LocationsPage;

public class CreateInviteTest extends TestDriver {
	@Parameters({"lobbyname"})
	@Test(groups = {"tests"})
	public void singleGuestInvite(String lobbyName) throws InterruptedException {
		LocationsPage locationPage = new LocationsPage(driver);
		
		locationPage.isLocationListVisible();
		List<WebElement> list = driver.findElements(By.xpath("//li[contains(@ng-repeat,'location in locations')]"));
		for(WebElement location : list) {
			if(location.findElement(By.cssSelector("div[class='truncate notranslate ng-binding']")).getText().equals(lobbyName + "_Edited")) {
				locationPage.createInvite(location);
				
				InviteDetailsPage detailsPage = new InviteDetailsPage(driver);
				detailsPage.input("test@gmail.com","test","user");
				detailsPage.save();
				
				Thread.sleep(2000);

				location.click();
				detailsPage.switchTab();

				List<WebElement> usernameList = driver.findElements(By.xpath("//a[contains(@class,'clean-link')][text()='test user']"));
				List<WebElement> emailList = driver.findElements(By.xpath("//div[contains(@class,'tc-guest-theme')][text()='test@gmail.com']"));
				Assert.assertTrue(usernameList.size()>0 && emailList.size()>0, "Invite was not created properly");
				break;
			}
		}
		
	}
	
	@Test(groups = {"tests"}) 
	public void bulkGuestInvite() throws InterruptedException {
		InviteDetailsPage detailsPage = new InviteDetailsPage(driver);
		detailsPage.createBulkInvite();
		detailsPage.inputFile(System.getProperty("user.dir") + "\\src\\test\\resources\\invited_guests_testfile.csv");
		detailsPage.upload();
		
		detailsPage.updateFilter();
		List<WebElement> usernameList = driver.findElements(By.xpath("//a[contains(@class,'clean-link')][text()='bulk1 testuser' or text()='bulk2 testuser']"));
		List<WebElement> emailList = driver.findElements(By.xpath("//div[contains(@class,'tc-guest-theme')][text()='bulk1user@hotmail.com' or text()='bulk2user@gmail.com']"));
				
		Assert.assertTrue(usernameList.size()>1 && emailList.size()>1, "Invite was not created properly");
	}
}
