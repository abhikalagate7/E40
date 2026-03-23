package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebdriverUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {
	public static WebDriver sdriver = null;  //only for Listener purpose
	public WebDriver driver = null;
	
	public PropertyUtility plib = new PropertyUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public WebdriverUtility wlib = new WebdriverUtility();
	
	
	@BeforeSuite(groups = "smoke")
	public void beforesuite() {
		Reporter.log("database connectivity", true);
	}
	
	@AfterSuite(groups = "smoke")
	public void aftersuite() {
		Reporter.log("database disconnectivity", true);
	}
	
	@BeforeTest(groups = "smoke")
	public void beforetest() {
		Reporter.log("parallel--beforetest", true);
	}
	
	@AfterTest(groups = "smoke")
	public void aftertest() {
		Reporter.log("parallel--aftertest", true);
	}
	
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = "smoke")
	public void beforeclass() throws IOException {
	String BROWSER = plib.toReadDataFromPropertyFile("browser"); //hi line cross browser chya velela comment keli.
	
		//String BROWSER=browser;  //line 62 la browser ahe ani line 68 la BROWSER tyamul confusion nko so li line lihili
		//test case start
		if(BROWSER.equals("chrome")) {
			ChromeOptions settings = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<String, Object>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			driver= new ChromeDriver(settings);
		}else if(BROWSER.equals("edge")) {
			driver= new EdgeDriver();
		}
		wlib.maximize(driver);
		wlib.implicitwait(driver);
		sdriver=driver;
		
	}
	
	@AfterClass(groups = "smoke")
	public void afterclass() {
		driver.quit();
	}
	
	@BeforeMethod(groups = "smoke")
	public void beforemethod() throws IOException {
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
		
		//test case start
		driver.get(URL);
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getSIGNIN().click();
	}
	
	@AfterMethod(groups = "smoke")
	public void aftermethod() {
		//test case start
		HomePage hp = new HomePage(driver);
		
		//WebElement usericon = hp.getUSERICON();
		//wlib.doubleclcikonelement(driver, usericon);
		//hp.getLOGOUT().click();
		WebElement usericon = hp.getUSERICON();
		wlib.doubleclcikonelement(driver, usericon);
		hp.getLOGOUT().click();
		
		 
		
		
}
}
