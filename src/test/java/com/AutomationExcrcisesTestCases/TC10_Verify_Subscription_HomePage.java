package com.AutomationExcrcisesTestCases;

import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC10_Verify_Subscription_HomePage extends BaseClass{
	@Test
	public void test() {
		HomePage home = new HomePage(driver, wait);
        
        System.out.println("-----Test Case 10-----");
        home.verifyHomePage("https://automationexercise.com/");
        home.scrollToFooter();
		home.subscriptionTxtVerification("SUBSCRIPTION");
		home.enterSubcrtnEmailClick("bhavs@gmail.com");
		home.subSuccessVerification("You have been successfully subscribed!");
	}

}
