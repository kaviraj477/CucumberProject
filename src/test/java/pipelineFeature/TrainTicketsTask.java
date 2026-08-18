package pipelineFeature;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TrainTicketsTask {
	

	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	@Given("open the Train booking website {string}")
	public void open_the_train_booking_website(String url) {
		 WebDriverManager.chromedriver().setup();
		   WebDriver driver = new ChromeDriver();
		    wait = new WebDriverWait(driver,10);
		   js = (JavascriptExecutor)driver;
		   driver.get(url);
		   driver.manage().window().maximize();
	}

	@When("enter Train route from value {string}")
	public void enter_train_route_from_value(String FromData) throws Exception {
		WebElement fromplace = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@aria-label='Train tickets']")));
		   js.executeScript("arguments[0].click();",fromplace);
		   WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'placeHolderContainer')])[1]")));
		 js.executeScript("window.scrollTo(0, 0);");
		  
		  
		   js.executeScript("arguments[0].click();",from2);
		   WebElement from3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='src-search-input']")));
		   js.executeScript("arguments[0].click();",from3);
		   js.executeScript("window.scrollTo(0, 0);");
		
		  from3.sendKeys("Chennai");
		
		  WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+FromData+"']")));
		
		  dd1.click();
		  Thread.sleep(2000);
		  }

	@When("enter Train route To value {string}")
	public void enter_train_route_to_value(String ToData) throws Exception {
		
		WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'placeHolderContainer')])[2]")));
		 js.executeScript("window.scrollTo(0, 0);");
	
		   js.executeScript("arguments[0].click();",from2);
		   WebElement from3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='dst-search-input']")));
		   js.executeScript("arguments[0].click();",from3);
		 	
		   from3.sendKeys("Delhi");
		  WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+ToData+"']")));
		  dd1.click();
		Thread.sleep(2000);
	 
	}

	@When("enter Train trip date  {string}")
	public void enter_train_trip_date(String DateValue) {
		WebElement dateval = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'dateInputWrapper')]")));
		  dateval.click();
		   WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@aria-label='Next month, September 2026']")));
		  next.click();
		   
		   WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='date___5379aa available___cab7fd   calendarDate'])["+DateValue+"] ")));
		   nextdate.click();
	}

	@When("Click on search Train")
	public void click_on_search_train() {
		
		
		WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='primaryButton___c6dabc searchButtonWrapper___3c43aa ']")));
		Search.click();
	}

}
