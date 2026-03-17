package pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.AutoConstant;
import utility.BasePage;

public class ListManagement extends BasePage implements AutoConstant {
	public WebDriver driver;
	public WebDriverWait wait;

	// Elements for - Create work type
	// =============================================================
	@FindBy(xpath = "//span[text()='Types of Work']")
	private WebElement typesofworkButton;

	@FindBy(xpath = "//div[text()='New Type']")
	private WebElement newtypeButton;

	@FindBy(id = "title")
	private WebElement worknameTextbox;

	@FindBy(xpath = "//span[text()='Save']")
	private WebElement saveButton;

	// Elements for - Edit work type
	// ==============================================================
	@FindBy(xpath = "//span[@class='containers-TypesOfWorkItemList-nameColumn--rwWrBeqc']")
	private List<WebElement> allworkList;

	@FindBy(xpath = "//span[text()='Dalal']")
	private WebElement worktobeEdited;

	@FindBy(xpath = "//input[@placeholder='Enter name']")
	private WebElement renameTextbox;

	@FindBy(xpath = "//span[text()='Save']")
	private WebElement editsaveButton;

	// Elements for - Delete work type
	// ==============================================================
	@FindBy(xpath = "//span[text()='Broker']/../../../../../..//label[contains(@class,'components-Checkbox-checkboxContainer--zpx6I0zp')]")
	private WebElement selectWorkCheckbox;

	@FindBy(xpath = "(//div[text()='Delete'])[4]")
	private WebElement deleteButton;

	@FindBy(xpath = "//button[text()='OK, Delete']")
	private WebElement okdeleteButton;

	// Elements for - Create leave type
	// ===============================================================
	@FindBy(xpath = "//span[text()='Leave Types']")
	private WebElement leavetypesButton;

	@FindBy(xpath = "//input[@placeholder='Enter name']")
	private WebElement enternameTextbox;

	@FindBy(xpath = "//span[contains(@class,'containers-LeaveTypesItemList-LeaveTypeItemRow')]//span")
	private List<WebElement> allLeaveTypes;

	// Elements for - Edit leave type
	// ===============================================================
	@FindBy(xpath = "//span[text()='Mann Nahi Lag Raha']")
	private WebElement leaveType;

	// Elements for - Delete leave type
	@FindBy(xpath = "//span[text()='Shaadi me jaana hai']/../../../../../..//div[@data-for='itemListPageTooltip']")
	private WebElement threeDot;

	@FindBy(xpath = "(//div[@data-for='itemListPageTooltip'])[7]")
	private WebElement leaveDeleteButton;

	// Extras
	@FindBy(xpath = "//*[@class='components-Modal-closeIcon--KQNmTbOj']")
	private WebElement closeButton;

	public ListManagement(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}

	public void createWork() throws InterruptedException, IOException {
		waitElementVisibility(driver, typesofworkButton);
		javascriptClick(driver, typesofworkButton);
		waitElementVisibility(driver, newtypeButton);
		clickOnElement(driver, newtypeButton);
		waitElementVisibility(driver, worknameTextbox);
		FileInputStream fis = new FileInputStream(properties_path);
		Properties p = new Properties();
		p.load(fis);
		worknameTextbox.sendKeys(p.getProperty("workName"));
		waitElementVisibility(driver, saveButton);
		clickOnElement(driver, saveButton);
		System.out.println("New work type created..");
		Thread.sleep(2000);
	}

	public void validateNewWork() {
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allworkList) {
			al.add(ele.getText());
		}
		if (al.contains("Dalal"))
			System.out.println("New work has been created..");
		else
			System.out.println("Something went wrong while creating new work.!!");
	}

	public void editWork() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOfAllElements(allworkList));
		worktobeEdited.click();
		wait.until(ExpectedConditions.visibilityOf(renameTextbox));
		renameTextbox.click();
		renameTextbox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		renameTextbox.sendKeys(Keys.DELETE);
		renameTextbox.sendKeys("Broker");
		wait.until(ExpectedConditions.visibilityOf(editsaveButton));
		editsaveButton.click();
		Thread.sleep(2000);
	}

	public void validateEditwork() {
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allworkList) {
			al.add(ele.getText());
		}
		if (al.contains("Broker"))
			System.out.println("Successfully edited the work type");
		else
			System.out.println("Failed the edition of work type...!");
	}

	public void deleteWork() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOfAllElements(allworkList));
		wait.until(ExpectedConditions.visibilityOf(selectWorkCheckbox));
		selectWorkCheckbox.click();
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(deleteButton));
		deleteButton.click();
		wait.until(ExpectedConditions.visibilityOf(okdeleteButton));
		okdeleteButton.click();
		Thread.sleep(2000);
	}

	public void validateDeletework() {
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allworkList) {
			al.add(ele.getText());
		}
		if (!al.contains("Broker"))
			System.out.println("Successfully deleted the work type");
		else
			System.out.println("Failed the deletion of work type...!");
	}

	public void createLeaveType() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(leavetypesButton));
		leavetypesButton.click();
		wait.until(ExpectedConditions.visibilityOf(newtypeButton));
		newtypeButton.click();
		wait.until(ExpectedConditions.visibilityOf(enternameTextbox));
		enternameTextbox.sendKeys("Mann Nahi Lag Raha");
		wait.until(ExpectedConditions.visibilityOf(saveButton));
		saveButton.click();
		Thread.sleep(3000);
	}

	public void validateLeaveCreation() {
		wait.until(ExpectedConditions.visibilityOfAllElements(allLeaveTypes));
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allLeaveTypes) {
			al.add(ele.getText());
		}
		if (al.contains("Mann Nahi Lag Raha"))
			System.out.println("Leave type created successfully.");
		else
			System.out.println("Failed leave type creation..");
	}

	public void editLeaveType() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(leaveType));
		leaveType.click();
		wait.until(ExpectedConditions.visibilityOf(enternameTextbox));
		enternameTextbox.clear();
		enternameTextbox.sendKeys("Shaadi me jaana hai");
		wait.until(ExpectedConditions.visibilityOf(saveButton));
		saveButton.click();
		Thread.sleep(2000);
	}

	public void validateLeaveEdition() {
		wait.until(ExpectedConditions.visibilityOfAllElements(allLeaveTypes));
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allLeaveTypes) {
			al.add(ele.getText());
		}
		if (al.contains("Shaadi me jaana hai"))
			System.out.println("Leave type edited successfully.");
		else
			System.out.println("Failed leave type edition..");
	}

	public void deleteLeaveType() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(threeDot));
		threeDot.click();
		wait.until(ExpectedConditions.visibilityOf(leaveDeleteButton));
		leaveDeleteButton.click();
		wait.until(ExpectedConditions.visibilityOf(okdeleteButton));
		okdeleteButton.click();
		Thread.sleep(2000);
	}

	public void validateLeaveDeletion() {
		wait.until(ExpectedConditions.visibilityOfAllElements(allLeaveTypes));
		List<String> al = new ArrayList<String>();
		for (WebElement ele : allLeaveTypes) {
			al.add(ele.getText());
		}
		if (!al.contains("Shaadi me jaana hai"))
			System.out.println("Leave type Deleted successfully.");
		else
			System.out.println("Failed leave type Deletion..");
	}

	public void close() {
		wait.until(ExpectedConditions.elementToBeClickable(closeButton));
		closeButton.click();
		System.out.println("List Management Page closed..!");
	}

}
