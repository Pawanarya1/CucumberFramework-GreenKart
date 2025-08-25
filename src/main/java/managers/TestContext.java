package managers;

import org.openqa.selenium.WebDriver;

import utilities.Utils;

public class TestContext {
	public WebDriver driver;
	public PageObjectManager page;
	public DriverFactory driverFactory;
	public Utils utils;
	
	public TestContext() {
		
		driverFactory =  new DriverFactory();
		driver   =  driverFactory.initDriver("chrome");
		page          =  new PageObjectManager(driverFactory.getDriver());
		utils		  = new Utils(driverFactory.getDriver());
		
	}
	
	
}
