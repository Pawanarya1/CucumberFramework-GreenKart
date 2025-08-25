package managers;

import org.openqa.selenium.WebDriver;

import pages.LandingPage;
import pages.OffersPage;

public class PageObjectManager {

	private WebDriver driver;
	private LandingPage landingPage;
	private OffersPage offersPage;
	
	public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public LandingPage getLandingPage() {
        if (landingPage == null) {
            landingPage = new LandingPage(driver);
        }
        return landingPage;
    }

    public OffersPage getOffersPage() {
        if (offersPage == null) {
            offersPage = new OffersPage(driver);
        }
        return offersPage;
    }
}  