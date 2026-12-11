package com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.DemoWebShop_POM.Home_page;
import com.DemoWebShop_POM.Login_page;
import com.DemoWebShop_POM.Welcome_Page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {

	public ExtentSparkReporter spark;
	public ExtentReports reports;
	public ExtentTest test;
	public FileUtility fileut=new FileUtility();
	public WebDriver driver;
	public static WebDriver sdriver;
	public Welcome_Page welcomepage;
	public Login_page loginpage;
	public Home_page homepage;
	public WebdriverUtility webdriverutil=new WebdriverUtility();
	
	@BeforeSuite
	public void beforesuite() {
		System.out.println("Before Suite Database"); 
	}
	
	@BeforeTest
	public void beforetest() {
		System.out.println("Before test");		
		spark=new ExtentSparkReporter(FrameWorkConstants.reportspath);
		reports=new ExtentReports();
		reports.attachReporter(spark);
		test=reports.createTest("DemoWebShop");
	}
	
	@BeforeClass
	public void beforeclass() throws IOException {
		System.out.println("Before Class");
		//String browser=fileut.readDataFromPropertyFile("browsername");
		//String url=fileut.readDataFromPropertyFile("url");
		
		String browser=System.getProperty("browsername");
		String url=System.getProperty("url");
		
		if (browser.equalsIgnoreCase("chrome")) {
			System.out.println("chrome browser");
			driver=new ChromeDriver();
		}else if (browser.equalsIgnoreCase("edge")) {
			System.out.println("edge browser");
			driver=new EdgeDriver();
		}else if (browser.equalsIgnoreCase("firefox")) {
			System.out.println("firefox browser");
			driver=new FirefoxDriver();
		} else {
			System.out.println("choose correct browser");
		}
		
		sdriver=driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
	
	@BeforeMethod
	public void beforemethod() throws IOException {
		System.out.println("Before Method");
		welcomepage=new Welcome_Page(driver);
		welcomepage.getLoginbtn().click();
		
		loginpage=new Login_page(driver);
		loginpage.getEmailtxtfield().sendKeys(fileut.readDataFromPropertyFile("username"));
		loginpage.getPasswordtxtfield().sendKeys(fileut.readDataFromPropertyFile("password"));
		loginpage.getLoginbtn().click();
		
		homepage=new Home_page(driver);
	}
	
	@AfterMethod
	public void aftermethod() {
		System.out.println("After Method");
		homepage.getLogoutbtn().click();
	}
	
	@AfterClass
	public void afterclass() throws InterruptedException {
		System.out.println("After Class");
		Thread.sleep(3000);
		driver.quit();
	}
	
	@AfterTest
	public void aftertest() {
		System.out.println("After Test");
		reports.flush();
	}
	
	@AfterSuite
	public void aftersuite() {
		System.out.println("After Suite Disconnected Database");
	}
}
