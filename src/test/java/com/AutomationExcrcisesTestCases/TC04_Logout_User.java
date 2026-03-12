package com.AutomationExcrcisesTestCases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import BasePackage.BaseClass;
import PageMethods.*;

public class TC04_Logout_User extends BaseClass{
	
	@Test
	public void test() {
	
		HomePage home = new HomePage(driver, wait);
        signUpPage signUp = new signUpPage(driver, wait);
        userHomePage userHome = new userHomePage(driver, wait);
        
        System.out.println("-----Test Case 04-----");
		home.verifyHomePage("https://automationexercise.com/");
		home.loginButtonClick();
		signUp.loginValidation("Login to your account");
		signUp.login("kethi@gmail.com", "123");  //Enter correct email address and password
		userHome.logoutBtnClick();
		signUp.loginValidation("Login to your account");
	}
}
