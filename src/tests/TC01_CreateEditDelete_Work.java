package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.Home;
import pages.ListManagement;
import pages.Login;
import utility.BaseTest;

public class TC01_CreateEditDelete_Work extends BaseTest {
	@Test
	public void login() throws IOException {
		Login login = new Login(driver);
		login.login();
	}

	@Test(dependsOnMethods = "login")
	public void createWork() throws InterruptedException, IOException {
		Home home = new Home(driver);
		home.clickonListmanagement();
		System.out.println("On List Management Page!")
		
		ListManagement lm = new ListManagement(driver);
		lm.createWork();
		lm.validateNewWork();
	}
}