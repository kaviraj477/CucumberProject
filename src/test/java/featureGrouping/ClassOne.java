package featureGrouping;



import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ClassOne {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	@Given("open the website in class1 {string}")
	public void open_the_website_in_class1(String string) { // feature file website string value is passed as arguments here
		 WebDriverManager.chromedriver().setup();
		   WebDriver driver = new ChromeDriver();
		    wait = new WebDriverWait(driver,10);
		   js = (JavascriptExecutor)driver;
		   driver.get(string);
		   driver.manage().window().maximize();
	}

	@When("enter from value via one dimensional list in class1")
	public void enter_from_value_via_one_dimensional_list_in_class1(DataTable class1) { // since we are providing multiple values we use DataTable to execute one at a time
List <String> pplfrom = class1.asList(); // asList converts any array into list of elements
		
		WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
		   js.executeScript("arguments[0].click();",from);
		  
		   WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
		  from2.clear();
		  from2.sendKeys("Chennai");
		  WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+pplfrom.get(3)+"']")));
		
		  dd1.click();
	}

	@When("enter To value sp via one dimensional map in class2")
	public void enter_to_value_sp_via_one_dimensional_map_in_class2(DataTable class1) { // mutiple values are passed as DataTable one by one
     Map<String, String> pplMap = class1.asMap(String.class, String.class); // .class is a syntax and is added to datatype , as map converts it into map
		
		WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___454b3c '])[1]")));
		   js.executeScript("arguments[0].click();", to);
		   
		   WebElement to2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
		   to2.clear();
			  to2.sendKeys("Salem");
			  WebElement dd2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+pplMap.get("Destination 1")+"']")));
			  dd2.click();
	}

	@When("enter date value in class1")
	public void enter_date_value_in_class1() {
		 WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='dateInputWrapper___c7fbb9 dateHighlight___8b6a87']")));
		   date.click();
		   
		   WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='icon icon-arrow arrow___8b9155 right___d93b9b ']")));
		   next.click();
		   
		   WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='date___c6296c available___71e080  calendarDate'])[5] ")));
		   nextdate.click();
	}

	@When("Click on search buses sp class1")
	public void click_on_search_buses_sp_class1() {
		WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
		Search.click();
	}

}
