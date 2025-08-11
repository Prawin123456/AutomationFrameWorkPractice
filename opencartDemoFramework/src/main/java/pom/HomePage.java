package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
   public HomePage(WebDriver driver) {
	   PageFactory.initElements(driver, this);
   }

   
   @FindBy(xpath = "//b[normalize-space()='PRAWIN KUMAR']")
   private WebElement verifyAccount;
   
   @FindBy(xpath = "//a[normalize-space()='Delete Account']")
   private WebElement DeleteAccount;
   
   @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
   private WebElement clickOnSignupAccount;
   
   @FindBy(xpath = "//a[@class='btn btn-primary']")
   private WebElement continueAccount;

   public WebElement getVerifyAccount() {
	return verifyAccount;
   }

   public WebElement getDeleteAccount() {
	return DeleteAccount;
   }

   public WebElement getClickOnSignupAccount() {
	return clickOnSignupAccount;
   }

   public WebElement getContinueAccount() {
	return continueAccount;
   }
   
   
}
