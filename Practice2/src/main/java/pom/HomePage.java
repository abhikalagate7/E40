package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText="Products")
	private WebElement PRODUCTS;
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement CREATECAMPAIGNWB;
	
	@FindBy(xpath="//div[@class='user-icon']")
	private WebElement USERICON;
	
	@FindBy(xpath="//div[contains(text(),'Logout')]")
	private WebElement LOGOUT;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement TOASTMSG;

	public WebElement getPRODUCTS() {
		return PRODUCTS;
	}

	public WebElement getCREATECAMPAIGNWB() {
		return CREATECAMPAIGNWB;
	}

	public WebElement getUSERICON() {
		return USERICON;
	}

	public WebElement getLOGOUT() {
		return LOGOUT;
	}

	public WebElement getTOASTMSG() {
		return TOASTMSG;
	}
}
