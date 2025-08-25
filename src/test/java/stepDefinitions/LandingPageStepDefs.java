package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import managers.TestContext;

public class LandingPageStepDefs {
	TestContext test;
	
	String homeProductName;
	String offerProduct;
	public LandingPageStepDefs(TestContext test) {
		this.test = test;
		
		
	}

	@Given("user is on the Greenkart Landing page")
	public void user_is_on_the_greenkart_landing_page() {
		
		
		test.driverFactory.getDriver().get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		
		
	   
	}
	@When("^user searched keyword (.+) and extract the actual name of the product$")
	public void user_searched_keyword_and_extract_the_actual_name_of_the_product(String name) {
		
	   test.page.getLandingPage().searchProduct(name);
	   homeProductName = test.page.getLandingPage().homeProductName(name);
	   
		
		
	}
	@Then("^user searched keyword (.+) on offers page$")
	public void user_searched_keyword_on_offers_page(String name) throws InterruptedException {
		
		test.page.getLandingPage().clickTopDeals();
		test.utils.switchToChildWindow();
		test.page.getOffersPage().searchProduct(name);
		 offerProduct = test.page.getOffersPage().offerProductName(name);
		 
		
		
	    
	}
	@Then("user validate the name matches in offers page and homepage")
	public void user_validate_the_name_matches_in_offers_page_and_homepage() {
	   
		Assert.assertEquals(homeProductName, offerProduct);
		
	}	
	
}
