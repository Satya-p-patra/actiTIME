package pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.AutoConstant;
import utility.BasePage;

public class Tasks extends BasePage implements AutoConstant {
	public WebDriver driver;

	// Declaration
	// ==========================================================

	@FindBy(xpath = "//div[@class='addNewButton']")
	private WebElement addButton;

	@FindBy(xpath = "//div[text()='New Customer']")
	private WebElement newcustomerLink;

	@FindBy(xpath = "//div[contains(@class,'node customerNode')]")
	private List<WebElement> allcustomerList;

	@FindBy(xpath = "//div[text()='qspiders']/../..//div[@class='editButton']")
	private WebElement customersettingButton;

	@FindBy(xpath = "(//div[text()='ACTIONS'])[1]")
	private WebElement actionsButton;

	@FindBy(xpath = "(//div[text()='Delete'])[2]")
	private WebElement deleteButton;

	@FindBy(xpath = "//span[text()='Delete permanently']")
	private WebElement confirmDeleteBtn;

	@FindBy(className = "nameLabel")
	private WebElement customerEditField;

	@FindBy(xpath = "//input[@placeholder='Enter Customer Name']")
	private WebElement entercustomernameTextbox;

	// Initialization
	// ============================================================

	public Tasks(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Utilization
	// =============================================================

	public void validateTaskPage() {
		System.out.println(driver.getTitle());
		validateTitle(driver, "actiTIME - Task List", "User hasn't navigated to task page!",
				"User has navigated to task page.");
	}

	public void clickonAdd() {
		clickOnElement(driver, addButton);
	}

	public void clickOnNewCustomer() {
		clickOnElement(driver, newcustomerLink);
	}

	public void createcustomerValidate() throws InterruptedException {
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allcustomerList) {
			al.add(ele.getText());
		}
		if (al.contains("qspiders"))
			System.out.println("customer is created");
		else
			System.out.println("customer is not created");
	}

	public void editcustomer() throws InterruptedException {
		waitElementVisibility(driver, customersettingButton);
		clickOnElement(driver, customersettingButton);
		waitElementVisibility(driver, customerEditField);
		javascriptClick(driver, customerEditField);

		waitElementVisibility(driver, entercustomernameTextbox);
		clearText(entercustomernameTextbox, driver);

		entercustomernameTextbox.sendKeys("test_Yantra");
		entercustomernameTextbox.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
	}

	public void editcustomerValidate() {
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allcustomerList) {
			al.add(ele.getText());
		}
		if (al.contains("test_Yantra"))
			System.out.println("Successfully edited the customerName..!");
		else
			System.out.println("Something went wrong while editing the customerName..!");
	}

	public void deleteCustomer() throws InterruptedException {
		waitElementVisibility(driver, actionsButton);
		clickOnElement(driver, actionsButton);
		waitElementVisibility(driver, deleteButton);
		clickOnElement(driver, deleteButton);
		waitElementVisibility(driver, confirmDeleteBtn);
		clickOnElement(driver, confirmDeleteBtn);
		Thread.sleep(2000);
	}

	public void deletecustomerValidate() {
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allcustomerList) {
			al.add(ele.getText());
		}
		if (!al.contains("test_Yantra"))
			System.out.println("Successfully deleted the customer..!");
		else
			System.out.println("Something went wrong while deleting the customer..!");
	}

}
