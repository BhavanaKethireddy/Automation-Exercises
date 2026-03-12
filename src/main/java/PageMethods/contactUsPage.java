package PageMethods;

import java.nio.file.Paths;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class contactUsPage {
	private final WebDriver driver;
	private final WebDriverWait wait;
	Alert alert;
	
	public By textVerify = By.xpath("//div[@class='contact-form']//h2");
	public By name = By.cssSelector("input[data-qa='name']");
	public By email = By.cssSelector("input[data-qa='email']");
	public By subject = By.cssSelector("input[data-qa='subject']");
	public By message = By.cssSelector("textarea[data-qa='message']");
	public By fileUpload = By.name("upload_file");
	public By submitButton = By.cssSelector("input[name='submit']");
	public By contactSucMsg = By.xpath("//div[@class='status alert alert-success']");
	public By homeButton = By.cssSelector("a[class='btn btn-success']");

	public contactUsPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	/* 
	 * Verify 'GET IN TOUCH' is visible 
	 */
	public void textValidation() {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(textVerify)).getText(),
					"Get In Touch");
			System.out.println("Contat Us page text verified.");
		} catch (Exception e) {
			System.out.println("!!Error in Contact Us page");
		}
	}
	
	/* 
	 * Enter name, email, subject and message, upload file 
	 */
	public void contactDetails(String userName, String userEmail, String sub, String msg) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys(userName);
		wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(userEmail);
		wait.until(ExpectedConditions.visibilityOfElementLocated(subject)).sendKeys(sub);
		wait.until(ExpectedConditions.visibilityOfElementLocated(message)).sendKeys(msg);
		wait.until(ExpectedConditions.visibilityOfElementLocated(fileUpload)).sendKeys(Paths.get("C:\\Users\\KE20587631\\Downloads\\upload.txt").toAbsolutePath().toString());
		wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click(); // submit button click
	}
	
	/* 
	 * Change to alert and click OK button 
	 */
	public void alertClick(String alertMsg) {
		alert = driver.switchTo().alert();
		if(alertMsg.equalsIgnoreCase("OK"))
			alert.accept();
		else if(alertMsg.equalsIgnoreCase("dismiss"))
			alert.dismiss();
		else
			System.out.println("No alert message found!!");
	
	}
	
	/*
	 * Verify success message 'Success! Your details have been submitted successfully.' is visible
	 */
	public void contactSucMsgVerification(String contactUsSuccessMsg) {
		try {
			Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(contactSucMsg)).getText(),
				contactUsSuccessMsg);
			System.out.println("Contact us page message verified.");
		} catch(Exception e) {
			System.out.println("!!Error in contact success page");
		}
	}
	
	/* 
	 * Click 'Home' button  
	 */
	public void homeBtnClick() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(homeButton)).click();
		Thread.sleep(4000);
	}
}
