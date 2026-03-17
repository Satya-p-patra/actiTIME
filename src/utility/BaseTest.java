package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest extends BasePage implements AutoConstant {
	public static WebDriver driver;

	@Parameters("browser")
	@BeforeClass
	public void setup(String browser) throws IOException {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
		FileInputStream fis = new FileInputStream(properties_path);
		Properties p = new Properties();
		p.load(fis);

		driver.get(p.getProperty("url"));
		validateTitle(driver, "actiTIME - Login", "User hasn't navigated to login page!",
				"User has navigated to login page.");
	}

	@AfterClass
	public void teardown() {
		driver.quit();
	}
}
