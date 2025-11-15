package genericutility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import objectrepositary.HomePage;
import objectrepositary.LogInPage;


public class BaseClass {
	public static ExtentReports ereports;
	public static WebDriver driver;
	public static ExtentTest test;
	public JAVAUtility jutil=new JAVAUtility();
	public FileUtility futil=new FileUtility();
	public ExelUtility eutil=new ExelUtility();
	public WebDriverUtility wutil=new WebDriverUtility();
	
	@BeforeSuite
	public void reportConfig() {
		ExtentSparkReporter spark=new ExtentSparkReporter("./HTML_reports//ExtentReport_"+jutil.getSystemTime()+".html");
		ereports = new ExtentReports();
		ereports.attachReporter(spark);
	}
	
	@BeforeClass
	public void openBrowser() throws IOException {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(futil.getDataFromProperty("url"));
	}
	
	@BeforeMethod
	public void login() throws IOException {
		LogInPage lp=new LogInPage();
		lp.getEmailTextField().sendKeys(futil.getDataFromProperty("username"));
		lp.getPasswordTextField().sendKeys(futil.getDataFromProperty("password"));
		lp.getLoginButton().click();
	}
	
	@AfterMethod
	public void logout() {
			HomePage hp=new HomePage();
			wutil.mouseHover(driver, hp.getProfileLink());
			hp.getLogoutLink().click();
	}
	
	@AfterSuite
	public void reportBackup() {
		ereports.flush();
	}
}
