package com.AutomationExcrcisesTestCases;

import org.testng.annotations.Test;
import BasePackage.BaseClass;
import PageMethods.*;

public class TC06_Contact_Us_Form extends BaseClass{
	
	@Test
	public void Test() throws InterruptedException {
		HomePage home = new HomePage(driver, wait);
        contactUsPage contactUs = new contactUsPage(driver, wait);
        
        System.out.println("-----Test Case 06-----");
        home.verifyHomePage("https://automationexercise.com/");
        home.contactUpButtonClick();
		contactUs.contactDetails("Bhavs", "bhavs@gmail.com", "Unable to login", "getting error-while logging");
        contactUs.alertClick("OK");
		contactUs.contactSucMsgVerification("Success! Your details have been submitted successfully.");
		contactUs.homeBtnClick();
		home.verifyTitle("Automation Exercise");
	}
}
