package PageMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class productsDetails {
	private final WebDriver driver;
	private WebDriverWait wait;

	public static By productDetailVerify = By.xpath("//div[@class='product-details']");
	public static By verifyProductName = By.xpath("//h2[text()='Blue Top']");
	public static By verifyCategoryName = By.xpath("//p[text()='Category: Women > Tops']");
	public static By verifyPrice = By.xpath("//span[text()='Rs. 500']");
	public static By verifyAvailability = By.xpath("//p[text()=' In Stock']");
	public static By verifyCondition = By.xpath("//p[text()=' New']");
	public static By verifyBrand = By.xpath("//p[text()=' Polo']");

	public productsDetails(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	/*
	 * User is landed to product detail page
	 */
	public void productDetailsVerification() {
		try {
			Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/product_details/1");
			System.out.println("Product Details visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in All Product details Verification");
		}
	}

	/*
	 * Verify that detail detail is visible: product name, category, price,
	 * availability, condition, brand
	 */
	public boolean[] productDetails() {
		boolean[] detail = new boolean[6];
		detail[0] = (wait.until(ExpectedConditions.visibilityOfElementLocated(verifyProductName))).isDisplayed();
		detail[1] = (wait.until(ExpectedConditions.visibilityOfElementLocated(verifyCategoryName))).isDisplayed();
		detail[2] = (wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPrice))).isDisplayed();
		detail[3] = (wait.until(ExpectedConditions.visibilityOfElementLocated(verifyAvailability))).isDisplayed();
		detail[4] = (wait.until(ExpectedConditions.visibilityOfElementLocated(verifyCondition))).isDisplayed();
		detail[5] = (wait.until(ExpectedConditions.visibilityOfElementLocated(verifyBrand))).isDisplayed();

		return detail;
	}
}
