package cucumberPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleFn2 {
	

	
	
	@When("enter from value2")
	public void enter_from_value2() {
		WebElement from = MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
		   MultipleFn.js.executeScript("arguments[0].click();",from);
		  
		   WebElement from2 = MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
		  from2.clear();
		  from2.sendKeys("Chennai");
		  WebElement dd1 = MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='CMBT, Chennai, Chennai']")));
		
		  dd1.click();
	}

	@When("enter To value2")
	public void enter_to_value2() {
		  WebElement to = MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
		   MultipleFn.js.executeScript("arguments[0].click();", to);
		   
		   WebElement to2 =  MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
		   to2.clear();
			  to2.sendKeys("Coimbatore");
			  WebElement dd2= MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Omni Bus Stand, Coimbatore']")));
			  dd2.click();
	}

	@When("enter date value2")
	public void enter_date_value2() {

		 WebElement date =  MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='dateInputWrapper___c7fbb9 dateHighlight___8b6a87']")));
		   date.click();
		   
		   WebElement next =  MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='icon icon-arrow arrow___8b9155 right___d93b9b ']")));
		   next.click();
		   
		   WebElement nextdate =  MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='date___c6296c available___71e080  calendarDate'])[20] ")));
		   nextdate.click();
	}

	@When("Click on search buses2")
	public void click_on_search_buses2() {
		
			
			
			WebElement Search =  MultipleFn.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
			Search.click();
	}

}
