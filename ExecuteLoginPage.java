package com.EasyCalculation.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Helper.BrowserFactory;
import com.easyCalciulationPages.LoginEasyCalculate;

public class ExecuteLoginPage {
	@Test
	public void CheckValidateUser() {
		WebDriver driver=BrowserFactory.BrowserOptions("chrome","https://www.login.hiox.com/login?referrer=easycalculation.com");
		LoginEasyCalculate login  = PageFactory.initElements(driver, LoginEasyCalculate.class);
		login.login_Easy("souviklayek888", "Qwerty8458@");
	}
}
