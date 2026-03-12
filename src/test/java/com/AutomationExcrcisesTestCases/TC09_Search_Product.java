package com.AutomationExcrcisesTestCases;

import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC09_Search_Product extends BaseClass{
	@Test
	public void test() {
		HomePage home = new HomePage(driver, wait);
        productsPage products = new productsPage(driver, wait);
        
        System.out.println("-----Test Case 09-----");
        home.verifyHomePage("https://automationexercise.com/");
        home.productsBtnClick();
        products.allProductsVerification("ALL PRODUCTS");
        products.enterSerachProduct("Jeans");
        products.seachedTxtVerification();
        products.countSearchedProducts();
	}
}
