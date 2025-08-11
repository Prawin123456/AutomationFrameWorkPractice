package dataprovider_001;

import java.io.Console;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;
import pom.RegisterPage;

public class CreateResgisterPageTest extends BaseClass {
	
	@Test
	public void tocreateRegisterPage_003() throws EncryptedDocumentException, IOException, InterruptedException {
		
		RegisterPage rp=new RegisterPage(driver);
		ExcelFileUtility eutil=new ExcelFileUtility();
		
		WebDriverUtility wutil=new WebDriverUtility();
		
		
		String name = eutil.toReadDataFromExcel("Sheet1", 0, 1);
		rp.getName().sendKeys(name);
		Reporter.log("name getting success");
		
		Thread.sleep(3000);
		
		
		String email = eutil.toReadDataFromExcel("Sheet1", 1, 1);
		rp.getEmail().sendKeys(email);
		Reporter.log("email getting success");
		
		
		rp.getSignupbutton().click();
		Reporter.log("click signup success");
		
		rp.getMrButton().click();
		Reporter.log("click mr success");
		
		String password = eutil.toReadDataFromExcel("Sheet1", 2, 1);
		rp.getPassword().sendKeys(password);
		Reporter.log("password getting success");
		
		wutil.ToHandleDropdown(rp.getDay(), 16);
		
		wutil.ToHandleDropdown(rp.getMonth(), 8);
		
		wutil.ToHandleDropdown(rp.getYear(), "1995");
		
		Thread.sleep(10000);
		
		
		
		
		String firstname = eutil.toReadDataFromExcel("Sheet1", 3, 1);
		rp.getFirstname().sendKeys(firstname);
		
		String lastname = eutil.toReadDataFromExcel("Sheet1", 4, 1);
		rp.getLastname().sendKeys(lastname);
		
		String address1 = eutil.toReadDataFromExcel("Sheet1", 5, 1);
		rp.getAddress1().sendKeys(address1);
		
		rp.getCompanyname().sendKeys("cisco");
		
		String country = eutil.toReadDataFromExcel("Sheet1", 6, 1);
		rp.getCountry().sendKeys(country);
		
		String State = eutil.toReadDataFromExcel("Sheet1", 7, 1);
		rp.getState().sendKeys(State);
		
		String city = eutil.toReadDataFromExcel("Sheet1", 8, 1);
		rp.getCity().sendKeys(city);
		
		String zipcode = eutil.toReadDataFromExcel("Sheet1", 9, 1);
		rp.getZipcode().sendKeys(zipcode);
		
		String mobile = eutil.toReadDataFromExcel("Sheet1", 10, 1);
		rp.getMobileNumber().sendKeys(mobile);
		
		rp.getClickcreateAccount().click();
		
		
		Thread.sleep(5000);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
