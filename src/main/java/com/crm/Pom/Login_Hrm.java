package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Hrm{
	@FindBy (name = "username")
	private WebElement username;
	
	@FindBy(name = "password")
	private WebElement password;
	
	@FindBy(xpath = "//button [@type=' submit' ]")
	private WebElement loginButton;
	
	public void Login (WebDriver driver) {
	PageFactory.initElements(driver, this);
	}
	
	public WebElement username() {
		return username;
	}
	public WebElement password() { 
		return password;
	
	}
	public WebElement login() {
		return loginButton;
	}
}