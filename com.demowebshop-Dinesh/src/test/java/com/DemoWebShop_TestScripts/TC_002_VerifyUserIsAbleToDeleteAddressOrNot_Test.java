package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.BaseTest;
import com.DemoWebShop_POM.Addresses_page;

public class TC_002_VerifyUserIsAbleToDeleteAddressOrNot_Test extends BaseTest{
	
	@Test
	public void deleteAddress() throws InterruptedException, IOException {
		
		webdriverutil.JavaScriptClick(driver,homepage.getAddresseslink());
		
		Addresses_page ap=new Addresses_page(driver);
		ap.getDeletebtn().get(0).click();
		
		webdriverutil.JavaScriptConfirmPopup(driver);
		Thread.sleep(3000);
		driver.navigate().refresh();
		
		webdriverutil.CaptureWebPageScreenshot(driver);
	}

}
