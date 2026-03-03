package com.fdmgroup.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fdmgroup.PermissionHandling;
import com.fdmgroup.utilities.Config;
import com.fdmgroup.utilities.ConfigLoader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class F2_LocatorTest_StepDef {
	
	private final Config config = ConfigLoader.getConfig();

	PermissionHandling permission = new PermissionHandling(Hooks.driver);

	@Given("User launches the location application")
	public void user_launches_the_location_application() {

		// Go to Scotiabank locator page
		Hooks.driver.get(config.getLocatorURL());

		permission.acceptCookiesIfPresent();
	}

	@When("User selects location option")
	public void user_selects_location_option() {

		Hooks.locatorPage.selectLocationOption();

		// Assert location option is selected
		assertEquals("Location", Hooks.locatorPage.getSelectedValue());
	}

	@When("Enters {string}")
	public void enters(String location) {

		// Put location value into search bar
		Hooks.locatorPage.inputLocation(location);
	}

	@When("Click enter key")
	public void click_enter_key() {

		Hooks.locatorPage.clickEnter();
	}

	@Then("User should see the different bank locations")
	public void user_should_see_the_different_bank_locations() {

		assertTrue(Hooks.locatorPage.areLocationResultsPresent());
	}

	@When("Enters invalid location")
	public void enters_invalid_location() {

		// Enter invalid location
		Hooks.locatorPage.inputLocation(config.getInvalidLocation());
	}

	@Then("User should not get any location results")
	public void user_should_not_get_any_location_results() {

		assertFalse(Hooks.locatorPage.areLocationResultsPresent());
	}

	@When("User selects transit number option")
	public void user_selects_transit_number_option() {

		Hooks.locatorPage.selectTransitNumberOption();

		// Assert transit number option is selected
		assertEquals("Transit number", Hooks.locatorPage.getSelectedValue());
	}

	@When("Enters valid transit number")
	public void enters_valid_transit_number() {

		Hooks.locatorPage.inputTransitNumber(config.getValidTransitNumber());
	}

	@When("Enters invalid {string}")
	public void enters_invalid(String invalidTransitNumber) {

		Hooks.locatorPage.inputTransitNumber(invalidTransitNumber);
	}

	@Then("User waits for location results")
	public void user_waits_for_location_results() {

		assertTrue(Hooks.locatorPage.waitForTransitResults());
	}

	@Then("User waits for error message")
	public void user_waits_for_error_message() {

		assertTrue(Hooks.locatorPage.waitForTransitError());
	}
}