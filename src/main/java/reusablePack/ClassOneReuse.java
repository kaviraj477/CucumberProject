package reusablePack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;


public class ClassOneReuse {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	public ReusableClassSource objvar = new ReusableClassSource();

@Given("open the driver")
public void open_the_driver() {
	   //objvar.methodDriver();
	   //objvar.methodWait();
	   js = (JavascriptExecutor)driver;
}

@When("open the website reusable {string}")
public void open_the_website_reusable(String url) {
	
	objvar.methodWebsite(url);
}

@When("enter from value via one dimensional list reusable")
public void enter_from_value_via_one_dimensional_list_reusable(DataTable FFdata) {
	
	
	objvar.methodFrom(FFdata, "Chennai");
	
}

@When("enter To value sp via one dimensional map reusable")
public void enter_to_value_sp_via_one_dimensional_map_reusable(DataTable pplMapvar) {

	objvar.methodTo(pplMapvar, "Salem");
}

@When("enter date value sp reusable")
public void enter_date_value_sp_reusable() {

	
	objvar.methodDate();
}

@When("Click on search buses sp reusable")
public void click_on_search_buses_sp_reusable() {

	
	objvar.methodSearch();
}

@When("The available buses are")
public void the_available_buses_are() {
   List <String> availablebuses = objvar.methodBuslist();
   System.out.println(availablebuses);
  
}

@When("The prices are")
public void the_prices_are() {
	wait = objvar.methodWait();
	List <WebElement> Price = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains(@class,'finalFare___91a7d5')]")));
	
	List <String> PriceList=objvar.methodprice(Price);
	System.out.println(PriceList);
}

}
