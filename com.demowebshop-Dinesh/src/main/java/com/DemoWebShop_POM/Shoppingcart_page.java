package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Shoppingcart_page {
	public Shoppingcart_page(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
@FindBy(id = "termsofservice")
private WebElement termsofservicecheckbox;

@FindBy(id = "checkout")
private WebElement checkoutbtn;

public WebElement getTermsofservicecheckbox() {
	return termsofservicecheckbox;
}

public WebElement getCheckoutbtn() {
	return checkoutbtn;
}
}
