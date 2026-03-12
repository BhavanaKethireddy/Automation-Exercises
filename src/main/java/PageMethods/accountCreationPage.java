package PageMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import BasePackage.BaseClass;

public class accountCreationPage {
	private final WebDriver driver;
	private final WebDriverWait wait;

	public By actSuccess = By.xpath("//h2[@class='title text-center']/b");
	public By continueBtn = By.cssSelector("a[data-qa='continue-button']");

	public accountCreationPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	/* 
	 * Verify that 'ACCOUNT CREATED!' is visible 
	 */
	
	public void actSuccessVerify(String accSuccessMsg) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(actSuccess)).getText(),
					accSuccessMsg);
			System.out.println("Account Created Successfully.");
		} catch (Exception e) {
			System.out.println("!!Error in Account creation page");
		}
	}
	
	/* 
	 * Click 'Continue' button 
	 */

	public void clickContinueBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
	}
}
