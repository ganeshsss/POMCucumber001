package stepDefs;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.TestBase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductListPage;
import pages.loginpage;

public class PlaceOrderStepDef {
	WebDriver driver;
	loginpage loginPage;
	ProductListPage listPage;
	CartPage cartPage;
	CheckoutPage checkoutpage;
	WebDriverWait wait;
	
	public PlaceOrderStepDef() {
		driver = TestBase.getDriver();
		loginPage = new loginpage(driver);
		listPage = new ProductListPage(driver);
		cartPage = new CartPage(driver);
		checkoutpage = new CheckoutPage(driver);
		wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	}
	
	@Given("User is on login Page")
	public void user_is_on_login_page() {
		
		TestBase.openUrl("https://www.saucedemo.com/");
		
	}
	@When("User enters {string} and {string}")
	public void user_enters_and(String strUser, String strPwd) {
	    loginPage.loginIntoApp(strUser, strPwd);
	}
	@Then("User should be on Home page")
	public void user_should_be_on_home_page() {
		Assert.assertTrue(listPage.isHeaderDisp());
	    
	}
	
	@When("User add item to cart")
	public void user_add_item_to_cart() {
	    listPage.addITems("Sauce Labs Backpack", "Sauce Labs Bike Light");
	}
	@Then("Item must be added")
	public void item_must_be_added() {
	    listPage.navigateToCartPage();
	    
	    boolean isAdded = cartPage.isItemsAdded();
	    wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.html"));
	    Assert.assertTrue(isAdded);
	}
	
	@Given("User is on cart page")
	public void user_is_on_cart_page() {
	    listPage.navigateToCartPage();
	}
	@When("User do checkout")
	public void user_do_checkout() {
	   cartPage.chkoutOrder();
	}
	@Then("Should navigate to Checkot page")
	public void should_navigate_to_checkot_page() {
		checkoutpage.filldetails("ram", "kumar", "621021");
	}
	
	@Given("Cart must have items")
	public void cart_must_have_items() {
	    
	}
	@When("User delete an item")
	public void user_delete_an_item() {
	   
	}
	@Then("Should delete item from cart")
	public void should_delete_item_from_cart() {
	    
	}

}
