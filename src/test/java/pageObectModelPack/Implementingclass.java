package pageObectModelPack;
import java.util.ArrayList;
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

public class Implementingclass {
	
	public static WebDriver ddriver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	POMclass objPOM = new POMclass(ddriver);
	
	@Given("open the driver POM")
	public void open_the_driver_pom() {
		 WebDriverManager.chromedriver().setup();
		 ddriver = new ChromeDriver();
		    wait = new WebDriverWait(ddriver,10);
		   js = (JavascriptExecutor)ddriver;
		   objPOM = new POMclass(ddriver);
	}

	@When("open the website POM {string}")
	public void open_the_website_pom(String url) {
	
		ddriver.get(url);
		   ddriver.manage().window().maximize();
	}

	@When("enter from value via one dimensional list POM")
	public void enter_from_value_via_one_dimensional_list_pom(DataTable data) throws Exception {
		List <String>list= data.asList();
		// WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___62e99d '])[1]")));
		 js = (JavascriptExecutor)ddriver;
			//js.executeScript("arguments[0].click;", from);
		 js.executeScript("arguments[0].click();", objPOM.getFrom());
		 
		//WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
		//from2.clear();
		 objPOM.getFrom2().clear();
		 
		//from2.sendKeys("Chennai");
		objPOM.getFrom2().sendKeys("Chennai");
		WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+list.get(1)+"']")));
	    dd1.click();
	}

	@When("enter To value sp via one dimensional map POM")
	public void enter_to_value_sp_via_one_dimensional_map_pom(DataTable DataTo) throws Exception {
		Map<String, String> pplMap = DataTo.asMap(String.class, String.class);
		
		//WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'srcDestWrapper___62e99d ')])[2]")));
		   js.executeScript("arguments[0].click();", objPOM.getTo());
		   
		  // WebElement to2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
		   objPOM.getTo2().clear();
			 objPOM.getTo2().sendKeys("Salem");
			  WebElement dd2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+pplMap.get("Destination 2")+"']")));
			  dd2.click();	
	}

	@When("enter date value POM")
	public void enter_date_value_pom() {
		// WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'dateInputWrapper___ebf03c dateHighlight___1ae069')]")));
		   objPOM.getDate().click();
		   
		   //WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[contains(@class,'icon icon-arrow arrow___8de3c7 right___98d21f ')]")));
		   objPOM.getNext().click();
		   
		  // WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'date___f2c1d6 available___f1ce64  calendarDate')])[11]")));
		   objPOM.getNextdate().click();
	}

	@When("Click on search buses POM")
	public void click_on_search_buses_pom() {
		//WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
		objPOM.getSearch().click();
	}

	@When("The available buses are POM")
	public void  the_available_buses_are_pom() throws Exception {
		//List <WebElement> bs = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='travelsName___fce308']")));
		List <String> Allbuses = new ArrayList <> ();
		Thread.sleep(3000);
		for (WebElement bslist : objPOM.getBs()) {
		Allbuses.add(bslist.getText());
		
		
		}
		 System.out.println(Allbuses);
		//return Allbuses;
	}

	@When("The prices are POM")
	public void the_prices_are_pom() throws Exception {
		
		
		//List <WebElement> Price = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains(@class,'finalFare___91a7d5')]")));
		List <String> s1 = new ArrayList<>();
		Thread.sleep(3000);
		for (WebElement F1: objPOM.getPrice()) {
			s1.add(F1.getText());
			
		}
	
		
	
		System.out.println(s1);

}}
