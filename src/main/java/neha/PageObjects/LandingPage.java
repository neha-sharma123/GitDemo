package neha.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import neha.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		//initialize all the webelements of this class
	}
	
	// pageFactory
	//WebElement userEmail= driver.findElement(By.id("userEmail"));
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	//WebElement passwd = driver.findElement(By.id("userPassword"));
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	//driver.findElement(By.id("login")).click();
	@FindBy(id="login")
	WebElement submit;
	

	@FindBy(css="[class*=flyInOut]")
	WebElement errormessage;
	
	public ProductCatalogue loginApplication(String email, String passwd)
	{
		userEmail.sendKeys(email);
		userPassword.sendKeys(passwd);
		submit.click();
		ProductCatalogue product = new ProductCatalogue(driver);
		return product;
	
	}
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
		
	}
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errormessage);
		return errormessage.getText();
	}
	
	
}
