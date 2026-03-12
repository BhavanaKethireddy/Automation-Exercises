package PageMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import BasePackage.BaseClass;

public class accountDetailsPage {
	
	private final WebDriver driver;
	private final WebDriverWait wait;

	public static By accountVerify = By.xpath("//div[@class='login-form']/h2");
	// public static By title = By.xpath("//input[@value='Mrs']");
	public By password = By.cssSelector("input[type='password']");
	public By date = By.id("days");
	public By month = By.id("months");
	public By year = By.id("years");
	public By checkBox1 = By.xpath("//input[@name='newsletter']");
	public By checkBox2 = By.name("optin");
	public By first_name = By.id("first_name");
	public By last_name = By.id("last_name");
	public By company = By.cssSelector("input[data-qa='company']");
	public By address1 = By.id("address1");
	public By address2 = By.id("address2");
	public By country = By.id("country");
	public By state = By.id("state");
	public By city = By.xpath("//input[@data-qa='city']");
	public By zipCode = By.xpath("//input[@data-qa='zipcode']");
	public By phNumber = By.cssSelector("input[data-qa='mobile_number']");
	public By createButton = By.cssSelector("button[data-qa='create-account']");

	public accountDetailsPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	/* 
	 * Verify that 'ENTER ACCOUNT INFORMATION' is visible 
	 */
	public void accountVerification(String accountText) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(accountVerify)).getText(),
					accountText);
			System.out.println("Account Details page successfully Verified.");
		} catch (Exception e) {
			System.out.println("!!Error in account details page");
		}
	}

	/* 
	 * Fill details: Title, Name, Email, Password, Date of birth 
	 */
	public void accountInfo(String titText, String pwd, int dat, String mon, int yea) {
		By title = By.xpath("//input[@value= '" + titText + "']");
		wait.until(ExpectedConditions.elementToBeClickable(title)).click();
		wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(pwd);
		WebElement d = wait.until(ExpectedConditions.visibilityOfElementLocated(date));
		WebElement m = wait.until(ExpectedConditions.visibilityOfElementLocated(month));
		WebElement y = wait.until(ExpectedConditions.visibilityOfElementLocated(year));
		Select selDate = new Select(d);
		selDate.selectByVisibleText(String.valueOf(dat));
		Select selMonth = new Select(m);
		selMonth.selectByVisibleText(String.valueOf(mon));
		Select selYear = new Select(y);
		selYear.selectByVisibleText(String.valueOf(yea));
	}

	/* Select checkbox 'Sign up for our newsletter!'
	 * Select checkbox 'Receive special offers from our partners!'
	 */
	public void clickCheckBoxs() {
		wait.until(ExpectedConditions.elementToBeClickable(checkBox1)).click();
		wait.until(ExpectedConditions.elementToBeClickable(checkBox2)).click();
	}

	/*
	 * Fill details: First name, Last name, Company, Address, Address2 
	 */
	public void addressInfo(String firstName, String LastName, String companyName, String addres1, String addres2) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(first_name)).sendKeys(firstName);
		wait.until(ExpectedConditions.visibilityOfElementLocated(last_name)).sendKeys(LastName);
		wait.until(ExpectedConditions.visibilityOfElementLocated(company)).sendKeys(companyName);
		wait.until(ExpectedConditions.visibilityOfElementLocated(address1)).sendKeys(addres1);
		wait.until(ExpectedConditions.visibilityOfElementLocated(address2)).sendKeys(addres2);
	}

	/*
	 * Fill: Country, State, City, Zipcode,
	 */
	public void selectCmpltAdr(String ctry, String sta, String cit, int code) {
		WebElement cou = wait.until(ExpectedConditions.elementToBeClickable(country));
		Select sel = new Select(cou);
		sel.selectByValue(ctry);
		wait.until(ExpectedConditions.visibilityOfElementLocated(state)).sendKeys(sta);
		wait.until(ExpectedConditions.visibilityOfElementLocated(city)).sendKeys(cit);
		wait.until(ExpectedConditions.visibilityOfElementLocated(zipCode)).sendKeys(String.valueOf(code));
	}

	/*
	 * Fill: Mobile Number 
	 */
	public void enterPhNumber(int num) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(phNumber)).sendKeys(String.valueOf(num));
	}
	
	/* 
	 * Click 'Create Account button' 
	 */
	public void createButtonClick() {
		wait.until(ExpectedConditions.elementToBeClickable(createButton)).click();
	}
}
