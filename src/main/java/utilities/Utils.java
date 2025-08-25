package utilities;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utils {
	WebDriver driver;
	
	public Utils (WebDriver driver) {
		this.driver = driver;
		
	}

public void switchToChildWindow() {
	
	String parentWindow = driver.getWindowHandle();
	
	
	Set<String> handles = driver.getWindowHandles();
	
		for(String handle: handles) {
	if(!handle.equals(parentWindow)) {
		driver.switchTo().window(handle);
		System.out.println("Switched to child window");
		break;
	}
  }
}

public WebElement waitForElement (By locator) {
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));
	//wait.pollingEvery(Duration.ofSeconds(2));
	return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
}


	


}
