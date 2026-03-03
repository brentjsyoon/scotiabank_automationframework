package com.fdmgroup.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocatorPage {

	WebDriver driver;

	public LocatorPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//select[contains(@id, 'searchBySelector')]")
	private WebElement optionsDropdown;

	@FindBy(xpath = "//div[contains(@class, 'results_resultContainer__Dq_z1')]")
	private List<WebElement> locationResults;

	@FindBy(xpath = "//div[contains(@class, 'Cardstyle__Wrapper-canvas-core__sc-1mhf12g-0 csevqs Card__container errorMsgHeading')]")
	private WebElement invalidTransitMessage;

	@FindBy(xpath = "//input[contains(@id, 'searchbar-input')]")
	private WebElement locationSearchBar;

	@FindBy(xpath = "//input[contains(@id, 'searchBar-input')]")
	private WebElement transitSearchBar;

	public void selectLocationOption() {

		Select locatorSelector = new Select(optionsDropdown);
		locatorSelector.selectByValue("LOCATION");
	}

	public void selectTransitNumberOption() {

		Select locatorSelector = new Select(optionsDropdown);
		locatorSelector.selectByValue("TRANSITNUMBER");
	}

	public void inputLocation(String location) {

		locationSearchBar.clear();
		locationSearchBar.sendKeys(location);
	}

	public void clickEnter() {

		locationSearchBar.sendKeys(Keys.ENTER);
	}

	public String getSelectedValue() {

		Select locatorSelector = new Select(optionsDropdown);
		return locatorSelector.getFirstSelectedOption().getText();
	}

	public boolean areLocationResultsPresent() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

		try {
			wait.until(d -> !locationResults.isEmpty());
			return locationResults.stream().anyMatch(WebElement::isDisplayed);
		} catch (TimeoutException e) {
			return false;
		}
	}

	public boolean invalidTransitMessageisDisplayed() {

		return invalidTransitMessage.isDisplayed();
	}

	public void inputTransitNumber(String transit) {

		transitSearchBar.clear();
		transitSearchBar.sendKeys(transit);
	}

	public boolean waitForTransitResults() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			return wait.until(d -> !locationResults.isEmpty());
		} catch (TimeoutException e) {
			return false;
		}
	}

	public boolean waitForTransitError() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOf(invalidTransitMessage)).isDisplayed();
	}
}