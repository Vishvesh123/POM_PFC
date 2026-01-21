package TestCase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Browser.browser;
import ScreenShot.capture;

public class ExtentReport{
	static ExtentReports extent = new ExtentReports();
	static ExtentSparkReporter reporter = new ExtentSparkReporter(
			System.getProperty("user.dir") + "//target//Reports//extentReport.html");
	static ExtentTest logger1;
	public static WebDriver driver=new ChromeDriver();

	@Test
	public  void openBrowswer() {
	extent.attachReporter(reporter);
	logger1=extent.createTest("Open the browser");
	logger1.log(Status.INFO, "opening the browser");

		try {

			driver.get("https://www.google.com/");
			driver.manage().window().maximize();
			logger1.log(Status.PASS, "Browser opened");
			capture.screenShot("img1");
		} catch (Exception e) {
			System.out.println("Extent report" + e);
			logger1.log(Status.FAIL, "Browser not opened");
		}
		extent.flush();
	}
	@Test
	public void title() throws Exception{
		extent.attachReporter(reporter);
		logger1=extent.createTest("Checking the title");
		logger1.log(Status.INFO, "Checking the title");
		try {
			driver.get("https://www.google.com/");
			driver.manage().window().maximize();
			String expectedResult="Google";
			String actualResult=driver.getTitle();
			Assert.assertEquals(actualResult, expectedResult);
			logger1.log(Status.PASS, "Title verified");
			capture.screenShot("img1");
			String path=System.getProperty("user.dir")+"//target//ScreenShot//img1.png";
			logger1.addScreenCaptureFromPath(path);
		}catch(Exception e) {
			logger1.log(Status.FAIL, "Title Verification Failed");
			capture.screenShot("img");
			String path=System.getProperty("user.dir")+"//target//ScreenShot//img.png";
			logger1.addScreenCaptureFromPath(path);
		}
		extent.flush();
	}
}
