package com.AutomationExcrcisesTestCases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC01_Register_User extends BaseClass{

	@Test
	public void test() {

		HomePage home = new HomePage(driver, wait);
        signUpPage signUp = new signUpPage(driver, wait);
        accountDetailsPage accDetails = new accountDetailsPage(driver, wait);
        accountCreationPage accCreation = new accountCreationPage(driver, wait);
        userHomePage userHome = new userHomePage(driver, wait);
        accountDeletionPage accDeletion = new accountDeletionPage(driver, wait);
        
		home.verifyHomePage("https://automationexercise.com/");
		home.loginButtonClick();
		signUp.signUpValidation("New User Signup!");
		signUp.signUp("Bhavana", "kethiiiii@gmail.com");
		accDetails.accountVerification("ENTER ACCOUNT INFORMATION");
		accDetails.accountInfo("Mrs","123",2,"June",2019);
		accDetails.clickCheckBoxs();
		accDetails.addressInfo("kethireddy", "Bhavana", "WIPRO,","Banglore","Kodathi");
		accDetails.selectCmpltAdr("India","Andhra Pradesh","Anantapur", 515511);
		accDetails.enterPhNumber(1234567890);
		accDetails.createButtonClick();
		accCreation.actSuccessVerify("ACCOUNT CREATED!");
		accCreation.clickContinueBtn();
		userHome.userCreationVerify("Logged in as Bhavana");
		userHome.userDeleteBtn();
		accDeletion.actDeleteVerify("ACCOUNT DELETED!");
		accDeletion.continueClick();
	}
}
