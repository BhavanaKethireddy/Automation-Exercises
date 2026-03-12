package com.AutomationExcrcisesTestCases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC03_Login_With_Incorrect_Email_Password extends BaseClass{
	
	@Test
	public void test() {
		HomePage home = new HomePage(driver, wait);
        signUpPage signUp = new signUpPage(driver, wait);
        userHomePage userHome = new userHomePage(driver, wait);
        
        System.out.println("-----Test Case 03-----");
		home.verifyHomePage("https://automationexercise.com/");
		home.loginButtonClick();
		signUp.loginValidation("Login to your account");
		signUp.login("a@gmail.com", "123");
		signUp.loginErrorVlidation("Your email or password is incorrect!");
	}
}
