package rahulshettyacademy.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	WebDriver driver ;
	public CheckoutPage(WebDriver driver ) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); 

	}
	@FindBy(css=".action__submit")
	private WebElement Submit;
	
	@FindBy(css="input[placeholder='Select Country']")
	private WebElement country ;
	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	private WebElement SelectCountry; 
	
	private By results =By.cssSelector(".ta-results");
	
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		WaitForElementToAppear(By.cssSelector(".ta-results"));
		SelectCountry.click();
	}
	public ConfirmationPage submitOrder() {
		Submit.click();
	    return new ConfirmationPage(driver); 
	}

}
