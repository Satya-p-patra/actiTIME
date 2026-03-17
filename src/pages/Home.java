package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.AutoConstant;
import utility.BasePage;

public class Home extends BasePage implements AutoConstant {
	public WebDriver driver;

	// Declaration
	// ===================================================

	@FindBy(xpath = "//span[text()='Tasks']")
	private WebElement tasksLink;

	@FindBy(xpath = "//span[text()='List Management']")
	private WebElement listmanagementLink;

	// Initialization
	// ===================================================

	public Home(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Utilization
	// ===================================================
	public void clickOnTasks() {
		javascriptHighlightElement(driver, tasksLink);
		clickOnElement(driver, tasksLink);
	}

	public void clickonListmanagement() {
		javascriptHighlightElement(driver, listmanagementLink);
		clickOnElement(driver, listmanagementLink);
	}
}