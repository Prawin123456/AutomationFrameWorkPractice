package dataprovider_001;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo {

	@Test
	public void sampleloginTest(String username,String password) {
		System.out.println("logged in using :"+username+" and " +password);
	}
	
	@DataProvider(name="datasupplier")
	public Object[][] datasupplyMethod() {
		Object [][] data = {{"aman","123"},{"ram","345"},{"renu","789"}};
		return data;
	}
	
}
