package neha.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.Test;

import neha.PageObjects.CartPage;
import neha.PageObjects.ProductCatalogue;
import neha.TestComponents.BaseTest;

public class ErrorValidations extends BaseTest
{
	@Test (groups= {"ErrorHandling"})
	public void loginVerifyErrorMessage() throws IOException
	{
		
		landingPage.loginApplication("nn@gmail.com","Friend@123");
		//String str = landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}
	
	@Test 
	public void productErrorValidation() throws IOException
	{
		
		String productName = "ZARA COAT 3";
		//	LandingPage landingPage = launchApplication();
				
		ProductCatalogue product = landingPage.loginApplication("nn@gmail.com","Friend@123");
		List<WebElement> products = product.getproductList();
		product.addProductToCart(productName);
		product.goToCartPage();
		CartPage cart=new CartPage(driver);
		Boolean match = cart.verifyProductDisplay(productName);
		Assert.assertTrue(match);
	}
	
	
	
}
