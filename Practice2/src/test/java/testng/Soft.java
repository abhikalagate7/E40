package testng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft {
	
	@Test
	public void sample()
	{
	String Expected="ninza";
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("http://49.249.28.218:8098/");
	String actual=driver.getTitle();
	SoftAssert soft = new SoftAssert();
	soft.assertEquals(actual, Expected);
	System.out.println("hello bro");
	soft.assertAll();
	}

}

