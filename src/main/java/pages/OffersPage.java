package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Utils;

public class OffersPage {
		WebDriver driver;
		Utils utils;
	public OffersPage (WebDriver driver) {
		this.driver = driver;
		utils =	new Utils(driver);
	}
	
		By searchField = By.xpath("//input[@type = 'search']");
		
		By name 	   = By.xpath("//tr/td[1][contains(text(),'Tom')]");	
		

	
		
			
	public void searchProduct (String item) {
		
		utils.waitForElement(searchField).sendKeys(item);;

	}
	
	public String offerProductName(String item) {
		
		return utils.waitForElement(By.xpath("//tr/td[1][contains(text(),'"+item+"')]")).getText().trim();
			
	}
		
	
	
		
}
