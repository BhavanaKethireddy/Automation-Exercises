package PageMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import BasePackage.BaseClass;

public class userHomePage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	public By user = By.xpath("//i[@class='fa fa-user']/parent::a");
	public By userDeleteBtn = By.xpath("//a[@href='/delete_account']");
	public By logoutButton = By.xpath("//a[@href='/logout']");

	public userHomePage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	/* 
	 * Verify that 'Logged in as username' is visible 
	 */
	public void userCreationVerify(String userName) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(user)).getText(),
					userName);
			System.out.println("User Account Created Successfully.");
		} catch (Exception e) {
			System.out.println("!!Error in User creation page");
		}
	}
	
	/* 
	 * Click 'Delete Account' button 
	 */
	public void userDeleteBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(userDeleteBtn)).click();
	}

	/* 
	 * Click 'Logout' button 
	 */
	public void logoutBtnClick() {
		wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
	}
}
