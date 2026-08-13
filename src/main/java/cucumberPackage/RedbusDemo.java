package cucumberPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class RedbusDemo {
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	public static List<WebElement> busNames;
	

@Given("Launch the application.")
public void launch_the_application() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    wait = new WebDriverWait(driver,30);
    js= (JavascriptExecutor)driver;
    driver.get("https://www.redbus.in/");
    driver.manage().window().maximize();
  
}

 
@When("click from Location")
public void click_from_location() {
	 wait = new WebDriverWait(driver,10);

	  WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
	   js.executeScript("arguments[0].click();",from);
	  
	   WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
	  from2.clear();
	  from2.sendKeys("Chennai");
	  WebElement dd1=driver.findElement(By.xpath("//div[text()='Perungalathur']"));
	  dd1.click();
}



@When("Enter To Location")
public void enter_to_location()  {
  
   wait = new WebDriverWait(driver,10);
   
   WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
   js.executeScript("arguments[0].click();", to);
   
   WebElement to2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
   to2.clear();
	  to2.sendKeys("Salem");
	  WebElement dd2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Salem New Bus Stand, Salem']")));
	  dd2.click();
   
   

}

@When("Select Onward date.")
public void select_onward_date() {
   wait = new WebDriverWait(driver, 10);
   
   WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='dateInputWrapper___c7fbb9 dateHighlight___8b6a87']")));
   date.click();
   
   WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='icon icon-arrow arrow___8b9155 right___d93b9b ']")));
   next.click();
   
   WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='date___c6296c available___71e080  calendarDate'])[5] ")));
   nextdate.click();
      
   
}

@When("Click on search buses.")
public void click_on_search_buses() {
    wait= new WebDriverWait(driver,10);
	
	WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
	Search.click();
}

@Then("Verify whether the available buses are displayed .")
public void verify_whether_the_available_buses_are_displayed() {
	WebElement arrow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Price')]")));
	boolean b1 = arrow.isDisplayed();
	System.out.println("The available buses displayed? "+b1);
}





@When("Click on sort by price Ascending order option.")
public void click_on_sort_by_price_ascending_order_option() {
	WebElement arrow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Price')]")));
	
   js.executeScript("arguments[0].scrollIntoView({block:'center'});", arrow);
   js.executeScript("arguments[0].click();", arrow);

}



@When("getting the buses list")
public static void getting_the_buses_list() {
	
	 wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.cssSelector("div[class*='travelsName']")
		    ));
	 
	 busNames = driver.findElements(
			
		    By.cssSelector("div[class*='travelsName']")
		);
	
	System.out.println("Buses Found: " + busNames.size());

		for (WebElement buslist : busNames) {
		    System.out.println(buslist.getText());
		    
		    
		}
}

@When("getting the price list")
public void getting_the_price_list() throws Exception {
    wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("p[class*='finalFare']")));
    
    List <WebElement> price = driver.findElements(By.cssSelector("p[class*='finalFare']"));
    System.out.println("PriceList"+price.size());
    
    for (WebElement pricelist: price) {
    	System.out.println(pricelist.getText());
   
    }
    Thread.sleep(20000);
}

@Then("Select a bus \\(OR) view seats on the bus with higher rating.")
public void select_a_bus_or_view_seats_on_the_bus_with_higher_rating() {
    WebElement choosebus= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[text()='KPS Travelss'])[1]")));
    js.executeScript("arguments[0].scrollIntoView({block:'center'});",choosebus);

    choosebus.click();
    
}



@Then("Select a seat on lower deck middle seat.")
public void select_a_seat_on_lower_deck_middle_seat() {
    WebElement seat= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@xmlns='http://www.w3.org/2000/svg'])[10]")));
    seat.click();
}

@Then("Click on select boarding and dropping points.")
public void click_on_select_boarding_and_dropping_points() {
   WebElement submit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='primaryButton___a26a7d button___9f7500 ']")));
   submit.click();
}

@Then("Verify whether this option displays the list of boarding and dropping points available.")
public void verify_whether_this_option_displays_the_list_of_boarding_and_dropping_points_available() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("Select required boarding and dropping points.")
public void select_required_boarding_and_dropping_points() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("Select boarding point and dropping points.")
public void select_boarding_point_and_dropping_points() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("Enter your contact and Email informations.")
public void enter_your_contact_and_email_informations() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("Submit booking.")
public void submit_booking() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}



}
