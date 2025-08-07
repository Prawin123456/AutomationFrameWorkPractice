package dataprovider_001;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Test(dataProvider = "create")
public class DataProvider_01 {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
	             }

	
	@Test
	void testlogin() throws InterruptedException {
		driver.get("https://www.tutorialspoint.com/");
		driver.findElement(By.linkText("Login")).click();
		driver.findElement(By.xpath("//input[@id=\"txtLoginEmailId\"]")).sendKeys("abc@123");
		driver.findElement(By.xpath("//input[@id='txtLoginPassword']")).sendKeys("abc@123");
		driver.findElement(By.xpath("//button[@id='submitLogin']")).click();
		Thread.sleep(2000);
		
		boolean status = driver.findElement(By.xpath("")).isDisplayed();

		if(status==true) {
			driver.findElement(By.xpath("")).click();
			org.testng.Assert.assertTrue(true);
		}
		else {
			org.testng.Assert.fail();
		}
		
		
	}
	
	
	@AfterClass
	void teardown() {
		
		driver.close();
		
	}
	
	@DataProvider(name="create")
	Object[] []logindata()
	{
		Object [][] data= 
			{
				
				{"abc@gamil.com","test123"},
				{"abc@gamil.com","test345"},
				{"abc@gamil.com","test567"},
		   
			};
	
	
		   return data; 
		
	}
}
	
	
	

