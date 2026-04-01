package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import Utils.ExtentManager;
import Utils.ScreenshotUtil;

public class BaseTest {	
	
	protected Playwright playwright;	//creating variables so that we can use in our tests
	protected Browser browser; // protected variables means, these can be used within this class and any subclass and anywhere within this base package
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	
	@BeforeMethod //testNG annotation, which will make this function will run run before every test				
	public void setUp(Method method) { //setup function for launching browser
		//Reporting 
		extent = ExtentManager.getInstance();
		test = extent.createTest(method.getName());
		
		//Palywright setup
		playwright = Playwright.create();
		browser = playwright.chromium().launch(
				new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page = browser.newPage();
		//page.setDefaultTimeout(10000);
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) { //tearDown function for closing browser. "result" will have all the status of tests.
		
		if(result.getStatus()==ITestResult.FAILURE) {
			test.fail(result.getThrowable()); //this will give us the error for failure
			// Capture and attach screenshot
			String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
			
			System.out.println("*** screenshotPath : "+screenshotPath);
			String projectPath = System.getProperty("user.dir");
			
			String absolutescreenshotPath = projectPath+"/"+screenshotPath;
			System.out.println("*** absolute ScreenshotPath : "+absolutescreenshotPath);
			test.addScreenCaptureFromPath(absolutescreenshotPath, "screenshot");			
			
			
		} else if(result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test passed");
		} else {
			test.skip("Test skipped");
		}
		extent.flush(); //this will put all status in report html file
		
		//Browser cleanup
		if(browser != null) browser.close();
		if(playwright != null) playwright.close();		
	}

}
