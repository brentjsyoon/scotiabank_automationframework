package com.fdmgroup.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverUtilities {

    // 1 Private Static Instance
    private static DriverUtilities driverUtilities;
    private WebDriver driver;
    private final Config config = ConfigLoader.getConfig();

    // 2 Private Constructor
    private DriverUtilities() {
        
        super();
    }

    // 3 Public static getInstance()
    public static DriverUtilities getInstance() {
        
        if (driverUtilities == null) {
            driverUtilities = new DriverUtilities();
        }

        return driverUtilities;
    }

    public WebDriver getDriver() {

        if (this.driver == null) {
            createDriver();
        }

        return this.driver;
    }

    private void createDriver() {

        String driverName = config.getDriver();

        switch (driverName) {
            case "Chrome":
                this.driver = new ChromeDriver();
                break;
            case "Firefox":
                this.driver = new FirefoxDriver();
                break;
            case "Edge":
                this.driver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException(
                    "Unsupported browser: " + driverName
                );
        }
    }
}