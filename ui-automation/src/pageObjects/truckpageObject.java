package pageObjects;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import Base.baseUrl;


public class truckpageObject extends baseUrl {
	
	public truckpageObject(WebDriver driver) {
		baseUrl.driver = driver;

		PageFactory.initElements(driver, this);

	}

	@FindBy(how = How.ID, using = "mat-input-0")
	protected WebElement username;

	@FindBy(how = How.ID, using = "(mat-input-1")
	protected WebElement password;

	@FindBy(how = How.XPATH, using = "//button[text()='Login']")
	protected WebElement login;

	public Properties getpropertyObject() throws IOException {

		FileReader reader = new FileReader(System.getProperty("user.dir") + File.separator
				+ "src/main/java/functional/login/data" + File.separator + "login.properties");

		Properties p = new Properties();
		p.load(reader);

		return p;

	}

	public String username() throws IOException {
		return getpropertyObject().getProperty("username");
	}

	public String password() throws IOException {
		return getpropertyObject().getProperty("password");
	}

}
