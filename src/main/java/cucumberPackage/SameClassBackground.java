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

public class SameClassBackground {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	
	

@Given("open the website sc")
public void open_the_website_sc() {
	 WebDriverManager.chromedriver().setup();
	   WebDriver driver = new ChromeDriver();
	    wait = new WebDriverWait(driver,10);
	   js = (JavascriptExecutor)driver;
	   driver.get("https://www.redbus.in");
	   driver.manage().window().maximize();
}

@When("enter from valuesc")
public void enter_from_valuesc() {
	 WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
	   js.executeScript("arguments[0].click();",from);
	  
	   WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
	  from2.clear();
	  from2.sendKeys("Chennai");
	  WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Tambaram, Chennai']")));
	
	  dd1.click();
}

@When("enter To valuesc")
public void enter_to_valuesc() {
	 WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
	   js.executeScript("arguments[0].click();", to);
	   
	   WebElement to2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
	   to2.clear();
		  to2.sendKeys("Salem");
		  WebElement dd2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Salem New Bus Stand, Salem']")));
		  dd2.click();
}

@When("enter date valuesc")
public void enter_date_valuesc() {
	  WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='dateInputWrapper___c7fbb9 dateHighlight___8b6a87']")));
	   date.click();
	   
	   WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='icon icon-arrow arrow___8b9155 right___d93b9b ']")));
	   next.click();
	   
	   WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='date___c6296c available___71e080  calendarDate'])[5] ")));
	   nextdate.click();
}

@When("Click on search busessc")
public void click_on_search_busessc() {
	WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
	Search.click();
}

@When("enter from value2sc")
public void enter_from_value2sc() {
	WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
	  js.executeScript("arguments[0].click();",from);
	  
	   WebElement from2 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
	  from2.clear();
	  from2.sendKeys("Chennai");
	  WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='CMBT, Chennai, Chennai']")));
	
	  dd1.click();
}

@When("enter To value2sc")
public void enter_to_value2sc() {
	  WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
	  js.executeScript("arguments[0].click();", to);
	   
	   WebElement to2 =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
	   to2.clear();
		  to2.sendKeys("Coimbatore");
		  WebElement dd2= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Omni Bus Stand, Coimbatore']")));
		  dd2.click();
}

@When("enter date value2sc")
public void enter_date_value2sc() {
	WebElement date =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='dateInputWrapper___c7fbb9 dateHighlight___8b6a87']")));
	   date.click();
	   
	   WebElement next =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='icon icon-arrow arrow___8b9155 right___d93b9b ']")));
	   next.click();
	   
	   WebElement nextdate =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='date___c6296c available___71e080  calendarDate'])[7] ")));
	   nextdate.click();
}

@When("Click on search buses2sc")
public void click_on_search_buses2sc() {
	WebElement Search =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
	Search.click();
}

}
