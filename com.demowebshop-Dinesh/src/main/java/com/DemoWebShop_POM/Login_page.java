package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {
public Login_page(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
@FindBy(id = "Email")
private WebElement emailtxtfield;

@FindBy(id="Password")
private WebElement passwordtxtfield;

@FindBy(xpath = "//input[@value='Log in']")
private WebElement loginbtn;

public WebElement getEmailtxtfield() {
	return emailtxtfield;
}

public WebElement getPasswordtxtfield() {
	return passwordtxtfield;
}

public WebElement getLoginbtn() {
	return loginbtn;
}
}
