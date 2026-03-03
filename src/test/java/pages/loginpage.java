package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage {
	
	@FindBy(id ="user-name")
	WebElement uname;
	
	@FindBy(id ="password")
	WebElement pwd;
	
	@FindBy(id ="login-button")
	WebElement loginBtn;
	
	public loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void loginIntoApp(String strUser, String strPwd) {
		uname.sendKeys(strUser);
		pwd.sendKeys(strPwd);
		loginBtn.click();
	}
   
	
}
