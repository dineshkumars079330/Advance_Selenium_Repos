package com.DemoWebShop_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addresses_page {
	
	public Addresses_page(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
@FindBy(xpath = "//input[@value='Add new']")
private WebElement addnewbtn;

@FindBy(xpath = "//input[@value='Edit']")
private List<WebElement> editbtn;

@FindBy(xpath = "//input[@value='Delete']")
private List<WebElement> deletebtn;

public WebElement getAddnewbtn() {
	return addnewbtn;
}

public List<WebElement> getEditbtn() {
	return editbtn;
}

public List<WebElement> getDeletebtn() {
	return deletebtn;
}

}
