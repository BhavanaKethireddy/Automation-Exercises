package PageMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import BasePackage.BaseClass;

public class accountDeletionPage {
	
	private final WebDriver driver;
	private final WebDriverWait wait;

	public By userDelete = By.xpath("//h2[@data-qa='account-deleted']/b");
	public By continueBtn = By.cssSelector("a[data-qa='continue-button']");

	public accountDeletionPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	/* 
	 * Verify that 'ACCOUNT DELETED!' is visible 
	 */
	public void actDeleteVerify(String accDeletionMsg) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(userDelete)).getText(),
					accDeletionMsg);
			System.out.println("Account Deleted Successfully.");
		} catch (Exception e) {
			System.out.println("!!Error in Account Deletion page");
		}
	}

	/* 
	 * click 'Continue' button 
	 */
	public void continueClick() {
		wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
	}
}
