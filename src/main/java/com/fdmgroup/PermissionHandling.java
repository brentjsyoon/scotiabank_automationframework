package com.fdmgroup;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PermissionHandling {

	private WebDriver driver;

	private By acceptCookiesBtn = By.xpath("//button[.//text()[contains(.,'Accept')]]");

	public PermissionHandling(WebDriver driver) {
		this.driver = driver;
	}

	public void acceptCookiesIfPresent() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(500));
			WebElement button = wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesBtn));
			button.click();
		} catch (TimeoutException e) {
			// Cookie banner not shown – safe to ignore
		}
	}
}