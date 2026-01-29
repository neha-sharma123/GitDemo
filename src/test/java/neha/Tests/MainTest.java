package neha.Tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import neha.AbstractComponents.AbstractComponent;
import neha.PageObjects.CartPage;
import neha.PageObjects.CheckOut;
import neha.PageObjects.ConfirmationPage;
import neha.PageObjects.LandingPage;
import neha.PageObjects.ProductCatalogue;
import neha.TestComponents.BaseTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// import org.testng.Assert;

public class MainTest extends BaseTest {

	
		@Test(dataProvider="getData", groups= {"Purchase"})
		public void submitOrder(HashMap<String,String> input) throws IOException
		{
			
		//	String productName = "ZARA COAT 3";
			String countryName = "India";
		
		//	LandingPage landingPage = launchApplication();
			ProductCatalogue product = new ProductCatalogue(driver);
			landingPage.loginApplication(input.get("email"),input.get("password"));
					
		// calling ProductCatalogue method
		
		List<WebElement>products = product.getproductList();
		product.addProductToCart(input.get("product"));
				
		
		//driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
			product.goToCartPage();
			
		//calling CartPage method	
		CartPage cart=new CartPage(driver);
		Boolean match = cart.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		
		CheckOut check = cart.goToCheckout();
		check.selectCountry(countryName);
		
		ConfirmationPage confirm = check.submitOrder();
		
		String confirmMessage = confirm.getConfirmationMessage();
		System.out.println(confirmMessage);
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	//	driver.close();
	 }
		
		
		
		
		@DataProvider
		public Object[][] getData()
		{
			//return new Object [][] {{"nn@gmail.com","Friend@123","ZARA COAT 3"},{"nn@gmail.com","Friend@123", "ZARA COAT 3"} };
			
			// Object is something which is parent data type for all and this can accept any type of data
			// we don't need to bother about type of data
			HashMap<Object, Object> map = new HashMap<Object,Object>();
			map.put("email", "nn@gmail.com");
			map.put("password", "Friend@123");
			map.put("product", "ZARA COAT 3");
			
			return new Object[][] {{map}};
			
		} 






}
