package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LocationDetailsPage;
import pages.LocationsPage;

public class EditLocationTest extends TestDriver {

	@Parameters({"lobbyname"})
	@Test(groups = {"tests"})
	public void editLocation(String lobbyName) throws InterruptedException {
		boolean editedSuccessfully = false;
		
		LocationsPage locationPage = new LocationsPage(driver);
		
		locationPage.isLocationListVisible();
		List<WebElement> list = driver.findElements(By.xpath("//li[contains(@ng-repeat,'location in locations')]"));
		for(WebElement location : list) {
			if(location.findElement(By.cssSelector("div[class='truncate notranslate ng-binding']")).getText().equals(lobbyName)) {
				location.click();
				Thread.sleep(2000);

				LocationDetailsPage detailsPage = new LocationDetailsPage(driver);
				
				detailsPage.editUsername(lobbyName + "_Edited");
				detailsPage.editAddress("1234 FooBar St.");
				

				detailsPage.clickSave();
				detailsPage.clickBack();
				
				Thread.sleep(2000);
				List<WebElement> sublist = driver.findElements(By.cssSelector("div[class='truncate notranslate ng-binding']"));
				for(WebElement sublocation : sublist) {
					if(sublocation.getText().equals(lobbyName + "_Edited")) editedSuccessfully=true;
					break;
				}
				
				Assert.assertTrue(editedSuccessfully, "Location was not edited properly");
				break;
			}
		}
		
		Assert.assertTrue(editedSuccessfully, "Location to be edited does not exist");
	}
}
