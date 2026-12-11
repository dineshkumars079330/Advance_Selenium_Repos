package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.BaseTest;
import com.DemoWebShop_POM.Addresses_page;
import com.DemoWebShop_POM.NewAddress_page;

public class TC_001_UserIsAbleToAddAddressOrNot_Test extends BaseTest {
	
	@Test
	public void addaddress() throws EncryptedDocumentException, IOException, InterruptedException {
		
		System.out.println("Add address script running");
		webdriverutil.JavaScriptClick(driver,homepage.getAddresseslink());
		
		Addresses_page addresses=new Addresses_page(driver);
		webdriverutil.JavaScriptClick(driver,addresses.getAddnewbtn());
		
		NewAddress_page addaddress=new NewAddress_page(driver);
		addaddress.getFirstnametextfield().sendKeys(fileut.readDataFromExcelFile("Sheet1", 1, 0));
		addaddress.getLastnametextfield().sendKeys(fileut.readDataFromExcelFile("Sheet1", 1, 1));
		addaddress.getEmailtextfield().sendKeys(fileut.readDataFromExcelFile("Sheet1", 1, 2));
		
		webdriverutil.SelectByVisibleText(addaddress.getCountrydropdown(), fileut.readDataFromExcelFile("Sheet1", 1, 3));
		
		addaddress.getCitytextfield().sendKeys(fileut.readDataFromExcelFile("Sheet1", 1, 4));
		addaddress.getAddress1textfield().sendKeys(fileut.readDataFromExcelFile("Sheet1", 1, 5));
		addaddress.getZipcodetextfield().sendKeys(fileut.readDataFromExcelFile("Sheet1", 1, 6));
		addaddress.getPhonenumbertextfield().sendKeys(fileut.readDataFromExcelFile("Sheet1", 1, 7));
		addaddress.getSavebtn().click();
		
		Thread.sleep(3000);
		webdriverutil.CaptureWebPageScreenshot(driver);
	}

}
