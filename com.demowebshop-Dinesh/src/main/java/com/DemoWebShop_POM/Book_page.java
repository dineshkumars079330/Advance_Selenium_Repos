package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Book_page {
	public Book_page(WebDriver driver) {
		PageFactory.initElements(driver,this);		
	}

	@FindBy(xpath = "//input[@value='Add to cart']")
	private WebElement addtocartbtn;
	
	@FindBy(xpath = "//span[text()='Shopping cart']")
	private WebElement shoppingcartlink;

	public WebElement getAddtocartbtn() {
		return addtocartbtn;
	}

	public WebElement getShoppingcartlink() {
		return shoppingcartlink;
	}
}
