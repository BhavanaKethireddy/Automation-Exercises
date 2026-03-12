package PageMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class productsPage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	public By allProductsVerify = By.cssSelector("h2[class='title text-center']");
	public By productsList = By.xpath("//div[@class='features_items']/div");
	public By productNumber = By.xpath("//a[@href='/product_details/1']");
	public By searchproduct = By.cssSelector("input[id='search_product']");
	public By productSearch = By.cssSelector("i[class='fa fa-search']");
	public By searchedTxtVerify = By.xpath("//h2[@class='title text-center']");
	public By searchedproducts = By.xpath("//div[@class='features_items']/div[@class='col-sm-4']");

	public productsPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	/* 
	 * Verify user is navigated to ALL PRODUCTS page successfully 
	 */

	public void allProductsVerification(String productsText) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsVerify)).getText(),
					productsText);
			System.out.println("All Products Page visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in All Products Page Verification");
		}
	}

	/* 
	 * Verify the products list is visible 
	 */

	public void productsVisability() {
		List<WebElement> products = driver.findElements(productsList);
		if (products.size() != 0) {
			System.out.println("Products are visible." + "Products Count: " + products.size());
		} else {
			System.out.println("!!NO products");
		}

		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(productNumber));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				element);
		wait.until(ExpectedConditions.elementToBeClickable(element)).click(); // Click on 'View Product' of first
																				// product
		wait.until(ExpectedConditions.urlContains("product_details/1"));
	}

	/* 
	 * Enter product name in search input 
	 */

	public void enterSerachProduct(String productName) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchproduct)).sendKeys(productName);
		wait.until(ExpectedConditions.elementToBeClickable(productSearch)).click(); // click search button
	}

	/* 
	 * Verify 'SEARCHED PRODUCTS' is visible 
	 */

	public void seachedTxtVerification() {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(searchedTxtVerify)).getText(),
					"SEARCHED PRODUCTS");
			System.out.println("All Searched products Page visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in All SEached Products Page Verification");
		}
	}

	/* 
	 * Verify all the products related to search are visible 
	 */

	public void countSearchedProducts() {
		List<WebElement> allProducts = driver.findElements(searchedproducts);
		if (allProducts.size() != 0) {
			System.out.println("Searched Products are visible." + " Searched Products Count: " + allProducts.size());
		} else {
			System.out.println("!!NO SEarched products");
		}
	}
}