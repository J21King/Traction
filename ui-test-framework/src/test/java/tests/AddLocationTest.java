package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LocationDetailsPage;
import pages.LocationsPage;

public class AddLocationTest extends TestDriver {
	
	@Parameters({"lobbyname"})
	@Test(groups = {"tests"})
	public void addLocation(String lobbyName) {
		boolean createdSuccessfully = false;
		
		LocationsPage locationPage = new LocationsPage(driver);
		locationPage.addLocation();
	 
		locationPage.enterLocationName(lobbyName);
		locationPage.addNewLocation();
	  
		LocationDetailsPage detailsPage = new LocationDetailsPage(driver);
		detailsPage.clickBack();
		
		//iterate through all rooms and check if the create one exists
		locationPage.isLocationListVisible();
		List<WebElement> list = driver.findElements(By.cssSelector("div[class='truncate notranslate ng-binding']"));
		for(WebElement location : list) {
			if(location.getText().equals(lobbyName)) createdSuccessfully=true;
		}
		
		Assert.assertTrue(createdSuccessfully, "Location was not created");
	}
}
