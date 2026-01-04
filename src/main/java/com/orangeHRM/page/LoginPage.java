package com.orangeHRM.page;

import java.util.List;
import java.util.Properties;

import com.orangeHRM.actionsdriver.ActionDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.orangeHRM.base.BaseClass;

public class LoginPage {

		private WebDriver driver;
		private ActionDriver action;
		private Properties prop = new Properties();

	    public LoginPage(WebDriver driver) {
			this.driver = driver;
	        this.action = new ActionDriver(driver);
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id = "username")
	    private WebElement username;
	    @FindBy(id = "password")
	    private WebElement password;
	    @FindBy(id = "Inpatient Ward")
	    private WebElement InpatientWard;
	    @FindBy(id = "Isolation Ward")
	    private WebElement IsolationWard;
	    @FindBy(id = "Laboratory")
	    private WebElement Laboratory;
	    @FindBy(id = "Outpatient Clinic")
	    private WebElement OutpatientClinic;
	    @FindBy(id = "Pharmacy")
	    private WebElement Pharmacy;
	    @FindBy(id = "Registration Desk")
	    private WebElement RegistrationDesk;
	    @FindBy(id = "loginButton")
	    private WebElement loginButton;
		@FindBy(xpath = "//div[@class=\"row\"]/descendant::h4")
		private WebElement logedinMassage;
		@FindBy(xpath = "//li[@class=\"nav-item logout\"]/child::a")
		private WebElement logOutBtn;
		@FindBy(xpath = "//form[@id=\"login-form\"]/descendant::legend")
		private WebElement logOutMsg;
		@FindBy(xpath = "//div[@class=\"row\"]/descendant::div[@id='error-message']")
		private WebElement invalidErrorMsg;
		@FindBy(xpath = "//ul[@id=\"sessionLocation\"]/child::li" )
		private List<WebElement>wards;

	    public enum Ward {
	        INPATIENT,
	        ISOLATION,
	        LABORATORY,
	        OUTPATIENT,
	        REGISTRATION,
	        PHARMACY;
	    }


	    private WebElement getWardElement(Ward ward) {
	        switch (ward) {
	            case INPATIENT:
	                return InpatientWard;
	            case ISOLATION:
	                return IsolationWard;
	            case LABORATORY:
	                return Laboratory;
	            case OUTPATIENT:
	                return OutpatientClinic;
	            case REGISTRATION:
	                return RegistrationDesk;
	            case PHARMACY:
	                return Pharmacy;
	            default:
	                throw new IllegalArgumentException("Invalid ward: " + ward);
	        }
	    }


	    public void loginToWard(String sendusername, String sendpassword, Ward ward) {
	        username.sendKeys(sendusername);
	        password.sendKeys(sendpassword);
	        getWardElement(ward).click();
	        loginButton.click();

	    }
	    
	    public void loginWithInvalidDetails(String sendusername, String sendpassword, Ward ward){
	    	username.sendKeys(sendpassword);
	    	password.sendKeys(sendusername);
	    	getWardElement(ward).click();
	    	loginButton.click();
	    }

	   public String getLogingMassage(){
			return action.getText(logedinMassage);
	   }
	   public void clickLogout(){
			action.click(logOutBtn);
	   }

	   public String getLogutMassage(){
			return action.getText(logOutMsg).trim();
	   }

	   public int getTotalWards(){
		  return wards.size();
	   }

	   public String getInvalidLoginError(){
			return action.getText(invalidErrorMsg);
	   }
	    
}
