package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LocationsPage;

public class DeleteLocationTest extends TestDriver {
	
	@Parameters({"lobbyname"})
	@Test(groups = {"tests"})
	public void deleteLocation(String lobbyName) throws InterruptedException {
		boolean deletedSuccessfully = false;
		
		LocationsPage locationPage = new LocationsPage(driver);
		
		locationPage.isLocationListVisible();
		List<WebElement> list = driver.findElements(By.xpath("//li[contains(@ng-repeat,'location in locations')]"));
		for(WebElement location : list) {
			if(location.findElement(By.cssSelector("div[class='truncate notranslate ng-binding']")).getText().equals(lobbyName + "_Edited")) {
				locationPage.deleteLocation(location);
				deletedSuccessfully=true;
				
				Thread.sleep(2000);
				List<WebElement> sublist = driver.findElements(By.cssSelector("div[class='truncate notranslate ng-binding']"));
				for(WebElement sublocation : sublist) {
					if(sublocation.getText().equals(lobbyName + "_Edited")) deletedSuccessfully=false;
					break;
				}
		
				Assert.assertTrue(deletedSuccessfully, "Location was not deleted");
				break;
			}
		}
		
		Assert.assertTrue(deletedSuccessfully, "Location to be deleted does not exist");
	}
}
