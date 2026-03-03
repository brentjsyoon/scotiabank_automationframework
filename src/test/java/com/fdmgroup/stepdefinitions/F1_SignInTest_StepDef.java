package com.fdmgroup.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fdmgroup.PermissionHandling;
import com.fdmgroup.utilities.Config;
import com.fdmgroup.utilities.ConfigLoader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class F1_SignInTest_StepDef {
	
	private final Config config = ConfigLoader.getConfig();

	PermissionHandling permission = new PermissionHandling(Hooks.driver);

	@Given("User launches the application")
	public void user_launches_the_application() {

		// Go to Scotiabank home page
		Hooks.driver.get(config.getSignInURL());

		permission.acceptCookiesIfPresent();
	}

	@Given("All login fields should be displayed")
	public void all_login_fields_should_be_displayed() {

		// Assert username and password are displayed
		assertTrue(Hooks.signInPage.isUsernameFieldDisplayed());
		assertTrue(Hooks.signInPage.isPasswordFieldDisplayed());
	}

	@When("User enter invalid username and password")
	public void user_enter_invalid_username_and_password() {

		// Enter username
		Hooks.signInPage.enterUsername(config.getInvalidUsername());

		// Enter password
		Hooks.signInPage.enterPassword(config.getInvalidPassword());
	}

	@When("User enter empty {string} and\\/or {string}")
	public void user_enter_empty_and_or(String username, String password) {

		// Enter username
		Hooks.signInPage.enterUsername(username);

		// Enter password
		Hooks.signInPage.enterPassword(password);
	}

	@When("Click the sign in button")
	public void click_the_sign_in_button() {

		Hooks.signInPage.clickAuthSignInButton();
	}

	@Then("User should be redirected to page saying {string}")
	public void user_should_be_redirected_to_page_saying(String errorMessage) {

		WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));

	    try {
	        // Wait until any <h1> contains the expected text
	        boolean headerFound = wait.until(driver -> {
	            List<WebElement> headers = driver.findElements(By.tagName("h1"));
	            for (WebElement h : headers) {
	                try {
	                    if (h.getText().trim().equals(errorMessage)) {
	                        return true;
	                    }
	                } catch (org.openqa.selenium.StaleElementReferenceException e) {
	                    // If element became stale, continue to next
	                    continue;
	                }
	            }
	            return false;
	        });

	        // Assert that we found the header
	        assertTrue(headerFound, "Expected header not found: " + errorMessage);

	    } catch (Exception e) {
	        throw e;
	    }
	}

	@Then("the error message should be displayed")
	public void the_error_message_should_be_displayed() {

		assertTrue(Hooks.signInPage.isErrorMessageDisplayed());
	}
}