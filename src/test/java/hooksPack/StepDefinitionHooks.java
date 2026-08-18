package hooksPack;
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

public class StepDefinitionHooks {
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	 BaseClassHooks objvar= new BaseClassHooks();
	
	
     @Given("open the driver hooks basic")
	public void open_the_driver_hooks() {
		 js = (JavascriptExecutor)driver;
	}

	@When("open the website hooks basic")

	public void open_the_website_hooks() {
		//objvar.hooksWebsite();
	}

	@When("enter from value via one dimensional list hooks basic")
	
	public void enter_from_value_via_one_dimensional_list_hooks(DataTable dataTable) {
		objvar.hooksFrom(dataTable, "Chennai");
	}

	@When("enter To value sp via one dimensional map hooks basic")

	public void enter_to_value_sp_via_one_dimensional_map_hooks(DataTable dataTable) {
		objvar.hooksTo(dataTable, "Salem");
	}

	@When("enter date value hooks basic")
	
	public void enter_date_value_hooks() {
		objvar.hooksDate();
	}

	@When("Click on search buses hooks basic")
	
	public void click_on_search_buses_hooks() {
		objvar.hooksSearch();
	}

	@When("The available hooks basic")
	
	public void the_available_hooks() {
		  List <String> availablebuses = objvar.hooksBuslist();
		   System.out.println(availablebuses);
	}

	
	@When("The prices are hooks basic")
	
	public void the_prices_are_hooks() {
		wait = objvar.hooksWait();
		List <WebElement> Price = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains(@class,'finalFare___91a7d5')]")));
		
		List <String> PriceList=objvar.hooksprice(Price);
		System.out.println(PriceList);
	}
}
