package E_Commerce_Application_StepDefenitions;

import java.io.IOException;
import org.testng.Assert;
import E_Commerce_Application.TestComponents.BaseTest;
import E_Commerce_Application.pageObjects.cartPage;
import E_Commerce_Application.pageObjects.checkOutPage;
import E_Commerce_Application.pageObjects.confirmationPage;
import E_Commerce_Application.pageObjects.landingPage;
import E_Commerce_Application.pageObjects.ordersPage;
import E_Commerce_Application.pageObjects.productCatalogue;
import io.cucumber.java.en.*;

public class stepDefenitionImplementation extends BaseTest {
	
	public landingPage landingPage;
	public productCatalogue productCatalogue;
	public cartPage cartPage;
	public confirmationPage confirmationPage;
	public ordersPage orderPage;
	public checkOutPage checkOutPage;
	
	public String countryName = "india";
	
	 @Given("Navigate to Application login page")
	 public void Navigate_to_Application_login_page() throws IOException {
		 landingPage = launchApplication();
	 }
	 
	 @Given("^Logged in with (.+) and (.+)$")
		public void Submit_Logged_in_with_emailId_and_password(String emailId, String pwd) {
			productCatalogue = landingPage.loginApplication(emailId, pwd);
		}
	 
	  @When("^Add (.+) to cart$")
	  public void Add_Product_To_Cart(String productName) throws InterruptedException {
		    productCatalogue.getproductsList();
			productCatalogue.addproductToCart(productName);
			cartPage = productCatalogue.navigateToCartPage();
	  }
	  	  
	    @And("^Checkout (.+) and Submit the order$")
	    public void Checkout_And_Submit_Order(String productName) {
	    	Boolean match = cartPage.checkCartProducts(productName);
		    Assert.assertTrue(match);
		    checkOutPage = cartPage.clickCheckOutButton();
		    checkOutPage.selectCountry(countryName);
		    confirmationPage = checkOutPage.clickSubmitButton();
	    }
	    
	    @Then("^verify (.+) and (.+)$")
	    public void verify_Confirmation_Message_And_ProductName(String productName, String confirmationMsg) {
	    	 String confirmMessage = confirmationPage.getConfirmationMsg();
	 	     Assert.assertEquals(confirmMessage, confirmationMsg);
	 	     orderPage = productCatalogue.navigateToOrdersPage();
	 	    Assert.assertTrue(orderPage.checkOrderedProducts(productName));
	    }
	    
	    @Then("^Verify (.+)$")
		public void Verify_ErrorMsg(String errorMsg) {
			String expectedMsg = landingPage.getErrorMessage();
			Assert.assertEquals(errorMsg, expectedMsg);
			
		}
}
