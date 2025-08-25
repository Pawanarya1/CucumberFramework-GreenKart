package hooks;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import managers.TestContext;

public class Hooks {
	TestContext test;
	
	public Hooks(TestContext test) {
		
		this.test = test;
	}
	
@Before
public void setUP() {
	
	//test context above already initiated the driver so no need to write any code here
}
	
@After
public void tearDown() {
	

	test.driverFactory.tearDown();
	
}

@AfterStep

public void addSceenshot(Scenario scenario) throws IOException {
	WebDriver driver = test.driverFactory.getDriver();
	
	if(scenario.isFailed()) {
		File sourcePath= 	((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
		scenario.attach(fileContent, "image/png", "image");
	}
	
} 
}
