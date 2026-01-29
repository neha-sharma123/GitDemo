package neha.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import neha.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		//initialize all the elements
	}
	
	// pageFactory
	//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	By productList=By.cssSelector(".mb-3");
	By toastMessage = By.cssSelector("#toast-container");
	
	public List<WebElement> getproductList()
	{
		waitForElementToAppear(productList);
		return products;
	}
	
	public WebElement getProductByName(String productName)
	{
				WebElement prod = products.stream().filter( product ->product.findElement(By.cssSelector("b")).getText()
				.equals(productName)).findFirst().orElse(null);
				
				return prod;
	}
	
	public void addProductToCart(String productName)
	{
		WebElement prod = getProductByName(productName); 
				prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
				waitForElementToAppear(toastMessage);
				waitForElementToDisappear(spinner);
	}
	
}
