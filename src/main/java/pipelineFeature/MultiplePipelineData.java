package pipelineFeature;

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

public class MultiplePipelineData {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	@Given("open the website mpl {string}")
	public void open_the_website_mpl(String url) {
		 WebDriverManager.chromedriver().setup();
		   WebDriver driver = new ChromeDriver();
		    wait = new WebDriverWait(driver,10);
		   js = (JavascriptExecutor)driver;
		   driver.get(url);
		   driver.manage().window().maximize();
	}

	@When("enter from value mppl {string}")
	public void enter_from_value_mppl(String FromData) {
		WebElement fromplace = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
		   js.executeScript("arguments[0].click();",fromplace);
		  
		   WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
		  from2.clear();
		  from2.sendKeys("Chennai");
		  WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+FromData+"']")));
		
		  dd1.click();
	}

	@When("enter To value mpl {string}")
	public void enter_to_value_mpl(String ToData) {
		  WebElement toplace = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
		   js.executeScript("arguments[0].click();", toplace);
		   
		   WebElement to2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
		   to2.clear();
			  to2.sendKeys("Salem");
			  WebElement dd2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+ToData+"']")));
			  dd2.click();
	}

	@When("enter date value mpl {string}")
	public void enter_date_value_mpl(String DateValue) {
		 WebElement dateval = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='dateInputWrapper___c7fbb9 dateHighlight___8b6a87']")));
		   dateval.click();
		   
		   WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='icon icon-arrow arrow___8b9155 right___d93b9b ']")));
		   next.click();
		   
		   WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='date___c6296c available___71e080  calendarDate'])["+DateValue+"] ")));
		   nextdate.click();
	}

	@When("Click on search buses mpl")
	public void click_on_search_buses_mpl() {
		WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
		Search.click();
	}

}
