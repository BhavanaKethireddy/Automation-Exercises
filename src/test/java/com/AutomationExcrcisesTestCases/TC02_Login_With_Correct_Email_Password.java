package com.AutomationExcrcisesTestCases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC02_Login_With_Correct_Email_Password extends BaseClass{
	
	@Test
	public void test() {
		
		HomePage home = new HomePage(driver, wait);
        signUpPage signUp = new signUpPage(driver, wait);
        userHomePage userHome = new userHomePage(driver, wait);
        accountDeletionPage accDeletion = new accountDeletionPage(driver, wait);
        
        System.out.println("-----Test Case 02-----");
		home.verifyHomePage("https://automationexercise.com/");
		home.loginButtonClick();
		signUp.loginValidation("Login to your account");
		signUp.login("kethii@gmail.com", "123");
		userHome.userCreationVerify("Logged in as Bhavana");
		userHome.userDeleteBtn();
		accDeletion.actDeleteVerify("ACCOUNT DELETED!");
	}

}
