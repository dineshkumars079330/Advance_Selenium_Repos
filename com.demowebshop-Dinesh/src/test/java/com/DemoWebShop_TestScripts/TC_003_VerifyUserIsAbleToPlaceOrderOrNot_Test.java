package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.BaseTest;
import com.DemoWebShop_POM.Book_page;
import com.DemoWebShop_POM.Checkout_page;
import com.DemoWebShop_POM.Shoppingcart_page;

public class TC_003_VerifyUserIsAbleToPlaceOrderOrNot_Test extends BaseTest {
	
	@Test
	public void placeorder() throws IOException, InterruptedException {
		
		homepage.getSearchtextfield().sendKeys(fileut.readDataFromPropertyFile("productname"));
		homepage.getSearchbtn().click();
		
		Book_page bk=new Book_page(driver);
		webdriverutil.JavaScriptClick(driver,bk.getAddtocartbtn());
		Thread.sleep(2000);
		bk.getShoppingcartlink().click();
		
		Shoppingcart_page sp=new Shoppingcart_page(driver);
		sp.getTermsofservicecheckbox().click();
		sp.getCheckoutbtn().click();
		
		Checkout_page cp=new Checkout_page(driver);
		cp.getContinuebtn().get(0).click();
		cp.getContinuebtn().get(1).click();
		cp.getContinuebtn().get(2).click();
		cp.getContinuebtn().get(3).click();
		cp.getContinuebtn().get(4).click();
		cp.getConfirmbtn().click();
		cp.getOrderdetailslink().click();
		
		webdriverutil.CaptureWebPageScreenshot(driver);
	}

}
