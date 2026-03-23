package campaign;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listener.Listnerimplementation.class)
public class CreateCampaignTest extends BaseClass 
{
	@Test(groups = "smoke")
	public void CreateCampaignWithMandatoryFiledTest() throws EncryptedDocumentException, IOException 
	{
		
		
		
		//methos la call kel ref var ne
		String CAMPAIGNNAME = elib.toReadDataFromExcel("Sheet1", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("Sheet1", 1, 1);
		String STATUS = elib.toReadDataFromExcel("Sheet1", 1, 2);
		
		
		//test case start 
		HomePage hp = new HomePage(driver);
		hp.getCREATECAMPAIGNWB().click();
		
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		String cp =CAMPAIGNNAME+jlib.randomalphabet();  //hi line asseration chya velela add keli agodr hi line khalchya line la hoti sendkeys chya aat
		ccp.getCAMPAIGNNAMEWE().sendKeys(cp);
		ccp.getCAMPAIGNSTATUSWE().sendKeys(STATUS);
		WebElement ts = ccp.getTARGETSIZEWE();
		ts.clear();
		ts.sendKeys(TARGETSIZE);
		ccp.getCREATECAMPAIGNBUTTON().click();
		
		WebElement toastmsg = hp.getTOASTMSG();
		wlib.explicitwait(driver, toastmsg);
		String msg = toastmsg.getText();   //asseration chya velelea comment krtat
		System.out.println(msg);
		Assert.assertEquals(msg, "Campaign " + cp + " Successfully Added");
		
		
      }
	
	@Test(groups = "smoke")
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException {
		String CAMPAIGNNAME = elib.toReadDataFromExcel("Sheet1", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("Sheet1", 1, 1);
		String STATUS = elib.toReadDataFromExcel("Sheet1", 1, 2);
		
		//code start for home page
		HomePage hp = new HomePage(driver);
		hp.getCREATECAMPAIGNWB().click();
		//create campaign page
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		String cp=CAMPAIGNNAME+jlib.randomalphabet();
		ccp.getCAMPAIGNNAMEWE().sendKeys(cp);
		ccp.getCAMPAIGNSTATUSWE().sendKeys(STATUS);
		WebElement ts = ccp.getTARGETSIZEWE();
		ts.clear();
		ts.sendKeys(TARGETSIZE);
		ccp.getCREATECAMPAIGNBUTTON().click();
		
		WebElement toastmsg = hp.getTOASTMSG();
		wlib.explicitwait(driver, toastmsg);
		String msg=toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg, "Campaign "+ cp +" Successfully Added");
		
		
		
		//ith ata if esle chya jagi assertion yenar
	
   }
	
	@Test
	public void createCampaignWithExpectedDateTest() 
	{
		
	}
	

 }

