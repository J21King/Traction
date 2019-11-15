package tests;

import org.testng.annotations.Test;

import pages.HomePage;
import pages.LocationsPage;

public class AddLocationTest extends TestDriver {
  @Test
  public void addLocation() {
	  LoginTest.signIn();
	  
	  HomePage homePage = new HomePage(driver);
	  homePage.clickLocations();
	  
	  LocationsPage locationPage = new LocationsPage(driver);
	  locationPage.addLocation();
	 
	  locationPage.enterLocationName("JK_Test");
	  locationPage.addNewLocation();
  }
}
