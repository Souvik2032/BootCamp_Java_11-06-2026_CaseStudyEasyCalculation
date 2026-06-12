package com.easyCalciulationPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class LoginEasyCalculate {
	WebDriver driver;
	public LoginEasyCalculate(WebDriver driver){
		this.driver=driver;
	}
	@FindBy(id ="log_email")
	WebElement email;
	
	@FindBy(id ="log_password")
	WebElement password;
	
	@FindBy(xpath ="//input[@name='log_submit']")
	WebElement loginbtn;
	
	public void login_Easy(String uname, String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	
	}
}
