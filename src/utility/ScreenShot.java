package utility;

import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ScreenShot implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		TakesScreenshot ts = (TakesScreenshot) BaseTest.driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);

		if (result.getStatus() == 2) {
			Reporter.log("Testcase is failed..!", true);
		}

		String methodName = result.getName();
		Date date = Calendar.getInstance().getTime();
		String today = date.toString().replaceAll(":", "-");

		try {
			FileHandler.copy(srcFile, new File("./failed_Screenshots/" + methodName + today + ".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}