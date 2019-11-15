package tests;

import org.testng.annotations.Test;

import pages.LocationsPage;

public class AddLocationTest extends TestDriver {
  @Test
  public void addLocation() {
	  //LoginTest.signIn();

	  driver.get("https://dfeqa.tractionguest.ca/#/Locations");
	  
	  LocationsPage locationPage = new LocationsPage(driver);
	  
	  locationPage.addLocation();
  }
}
