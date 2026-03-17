package pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.AutoConstant;
import utility.BasePage;
import utility.ExcelLibrary;

public class Login extends BasePage implements AutoConstant {
	public WebDriver driver;

	// Declaration
	// ===================================================

	@FindBy(id = "username")
	private WebElement usernameTextfield;

	@FindBy(name = "pwd")
	private WebElement passwordTextfield;

	@FindBy(id = "loginButton")
	private WebElement loginButton;

	// Initialization
	// ====================================================

	public Login(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Utilization
	// =====================================================

	public void login() throws IOException {
		javascriptHighlightElement(driver, usernameTextfield);
		usernameTextfield.sendKeys(ExcelLibrary.getStringValueFromCell(login_sheet, 1, 0));

		getElementAttribute(usernameTextfield, driver, "value", "patraprakashsatya@gmail.com",
				"Username value in the text field does not match with the expected value",
				"Username text field contains the correct value: patraprakashsatya@gmail.com");

		javascriptHighlightElement(driver, passwordTextfield);
		passwordTextfield.sendKeys(ExcelLibrary.getStringValueFromCell(login_sheet, 1, 1));

		getElementAttribute(passwordTextfield, driver, "value", "satya123",
				"Password value in the text field does not match with the expected value",
				"Password text field contains the correct value: satya123");

		javascriptHighlightElement(driver, loginButton);
		loginButton.click();
	}
}
