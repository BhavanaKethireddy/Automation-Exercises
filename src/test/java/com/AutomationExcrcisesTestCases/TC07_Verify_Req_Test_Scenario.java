package com.AutomationExcrcisesTestCases;

import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC07_Verify_Req_Test_Scenario extends BaseClass{
	@Test
	public void test() {
		HomePage home = new HomePage(driver, wait);
        testCasesPage testCases = new testCasesPage(driver, wait);
        
        System.out.println("-----Test Case 07-----");
        home.verifyHomePage("https://automationexercise.com/");
        home.testCasesClick();
		testCases.testCasesVerification("TEST CASES");
	}

}
