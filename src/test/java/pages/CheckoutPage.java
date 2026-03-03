package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

	
	@FindBy(id="first-name")
	WebElement inputfirstname;
	
	@FindBy(id="last-name")
	WebElement inputlastname;
	
	@FindBy(id="postal-code")
	WebElement inputpostalname;
	
	@FindBy(id="continue")
	WebElement btnclick;
	
	
	
	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
				
	}
	
	 public void filldetails(String strfirstUser, String strlastPwd, String strpostalcode) 
	 {
		 inputfirstname.sendKeys(strfirstUser);
			inputlastname.sendKeys(strlastPwd);
			inputpostalname.sendKeys(strpostalcode);
			btnclick.click();
}

}