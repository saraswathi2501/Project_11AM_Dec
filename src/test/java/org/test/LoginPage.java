package org.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {
	
//	with page factory---constructor,encapsulation
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	@CacheLookup
	@FindBy (name="email")
	private WebElement user;
	
	@FindBys({@FindBy (name="pass"),@FindBy(xpath="//input[@type='password']")})
	private WebElement pass;
	
	@FindAll({@FindBy (xpath="//span[text()='Log in']"),@FindBy(name="button")})
	private WebElement btn;

	public WebElement getUser() {
		return user;
	}

	public WebElement getPass() {
		return pass;
	}

	public WebElement getBtn() {
		return btn;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
