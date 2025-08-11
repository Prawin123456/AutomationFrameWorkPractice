package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	
	public RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	private WebElement name;
	
	@FindBy(xpath = "//input[@data-qa='signup-email']")
	private WebElement email;
	
	@FindBy(xpath = "//button[normalize-space()='Signup']")
	private WebElement signupbutton;
	
	@FindBy(xpath = "//input[@id='id_gender1']")
	private WebElement MrButton;
	
	@FindBy(xpath = "//input[@id='password']")
	private WebElement password;
	
	@FindBy(xpath = "//select[@id='days']")
	private WebElement day;
	
	@FindBy(xpath = "//select[@id='months']")
	private WebElement month;
	
	@FindBy(xpath = "//select[@id='years']")
	private WebElement year;
	
	@FindBy(xpath = "//input[@id='newsletter']")
	private WebElement newsleter;
	
	@FindBy(xpath = "//input[@id='first_name']")
	private WebElement firstname;
	
	@FindBy(xpath = "//input[@id='last_name']")
	private WebElement Lastname;
	

	
	@FindBy(xpath = "//input[@id='company']")
	private WebElement companyname;
	
	@FindBy(xpath = "//input[@id='address1']")
	private WebElement address1;
	
	@FindBy(xpath = "//select[@id='country']")
	private WebElement country;
	
	@FindBy(xpath = "//input[@id='state']")
	private WebElement state;
	
	@FindBy(xpath = "//input[@id='city']")
	private WebElement city;
	
	
	
	@FindBy(xpath = "//input[@id='zipcode']")
	private WebElement zipcode;
	
	@FindBy(xpath = "//input[@id='mobile_number']")
	private WebElement mobileNumber;
	
	@FindBy(xpath = "//button[normalize-space()='Create Account']")
	
	private WebElement clickcreateAccount;

	public WebElement getName() {
		return name;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getSignupbutton() {
		return signupbutton;
	}

	public WebElement getMrButton() {
		return MrButton;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getDay() {
		return day;
	}

	public WebElement getMonth() {
		return month;
	}

	public WebElement getYear() {
		return year;
	}

	public WebElement getNewsleter() {
		return newsleter;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return Lastname;
	}

	public WebElement getCompanyname() {
		return companyname;
	}

	public WebElement getAddress1() {
		return address1;
	}

	public WebElement getCountry() {
		return country;
	}

	public WebElement getState() {
		return state;
	}

	public WebElement getCity() {
		return city;
	}

	public WebElement getZipcode() {
		return zipcode;
	}

	public WebElement getMobileNumber() {
		return mobileNumber;
	}

	public WebElement getClickcreateAccount() {
		return clickcreateAccount;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
