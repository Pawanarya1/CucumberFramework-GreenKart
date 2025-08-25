package managers;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory{
	
		private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
		
	public WebDriver initDriver(String browser) {
		
		switch (browser.toLowerCase()) {
		
		case "chrome": driver.set(new ChromeDriver());
			break;
		case "firefox": driver.set(new FirefoxDriver());
			break;
		case "edge": driver.set(new EdgeDriver());
			break;
			}
			
			getDriver().manage().window().maximize();
			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			return getDriver();
			
			
	}
	
	public WebDriver getDriver() {
		
		return driver.get();
	}
	
	public void tearDown() {
		
		if(getDriver()!=null) {
			getDriver().quit();
			driver.remove();
		}
	}
	
	
}