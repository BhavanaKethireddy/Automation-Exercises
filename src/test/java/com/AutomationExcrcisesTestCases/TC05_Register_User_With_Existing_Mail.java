package com.AutomationExcrcisesTestCases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC05_Register_User_With_Existing_Mail extends BaseClass{
	
	@Test
	public void test() {
		
		HomePage home = new HomePage(driver, wait);
        signUpPage signUp = new signUpPage(driver, wait);
        
        System.out.println("-----Test Case 05-----");
		home.verifyHomePage("https://automationexercise.com/");
		home.loginButtonClick();
		signUp.signUpValidation("New User Signup!");
		signUp.signUp("Bhavana", "kbhavana@gmail.com"); //Enter name and already registered email address
		signUp.signErrorVlidation("Email Address already exist!");
	}
}
