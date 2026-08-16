package hooksPack;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import reusablePack.ReusableClassSource;

public class HooksClass {
	
	BaseClassHooks hookobj = new BaseClassHooks();
	
	@Before 
	public void hookmeth1 (Scenario Sn) {
		
		hookobj.hooksDriver();
		hookobj.hooksWait();
		hookobj.hooksWebsite(hookobj.hooksProperties("url")); //string value must be equal to key value set in .properties file
		                                                     // "url" = url = www.redbus.in ---> both string and key valueof properties must be equal
		hookobj.writeProperties("facebook", "www.facebook.com", "secondWebsite");
		
		byte [] byteVar = ((TakesScreenshot)hookobj.driver).getScreenshotAs(OutputType.BYTES);
		Sn.attach(byteVar, "image/png", "opening ss");
		
	}
   @After
   public void hookmeth2 (Scenario an) {
	   
	   byte [] byteVar = ((TakesScreenshot)hookobj.driver).getScreenshotAs(OutputType.BYTES);
		an.attach(byteVar, "image/png", "ending ss");
	   hookobj.hooksquit();
   }
}
