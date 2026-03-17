package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.AutoConstant;
import utility.BasePage;

public class NewCustomer extends BasePage implements AutoConstant {
	public WebDriver driver;

	@FindBy(xpath = "(//input[@placeholder='Enter Customer Name'])[2]")
	private WebElement entercustomernameTextbox;

	@FindBy(xpath = "//div[text()='Create Customer']")
	private WebElement createcustomerButton;

	public NewCustomer(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void createCustomer() throws InterruptedException {
		waitElementVisibility(driver, entercustomernameTextbox);
		entercustomernameTextbox.sendKeys("qspiders");
		javascriptClick(driver, createcustomerButton);
		Thread.sleep(6000);
	}
}