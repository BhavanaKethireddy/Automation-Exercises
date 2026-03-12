package PageMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import BasePackage.BaseClass;

public class signUpPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public By signUpverify = By.xpath("//div[@class='signup-form']//h2");
	public By name = By.cssSelector("input[placeholder='Name']");
	public By email = By.cssSelector("input[data-qa='signup-email']");
	public By signupButton = By.cssSelector("button[data-qa='signup-button']");
	public By loginverify = By.xpath("//div[@class='login-form']/h2");
	public By emailLogin = By.xpath("//input[@data-qa='login-email']");
	public By password = By.xpath("//input[@data-qa='login-password']");
	public By loginButton = By.xpath("//button[@data-qa='login-button']");
	public By loginErrorMsg = By.xpath("//form[@action='/login']/p");
	public By signUpError = By.xpath("//form[@action='/signup']/p");
	
	public signUpPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	/* 
	 * Verify 'New User Signup!' is visible 
	 */
	public void signUpValidation(String signUpText) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(signUpverify)).getText(),
					signUpText);
			System.out.println("SignUp page verified.");
		} catch (Exception e) {
			System.out.println("!!Error in Sign Up Page");
		}
	}

	/* 
	 * Enter name and email address 
	 */
	public void signUp(String userName, String mail) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys(userName);
		wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(mail);
		wait.until(ExpectedConditions.visibilityOfElementLocated(signupButton)).click();    //Click 'Signup' button
	}

	/* 
	 * Verify 'Login to your account' is visible 
	 */
	public void loginValidation(String loginVerify) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.elementToBeClickable(loginverify)).getText(),
					loginVerify);
			System.out.println("Login page verified.");
		} catch (Exception e) {
			System.out.println("!!Error in Login Page");
		}
	}
	
	/* 
	 * Enter correct email address and password 
	 */
	public void login(String email, String pwd) {
		wait.until(ExpectedConditions.elementToBeClickable(emailLogin)).sendKeys(email);
		wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(pwd);
		wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click(); //Click 'login' button
	}

	/* 
	 * Verify error 'Your email or password is incorrect!' is visible 
	 */
	public void loginErrorVlidation(String loginError) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.elementToBeClickable(loginErrorMsg)).getText(),
					loginError);
			System.out.println("Login Error Message verified.");
		} catch (Exception e) {
			System.out.println("!!Error in Login Error Message Page");
		}
	}

	/* 
	 * Verify error 'Email Address already exist!' is visible 
	 */
	public void signErrorVlidation(String signUpErrorMsg) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.elementToBeClickable(signUpError)).getText(),
					signUpErrorMsg);
			System.out.println("signup Error Message verified.");
		} catch (Exception e) {
			System.out.println("!!Error in signup Error Message Page");
		}
	}
}
