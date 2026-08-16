package reusablePack;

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
import io.github.bonigarcia.wdm.WebDriverManager;

public class ReusableClassSource {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	
	public void methodDriver () {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
	}
	
	public WebDriverWait methodWait () {
		 wait = new WebDriverWait (driver,10);
		 return wait;
		
	}
	
	public void methodWebsite (String s1) { //string var can be same or different compared to implementing class
		driver.get(s1);
		driver.manage().window().maximize();
	}
	
	public static void methodJavascript (WebElement jsweb) {
		js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click;", jsweb);
	}
	
	public void methodFrom (DataTable data, String keys) {
	List <String>list= data.asList();
	 WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___62e99d '])[1]")));
	methodJavascript(from);
	WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
	from2.clear();
	from2.sendKeys(keys);
	WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+list.get(1)+"']")));
    dd1.click();
}
	
	public void methodTo (DataTable DataTo, String ToString) {
		
		Map<String, String> pplMap = DataTo.asMap(String.class, String.class);
		
		WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'srcDestWrapper___62e99d ')])[2]")));
		   js.executeScript("arguments[0].click();", to);
		   
		   WebElement to2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
		   to2.clear();
			  to2.sendKeys(ToString);
			  WebElement dd2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+pplMap.get("Destination 2")+"']")));
			  dd2.click();	
		
	}
		
		public void methodDate () {
			
			 WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'dateInputWrapper___ebf03c dateHighlight___1ae069')]")));
			   date.click();
			   
			   WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[contains(@class,'icon icon-arrow arrow___8de3c7 right___98d21f ')]")));
			   next.click();
			   
			   WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'date___f2c1d6 available___f1ce64  calendarDate')])[11]")));
			   nextdate.click();
			
		}
		
		public void methodSearch () {
			WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
			Search.click();
		}
		
		public static List<String> methodBuslist () {
			List <WebElement> bs = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='travelsName___fce308']")));
			List <String> Allbuses = new ArrayList <> ();
			for (WebElement bslist : bs) {
			Allbuses.add(bslist.getText());
			
			
			}
			return Allbuses;
		}
		
		public List<String> methodprice (List <WebElement> Price) {
			//List <WebElement> Price = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains(@class,'finalFare___91a7d5')]")));
			List <String> s1 = new ArrayList<>();
			for (WebElement F1:Price) {
				s1.add(F1.getText());
			}
			return s1;
			
		}
		
		public void methodquit () {
			driver.quit();
		}
			
	
	
}
