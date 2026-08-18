package hooksPack;



import java.io.File;
import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.datatable.DataTable;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClassHooks {
	
	

		
		public static WebDriver driver;
		public static WebDriverWait wait;
		public  static JavascriptExecutor js;
		
		
		public void hooksDriver () {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			
		}
		
		public WebDriverWait hooksWait () {
			 wait = new WebDriverWait (driver,10);
			 return wait;
			
		}
		
		public void hooksWebsite (String s1) { //string var can be same or different compared to implementing class
			driver.get(s1);
			driver.manage().window().maximize();
		}
		
		public static void hooksJavascript (WebElement jsweb) {
			js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].click;", jsweb);
		}
		
		public String hooksProperties (String PS)  {
			File F1 = new File (".\\src\\main\\resources\\Url.properties"); //it creates file object and points to a location ending with .properties
			try {
			FileInputStream F2 = new FileInputStream(F1); //previously pointed, now a connection is created via FileInputStream syntax 
			Properties P1 = new Properties ();   //creates a property object
			P1.load(F2); // the file accessed via F2 with the help of path located by F1 is now being loaded to a property object P1
			String S1 =(String) P1.get(PS); // (String) mentions that the content inside is only string datatype so load it in S1
			return S1;
			
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		return null;
		
		
		}
		
//		
		public void writeProperties (String keyvalue, String valuepair, String message) {
			File FW1 = new File (".\\src\\main\\resources\\Url.properties"); //it creates file object and points to a location ending with .properties
			Properties P2 = new Properties(); //creates a property object
		
	           try (FileInputStream FW2 = new FileInputStream(FW1)){ //previously pointed, now a connection is created via FileInputStream syntax 
	        	   P2.load(FW2);  // the file accessed via FW2 with the help of path located by FW1 is now being loaded to a property object P1
	           }catch (IOException e) {
	        	   e.printStackTrace();
	           }                             
                 P2.setProperty(keyvalue, valuepair); //this adds a new keyValue pair in property object P2
                  
                  try (FileOutputStream FOS = new FileOutputStream(FW1)){ //this creates a writing tube or function to the location FW1
                	  P2.store(FOS, message); //this adds inputs to the previously determined keyvalue pair titiles
                  } // by adding inputStream it loads the already present value into P2 from FW2 first (rather than creating a new connection by overwriting), 
                     // since P2 is already loaded with existing content via inputstream again writing it with outputstream don't overwrite 
	           catch (IOException e) {
	        	   e.printStackTrace();
	           }
	           
		}

		
		
		public void hooksFrom (DataTable data, String keys) {
		List <String>list= data.asList();
		 WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='srcDestWrapper___62e99d '])[1]")));
		hooksJavascript(from);
		WebElement from2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='srcinput']")));
		from2.clear();
		from2.sendKeys(keys);
		WebElement dd1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+list.get(1)+"']")));
	    dd1.click();
	}
		
		public void hooksTo (DataTable DataTo, String ToString) {
			
			Map<String, String> pplMap = DataTo.asMap(String.class, String.class);
			
			WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'srcDestWrapper___62e99d ')])[2]")));
			   js.executeScript("arguments[0].click();", to);
			   
			   WebElement to2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='destinput']")));
			   to2.clear();
				  to2.sendKeys(ToString);
				  WebElement dd2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='"+pplMap.get("Destination 2")+"']")));
				  dd2.click();	
			
		}
			
			public void hooksDate () {
				
				 WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'dateInputWrapper___ebf03c dateHighlight___1ae069')]")));
				   date.click();
				   
				   WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[contains(@class,'icon icon-arrow arrow___8de3c7 right___98d21f ')]")));
				   next.click();
				   
				   WebElement nextdate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'date___f2c1d6 available___f1ce64  calendarDate')])[11]")));
				   nextdate.click();
				
			}
			
			public void hooksSearch () {
				WebElement Search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[contains(text(),'Search buses')])[1]")));
				Search.click();
			}
			
      	public static List<String> hooksBuslist () {
				List <WebElement> bs = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='travelsName___fce308']")));
				List <String> Allbuses = new ArrayList <> ();
				for (WebElement bslist : bs) {
				Allbuses.add(bslist.getText());
				
				
				}
				return Allbuses;
			}
			
			public List<String> hooksprice (List <WebElement> Price) {
				//List <WebElement> Price = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains(@class,'finalFare___91a7d5')]")));
				List <String> s1 = new ArrayList<>();
				for (WebElement F1:Price) {
					s1.add(F1.getText());
				}
				return s1;
				
			}
			
			
			
			public void hooksquit () {
				driver.quit();
			}
				
		
		
	}



