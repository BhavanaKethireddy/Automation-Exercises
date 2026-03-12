package PageMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import BasePackage.BaseClass;

public class HomePage {

	private final WebDriver driver;
	private WebDriverWait wait;

	public By loginButton = By.xpath("//i[@class='fa fa-lock']");
	public By contactUsButton = By.xpath("//a[@href='/contact_us']");
	public By testCasesButton = By.xpath("//a[@href='/test_cases']/parent::li");
	public By scrollFooter = By.tagName("footer");
	public By subscriptionVerify = By.xpath("//div[@class='single-widget']/h2");
	public By subcrbnEmail = By.id("susbscribe_email");
	public By emailClick = By.cssSelector("i[class='fa fa-arrow-circle-o-right']");
	public By subVerify = By.id("success-subscribe");
	public By productsBtn = By.cssSelector("a[href='/products']");
	
	public HomePage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	/* 
	 * Verify that home page is visible successfully 
	 */
	public void verifyHomePage(String homeLink) {
		try {
			Assert.assertEquals(driver.getCurrentUrl(), homeLink);
			System.out.println("Home Page visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in home Page Verification");
		}
	}

	/* 
	 * Click on 'Signup / Login' button 
	 */
	public void loginButtonClick() {
		wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

	}

	/* 
	 * Click on 'Contact Us' button 
	 */
	public void contactUpButtonClick() {
		wait.until(ExpectedConditions.elementToBeClickable(contactUsButton)).click();

	}

	/* 
	 * Verify that home page title is visible successfully 
	 */
	public void verifyTitle(String title) {
		try {
			Assert.assertEquals(driver.getTitle(), title);
			System.out.println("Home Page title visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in home Page title Verification");
		}
	}
	
	/* 
	 * Click on 'Test Cases' button 
	 */
	public void testCasesClick() {
		wait.until(ExpectedConditions.elementToBeClickable(testCasesButton)).click();
	}
	
	/* 
	 * Scroll down to footer 
	 */
	public void scrollToFooter() {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(scrollFooter));
	}
	
	/* 
	 * Verify text 'SUBSCRIPTION' 
	 */
	public void subscriptionTxtVerification(String subText) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionVerify)).getText(), subText);
			System.out.println("Subscription Text visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in Subscription Text Verification");
		}
	}
	
	/* 
	 * Enter email address in input 
	 */
	public void enterSubcrtnEmailClick(String mail) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(subcrbnEmail)).sendKeys(mail);
		wait.until(ExpectedConditions.elementToBeClickable(emailClick)).click();  //click arrow button
		
	}
	
	/* 
	 * Verify success message 'You have been successfully subscribed!' is visible 
	 */
	public void subSuccessVerification(String subSuccessText) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(subVerify)).getText(), subSuccessText);
			System.out.println("Subscribtion Success Message visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in Subscribtion Success Message Verification");
		}
	}
	
	/* 
	 * Click on 'Products' button 
	 */
	public void productsBtnClick() {
		wait.until(ExpectedConditions.elementToBeClickable(productsBtn)).click();
		wait.until(ExpectedConditions.urlContains("/products"));
	}
}
