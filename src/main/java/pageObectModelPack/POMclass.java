package pageObectModelPack;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

    public class POMclass {
    public POMclass (WebDriver driver) {
	      PageFactory.initElements(driver, this);
	       }

   
     
     public WebElement getFrom() {
		return from;
	}
     
     @FindBy(xpath= "(//div[@class='srcDestWrapper___62e99d '])[1]")
     private WebElement from;

     
	 public WebElement getFrom2() {
		 return from2;
	 }
	 
	 @FindBy(xpath= "//input[@id='srcinput']")
     private WebElement from2;

	 public WebElement getTo() {
		 return to;
	 }

	 public WebElement getTo2() {
		 return to2;
	 }

	 public WebElement getDate() {
		 return date;
	 }

	 public WebElement getNext() {
		 return next;
	 }

	 public WebElement getNextdate() {
		 return nextdate;
	 }

	 public WebElement getSearch() {
		 return search;
	 }

	
	 
	 
	     
     public List<WebElement> getBs() {
		return bs;
	}




	 public List<WebElement> getPrice() {
		 return price;
	 }



	 public void setPrice(List<WebElement> price) {
		 this.price = price;
	 }

	 @FindBy(xpath= "(//div[contains(@class,'srcDestWrapper___62e99d ')])[2]")
	     private WebElement to;
	     
	 @FindBy(xpath= "//input[@id='destinput']")
	     private WebElement to2;

	 @FindBy(xpath= "//div[contains(@class,'dateInputWrapper___ebf03c dateHighlight___1ae069')]")
     private WebElement date;
     
     @FindBy(xpath= "//i[contains(@class,'icon icon-arrow arrow___8de3c7 right___98d21f ')]")
     private WebElement next;
     
     @FindBy(xpath= "(//div[contains(@class,'date___f2c1d6 available___f1ce64  calendarDate')])[11]")
     private WebElement nextdate;
     
     @FindBy(xpath= "(//*[contains(text(),'Search buses')])[1]")
     private WebElement search;
     
     @FindBy(xpath= "//div[@class='travelsName___fce308']")
     private List<WebElement> bs;
     
     @FindBy(xpath= "//p[contains(@class,'finalFare___91a7d5')]")
     private List<WebElement> price;
     
     
}