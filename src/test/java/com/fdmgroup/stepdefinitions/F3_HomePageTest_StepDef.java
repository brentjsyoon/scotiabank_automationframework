package com.fdmgroup.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fdmgroup.PermissionHandling;
import com.fdmgroup.utilities.Config;
import com.fdmgroup.utilities.ConfigLoader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class F3_HomePageTest_StepDef {
	
	private final Config config = ConfigLoader.getConfig();

	PermissionHandling permission = new PermissionHandling(Hooks.driver);

	@Given("User launches the home page application")
	public void user_launches_the_home_page_application() {

		// Go to Scotiabank locator page
		Hooks.driver.get(config.getHomePageUrl());

		permission.acceptCookiesIfPresent();
	}

	@When("User scrolls down to the bottom")
	public void user_scrolls_down_to_the_bottom() {

		Hooks.homePage.scrollDown();
	}

	@Then("User should see footer element")
	public void user_should_see_footer_element() {

		assertTrue(Hooks.homePage.footerInView());
	}

	@When("User scrolls up to the top")
	public void user_scrolls_up_to_the_top() {

		Hooks.homePage.scrollUp();
	}

	@Then("User should see header element")
	public void user_should_see_header_element() {

		assertTrue(Hooks.homePage.headerInView());
	}

	@When("User hovers over each {string}")
	public void user_hovers_over_each(String navElement) {

		Hooks.homePage.hoverOver(navElement);
	}

	@Then("User should see options drop down of {string}")
	public void user_should_see_options_drop_down(String navElement) {

		// Assert user can see the dropdown
		assertTrue(Hooks.homePage.userSeesTheDropdown(navElement));
	}
	
	@When("User selects French from language dropdown")
	public void user_selects_french_from_language_dropdown() {
	   
		Hooks.homePage.selectFrench();
	}

	@Then("User should see {string} as the title of the webpage")
	public void user_should_see_as_the_title_of_the_webpage(String frenchTitle) {
		
		assertEquals(frenchTitle, Hooks.driver.getTitle());
	}
}