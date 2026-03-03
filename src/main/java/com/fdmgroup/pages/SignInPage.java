package com.fdmgroup.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignInPage {

	WebDriver driver;

	public SignInPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[contains(@id, 'usernameInput-input')]")
	private WebElement usernameField;

	@FindBy(xpath = "//input[contains(@id, 'password-input')]")
	private WebElement passwordField;

	@FindBy(xpath = "//button[contains(@id,'signIn')]")
	private WebElement authSignInButton;

	@FindBy(xpath = "//div[contains(@class, 'ErrorText')]")
	private List<WebElement> errorMessages;

	public void enterUsername(String username) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement input = wait.until(ExpectedConditions.elementToBeClickable(usernameField));
		input.clear();
		input.sendKeys(username);
	}

	public void enterPassword(String password) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement input = wait.until(ExpectedConditions.elementToBeClickable(passwordField));
		input.clear();
		input.sendKeys(password);
	}

	public void clickAuthSignInButton() {

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", authSignInButton);
	}

	public boolean isUsernameFieldDisplayed() {

		return usernameField.isDisplayed();
	}

	public boolean isPasswordFieldDisplayed() {

		return passwordField.isDisplayed();
	}

	public boolean isErrorMessageDisplayed() {

		return errorMessages.stream().anyMatch(WebElement::isDisplayed);
	}
}