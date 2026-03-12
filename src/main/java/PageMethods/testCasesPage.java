package PageMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class testCasesPage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	public By testCasesVerify = By.xpath("//h2[@class='title text-center']/b");

	public testCasesPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	/*
	 * Verify user is navigated to test cases page successfully 
	 */
	public void testCasesVerification(String testCasesMsg) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(testCasesVerify)).getText(), testCasesMsg);
			System.out.println("TestCases Page visability Successfull.");
		} catch (Exception e) {
			System.out.println("!!Error in TestCases Page Verification");
		}
	}
}
