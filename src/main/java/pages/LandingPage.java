package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Utils;

public class LandingPage {
		WebDriver driver;
		Utils utils;
		
	public LandingPage (WebDriver driver) {
		this.driver = driver;
		utils =	new Utils(driver);
	}
	
		By searchField = By.className("search-keyword");
		By product	   = By.xpath("//h4[contains(text(), 'Bro')]");
		By topDeals	   = By.xpath("//a[contains(text(), 'Top Deals')]");
		
	public void searchProduct (String item) {
		
		driver.findElement(searchField).sendKeys(item);

	}
	
	public String homeProductName(String item) {
		
		String name = utils.waitForElement(By.xpath("//h4[contains(text(), '"+item+"')]")).getText().split("-")[0].trim();
		
		return name;
	}
		
public void clickTopDeals() {
		
		driver.findElement(topDeals).click();
		
	}
	
		
}
