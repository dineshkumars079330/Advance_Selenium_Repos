package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_page {
	public Home_page(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(partialLinkText = "Log out")
	private WebElement logoutbtn;
	
	@FindBy(partialLinkText = "Addresses")
	private WebElement addresseslink;

	@FindBy(id = "small-searchterms")
	private WebElement searchtextfield;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchbtn;
	
	public WebElement getSearchtextfield() {
		return searchtextfield;
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}

	public WebElement getLogoutbtn() {
		return logoutbtn;
	}

	public WebElement getAddresseslink() {
		return addresseslink;
	}
	
}
