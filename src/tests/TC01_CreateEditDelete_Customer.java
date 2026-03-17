package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.Home;
import pages.Login;
import pages.NewCustomer;
import pages.Tasks;
import utility.BaseTest;

public class TC01_CreateEditDelete_Customer extends BaseTest {
	@Test
	public void login() throws IOException {
		Login login = new Login(driver);
		login.login();
	}

	@Test(dependsOnMethods = "login")
	public void createCustomer() throws InterruptedException {
		Home home = new Home(driver);
		home.clickOnTasks();

		Tasks tasks = new Tasks(driver);
		tasks.clickonAdd();
		tasks.clickOnNewCustomer();

		NewCustomer newCustomer = new NewCustomer(driver);
		newCustomer.createCustomer();
		tasks.createcustomerValidate();
	}

	@Test(dependsOnMethods = "createCustomer")
	public void editCustomer() throws InterruptedException {
		Tasks tasks = new Tasks(driver);

		tasks.editcustomer();
		tasks.editcustomerValidate();
	}

	@Test(dependsOnMethods = "editCustomer")
	public void deleteCustomer() throws InterruptedException {
		Tasks tasks = new Tasks(driver);

		tasks.deleteCustomer();
		tasks.deletecustomerValidate();
	}
}