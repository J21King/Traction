package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import net.bytebuddy.implementation.bytecode.Throw;
import pages.HomePage;
import pages.LocationDetailsPage;
import pages.LocationsPage;

public class AddLocationTest extends TestDriver {
	
	@Test(groups = {"tests"})
	public void addLocation() {
		boolean createdSuccessfully = false;
		
		HomePage homePage = new HomePage(driver);
		homePage.clickLocations();
	  
		LocationsPage locationPage = new LocationsPage(driver);
		locationPage.addLocation();
	 
		locationPage.enterLocationName("JK_Test");
		locationPage.addNewLocation();
	  
		LocationDetailsPage detailsPage = new LocationDetailsPage(driver);
		detailsPage.clickBack();
		
		//iterate through all rooms and check if the create one exists
		locationPage.isLocationListVisible();
		List<WebElement> list = driver.findElements(By.cssSelector("div[class='truncate notranslate ng-binding']"));
		for(WebElement location : list) {
			if(location.getText().equals("JK_Test")) createdSuccessfully=true;
		}
		
		Assert.assertTrue(createdSuccessfully, "Location was not created");
	}
}
