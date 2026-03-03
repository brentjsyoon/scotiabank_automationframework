package com.fdmgroup.utilities;

public class Config {

    private String driver;
    private String homePageUrl;
    private String signInURL;
    private String locatorURL;

    private String invalidUsername;
    private String invalidPassword;
    private String invalidLocation;

    private String validTransitNumber;

    // --- getters & setters ---

    public String getDriver() {
    	
        return driver;
    }

    public void setDriver(String driver) {
    	
        this.driver = driver;
    }

    public String getHomePageUrl() {
    	
        return homePageUrl;
    }

    public void setHomePageUrl(String homePageUrl) {
    	
        this.homePageUrl = homePageUrl;
    }

    public String getSignInURL() {
    	
        return signInURL;
    }

    public void setSignInURL(String signInURL) {
    	
        this.signInURL = signInURL;
    }

    public String getLocatorURL() {
    	
        return locatorURL;
    }

    public void setLocatorURL(String locatorURL) {
    	
        this.locatorURL = locatorURL;
    }

    public String getInvalidUsername() {
    	
        return invalidUsername;
    }

    public void setInvalidUsername(String invalidUsername) {
    	
        this.invalidUsername = invalidUsername;
    }

    public String getInvalidPassword() {
    	
        return invalidPassword;
    }

    public void setInvalidPassword(String invalidPassword) {
    	
        this.invalidPassword = invalidPassword;
    }

    public String getInvalidLocation() {
    	
        return invalidLocation;
    }

    public void setInvalidLocation(String invalidLocation) {
    	
        this.invalidLocation = invalidLocation;
    }

    public String getValidTransitNumber() {
    	
        return validTransitNumber;
    }

    public void setValidTransitNumber(String validTransitNumber) {
    	
        this.validTransitNumber = validTransitNumber;
    }
}