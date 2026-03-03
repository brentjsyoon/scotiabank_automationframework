package com.fdmgroup.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;

	public HomePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//ul[contains(@class, 'mm--nav')]")
	private WebElement navigationBar;

	@FindBy(xpath = "//div[contains(@class, 'f--bottom')]")
	private WebElement footerElement;

	@FindBy(xpath = "//nav[contains(@id, 'topnav')]")
	private WebElement headerElement;
	
	@FindBy(xpath = "//button[contains(@id, 'languageDropdownMenuLink')]")
	private WebElement languageDropdown;
	
	@FindBy(xpath = "//span[contains(text(), 'Français')]")
	private WebElement frenchButton;

	public WebElement hoverOver(String navElement) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Match span, a, or button + normalize text
		By navLocator = By.xpath(".//a[@class='mm--nav-link' and normalize-space(.//span)='" + navElement + "']");


		WebElement navItem = wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(navigationBar, navLocator));

		// Ensure element is in view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", navItem);

		// Hover using Actions
		Actions actions = new Actions(driver);
		actions.moveToElement(navItem).pause(Duration.ofMillis(300)).perform();

		// JS hover fallback (VERY important for this site)
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].dispatchEvent(new MouseEvent('mouseover', {bubbles:true}));", navItem);

		return navItem;
	}

	public void scrollDown() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Smooth scrolling
		js.executeAsyncScript("const element = arguments[0];" + "const callback = arguments[1];"
				+ "element.scrollIntoView({ behavior: 'smooth', block: 'end' });" + "setTimeout(callback, 1200);",
				footerElement);
	}

	public boolean footerInView() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		return (Boolean) js.executeScript("const elem = arguments[0];" + "const rect = elem.getBoundingClientRect();"
				+ "return (" + "  rect.top < window.innerHeight &&" + "  rect.bottom > 0" + ");", footerElement);
	}

	public void scrollUp() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Smooth scrolling
		js.executeAsyncScript("const element = arguments[0];" + "const callback = arguments[1];"
				+ "element.scrollIntoView({ behavior: 'smooth', block: 'start' });" + "setTimeout(callback, 1200);",
				headerElement);
	}

	public boolean headerInView() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		return (Boolean) js.executeScript("const elem = arguments[0];" + "const rect = elem.getBoundingClientRect();"
				+ "return (" + "  rect.top < window.innerHeight &&" + "  rect.bottom > 0" + ");", headerElement);
	}

	public boolean userSeesTheDropdown(String navElement) {

		WebElement dropdown = hoverOver(navElement);

		return dropdown.isDisplayed();
	}
	
	public void selectFrench() {
		
		languageDropdown.click();
		frenchButton.click();
	}
}