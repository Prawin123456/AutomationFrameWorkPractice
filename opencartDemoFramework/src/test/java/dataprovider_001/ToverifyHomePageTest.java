package dataprovider_001;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import genericUtility.BaseClass;
import pom.HomePage;

public class ToverifyHomePageTest extends BaseClass {
	
	@Test(enabled = false)
	public void toVerifyingHomePageTest_002() {
		
		HomePage hp=new HomePage(driver);
		
		hp.getVerifyAccount().getText();
		
		Reporter.log("Account successfully verifyied...");
		
		hp.getDeleteAccount().click();
		Reporter.log("Account successfully deleted...");
		
		hp.getClickOnSignupAccount().click();
		Reporter.log("Account successfully click on signup...");
		
		hp.getContinueAccount().click();
		
		
	}
	
	
	

}
