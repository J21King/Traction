package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LocationsPage;

public class DeleteLocationTest extends TestDriver {
	
	@Test(groups = {"tests"})
	public void deleteLocation() throws InterruptedException {
		boolean deletedSuccessfully = false;
		HomePage homePage = new HomePage(driver);
		homePage.clickLocations();
		  
		LocationsPage locationPage = new LocationsPage(driver);
		
		locationPage.isLocationListVisible();
		List<WebElement> list = driver.findElements(By.xpath("//li[contains(@ng-repeat,'location in locations')]"));
		for(WebElement location : list) {
			if(location.findElement(By.cssSelector("div[class='truncate notranslate ng-binding']")).getText().equals("JK_Test")) {
				locationPage.deleteLocation(location);
				deletedSuccessfully=true;
				
				Thread.sleep(2000);
				List<WebElement> sublist = driver.findElements(By.cssSelector("div[class='truncate notranslate ng-binding']"));
				for(WebElement sublocation : sublist) {
					if(sublocation.getText().equals("JK_Test")) deletedSuccessfully=false;
				}
		
				Assert.assertTrue(deletedSuccessfully, "Location was not deleted");
			}
		}
		
		Assert.assertTrue(deletedSuccessfully, "Location to be deleted does not exist");
	}
}
