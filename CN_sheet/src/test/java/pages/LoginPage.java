package pages;

import org.openqa.selenium.WebDriver;

import utils.TestDataReader;

import java.util.NoSuchElementException;
import java.util.Properties;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class LoginPage {
    private WebDriver driver;
    private Properties prop;

    // Constructor with config passed from BaseTest
    public LoginPage(WebDriver driver, Properties prop) {
        this.driver = driver;
        this.prop = prop;
        PageFactory.initElements(driver, this);
    }

    // WebElements using @FindBy
    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//em[normalize-space()='An incorrect Username or Password was specified']")
    private WebElement loginErrorMessage;

    // Actions
    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public String getLoginErrorMessage() {
        try {
            return loginErrorMessage.getText().trim();
        } catch (NoSuchElementException e) {
            return "";
        }
    }

    // Full login with data loaded from login.properties
    public void login() {
        Properties loginData = TestDataReader.load("login", "password", prop);
        String username = loginData.getProperty("username");
        String password = loginData.getProperty("password");

        enterEmail(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean loginErrMessageValidation() {
        String errorMsg = getLoginErrorMessage();
        return !errorMsg.isEmpty(); // returns true if there's a message
    }
    
    public void invalidLogin() {
        Properties loginData = TestDataReader.load("login", "password", prop);
        String username = loginData.getProperty("invalidusername");
        String password = loginData.getProperty("invalidpassword");

        enterEmail(username);
        enterPassword(password);
        clickLogin();
    }
}



//package pages;
//
//import org.openqa.selenium.WebDriver;
//import utils.TestDataReader;
//
//import java.util.NoSuchElementException;
//import java.util.Properties;
//
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;

//public class LoginPage {
//    private WebDriver driver;
//    private Properties prop;
//
//    // Constructor with config passed from BaseTest
//    public LoginPage(WebDriver driver, Properties prop) {
//        this.driver = driver;
//        this.prop = prop;
//        PageFactory.initElements(driver, this);
//    }
//
//    // WebElements using @FindBy
//    @FindBy(id = "username")
//    private WebElement emailField;
//
//    @FindBy(id = "password")
//    private WebElement passwordField;
//
//    @FindBy(id = "btn_login")
//    private WebElement loginButton;
//
//    @FindBy(xpath = "//em[normalize-space()='An incorrect Username or Password was specified']")
//    private WebElement loginErrorMessage;
//
//    // Actions
//    public void enterEmail(String email) {
//        emailField.sendKeys(email);
//    }
//
//    public void enterPassword(String password) {
//        passwordField.sendKeys(password);
//    }
//
//    public void clickLogin() {
//        loginButton.click();
//    }
//
//    public String getLoginErrorMessage() {
//        try {
//            return loginErrorMessage.getText().trim();
//        } catch (NoSuchElementException e) {
//            return "";
//        }
//    }
//
//    // Full login with data loaded from login.properties
//    public void login() {
//        Properties loginData = TestDataReader.load("login", "password", prop);
//        String username = loginData.getProperty("username");
//        String password = loginData.getProperty("password");
//
//        enterEmail(username);
//        enterPassword(password);
//        clickLogin();
//    }
//
//    public boolean loginErrMessageValidation() {
//        String errorMsg = getLoginErrorMessage();
//        return !errorMsg.isEmpty(); // returns true if there's a message
//    }
//
//    public void invalidLogin() {
//        Properties loginData = TestDataReader.load("login", "password", prop);
//        String username = loginData.getProperty("invalidusername");
//        String password = loginData.getProperty("invalidpassword");
//
//        enterEmail(username);
//        enterPassword(password);
//        clickLogin();
//    }
//}

//package pages;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import utils.TestDataReader;
//
//import java.util.List;
//import java.util.Properties;
//
//public class LoginPage {
//    private WebDriver driver;
//    private Properties prop;
//
//    public LoginPage(WebDriver driver, Properties prop) {
//        this.driver = driver;
//        this.prop = prop;
//        PageFactory.initElements(driver, this);
//    }
//
//    @FindBy(id = "email")
//    private WebElement emailField;
//
//    @FindBy(id = "password")
//    private WebElement passwordField;
//
//    @FindBy(css = "button[type='submit']")
//    private WebElement loginButton;
//
//    @FindBy(xpath = "//div[@role='status']")
//    private List<WebElement> emailErrorMessages;
//
//    @FindBy(xpath = "//p[@class='mt-1 ml-1 text-/3 text-dark-error']")
//    private List<WebElement> passwordErrorMessages;
//
//    public void enterEmail(String email) {
//        emailField.clear();
//        emailField.sendKeys(email);
//    }
//
//    public void enterPassword(String password) {
//        passwordField.clear();
//        passwordField.sendKeys(password);
//    }
//
//    public void clickLogin() {
//        loginButton.click();
//    }
//
//    public void validLogin() {
//        Properties loginData = TestDataReader.load("login", "password", prop);
//        enterEmail(loginData.getProperty("email"));
//        enterPassword(loginData.getProperty("password"));
//        clickLogin();
//    }
//
//    public void invalidLogin() {
//        Properties loginData = TestDataReader.load("login", "password", prop);
//        enterEmail(loginData.getProperty("invalidemail"));
//        enterPassword(loginData.getProperty("invalidpassword"));
//        clickLogin();
//    }
//
//    public String getEmailErrorMessage() {
//        return emailErrorMessages.isEmpty() ? "" : emailErrorMessages.get(0).getText().trim();
//    }
//
//    public String getPasswordErrorMessage() {
//        return passwordErrorMessages.isEmpty() ? "" : passwordErrorMessages.get(0).getText().trim();
//    }
//
//    public boolean isEmailErrorDisplayed() {
//        return !getEmailErrorMessage().isEmpty();
//    }
//
//    public boolean isPasswordErrorDisplayed() {
//        return !getPasswordErrorMessage().isEmpty();
//    }
//}
//
//package tests.ui;
//
//import base.BaseTest;
//import com.aventstack.extentreports.Status;
//import org.testng.annotations.Test;
//import pages.LoginPage;
//
//public class LoginTest extends BaseTest {
//
//    @Test
//    public void testValidLogin() {
//        LoginPage loginPage = new LoginPage(driver, prop);
//        loginPage.validLogin();
//
//        boolean emailError = loginPage.isEmailErrorDisplayed();
//        boolean passwordError = loginPage.isPasswordErrorDisplayed();
//
//        if (!emailError && !passwordError) {
//            test.log(Status.PASS, "Valid login successful. No errors displayed.");
//        } else {
//            test.log(Status.FAIL, "Unexpected error messages after valid login.");
//            if (emailError)
//                test.log(Status.INFO, "Email Error: " + loginPage.getEmailErrorMessage());
//            if (passwordError)
//                test.log(Status.INFO, "Password Error: " + loginPage.getPasswordErrorMessage());
//        }
//    }
//
//    @Test
//    public void testInvalidLogin() {
//        LoginPage loginPage = new LoginPage(driver, prop);
//        loginPage.invalidLogin();
//
//        boolean emailError = loginPage.isEmailErrorDisplayed();
//        boolean passwordError = loginPage.isPasswordErrorDisplayed();
//
//        if (emailError || passwordError) {
//            test.log(Status.PASS, "Proper error messages shown for invalid credentials.");
//            if (emailError)
//                test.log(Status.INFO, "Email Error: " + loginPage.getEmailErrorMessage());
//            if (passwordError)
//                test.log(Status.INFO, "Password Error: " + loginPage.getPasswordErrorMessage());
//        } else {
//            test.log(Status.FAIL, "No error messages shown for invalid credentials.");
//        }
//    }
//}


