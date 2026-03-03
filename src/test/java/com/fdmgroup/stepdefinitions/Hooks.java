package com.fdmgroup.stepdefinitions;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.fdmgroup.pages.HomePage;
import com.fdmgroup.pages.LocatorPage;
import com.fdmgroup.pages.SignInPage;
import com.fdmgroup.utilities.DriverUtilities;
import com.fdmgroup.utilities.ScreenshotUtils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	static DriverUtilities driverUtilities;
	static WebDriver driver;
	static HomePage homePage;
	static SignInPage signInPage;
	static LocatorPage locatorPage;
	
	@Before
	public void setup() {
		
		driverUtilities = DriverUtilities.getInstance();
		driver = driverUtilities.getDriver();
		
		// Page initialization
		homePage = new HomePage(driver); 
		signInPage = new SignInPage(driver);
		locatorPage = new LocatorPage(driver);
		
		driver.manage().window().maximize();
	}
	
	@After
	public void screenShotFails(Scenario scenario) {
		
		if (scenario.isFailed()) {
		    byte[] screenshot = ((TakesScreenshot) driver)
		            .getScreenshotAs(OutputType.BYTES);

		    scenario.attach(screenshot, "image/png", scenario.getName());

		    ScreenshotUtils.takeScreenshot(driver, scenario.getName());
		}
	}
	
	static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (driver != null) {
                driver.quit(); // runs once when JVM shuts down
            }
        }));
    }
}