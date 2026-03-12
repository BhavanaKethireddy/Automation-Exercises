package com.AutomationExcrcisesTestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import BasePackage.BaseClass;
import PageMethods.*;

public class TC08_Verify_AllProducts_ProductDetail_Page extends BaseClass{
	@Test
	public void test() {
		HomePage home = new HomePage(driver, wait);
        productsPage products = new productsPage(driver, wait);
        productsDetails proDetail = new productsDetails(driver, wait);
        
        System.out.println("-----Test Case 08-----");
        home.verifyHomePage("https://automationexercise.com/");
        home.productsBtnClick();
        products.allProductsVerification("ALL PRODUCTS");
        products.productsVisability();
        proDetail.productDetailsVerification();
        boolean[] r = proDetail.productDetails();
     // If want an overall assertion:
        Assert.assertTrue(r[0] && r[1] && r[2] && r[3] && r[4] && r[5],"One or more product details are missing!");

        Assert.assertTrue(r[0], "Product name not visible");
        Assert.assertTrue(r[1], "Product category not visible");
        Assert.assertTrue(r[2], "Price not visible");
        Assert.assertTrue(r[3], "Availability not visible");
        Assert.assertTrue(r[4], "Condition not visible");
        Assert.assertTrue(r[5], "Brand not visible");
	}

}
