package com.orangeHRM.page;

import java.util.List;
import java.util.Properties;
import java.util.Set;

import com.orangeHRM.actionsdriver.ActionDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class HomePage {

	private ActionDriver action;
	private Properties prop = new Properties();
	private WebDriver driver;

	public HomePage(WebDriver driver){
		this.driver = driver;
		this.action = new ActionDriver(driver);
		prop = new Properties();
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//div[@id=\"apps\"]//a[@type=\"button\"]")
	private WebElement totalServices;
	@FindBy(xpath="//li[@class=\"nav-item logout\"]/descendant::i")
	private WebElement logoutBtn;
	@FindBy(xpath="//div[@id=\"navbarSupportedContent\"]/descendant::i[@class=\"icon-user small\"]")
	private WebElement adminBtn;
	//i[@class="icon-user small"]/following::ul[@id="user-account-menu"]
	@FindBy(xpath="//li[@class=\"nav-item identifier\"]/descendant::li//a")
	private WebElement AdminPage;
	@FindBy(xpath="//div[@id='tasks']/child::a[1]")
	private WebElement changepassBtn;
	@FindBy(xpath="//div[@id='tasks']/child::a[2]")
	private WebElement mylanguageBtn;
	@FindBy(xpath="//input[@id=\"oldPassword-field\"]")
	private WebElement oldpasswordField;
	@FindBy(xpath="//input[@id=\"newPassword-field\"]")
	private WebElement newpasswordField;
	@FindBy(xpath="//input[@id=\"confirmPassword-field\"]")
	private WebElement confirmpasswordField;
	@FindBy(xpath="[id=\"cancel-button\"]")
	private WebElement cancelBtn;
	@FindBy(xpath="//input[@id=\"save-button\"]")
	private WebElement saveBtn;
	@FindBy(xpath="//div[@id=\"error-message\"]/child::div")
	private WebElement passwordErrormsg;
	@FindBy(xpath="//span[@class='field-error' and contains(text(),'new and confirm')]")
	private WebElement missmatchError;
	@FindBy(xpath="//span[@class=\"field-error\"]/child::span[2]")
	private WebElement e8digitpassError;
	@FindBy(xpath="//span[@ng-show=\"changePasswordForm.newPassword.$error.required\"]")
	private WebElement newpassRequiredError;
	@FindBy(xpath="//span[@ng-show=\"changePasswordForm.oldPassword.$error.required\"]")
	private WebElement oldpassRequiredError;
	@FindBy(xpath="//ul[@id='breadcrumbs']//descendant::a[2]")
	private WebElement myAccountLink;
	@FindBy(xpath="//select[@id=\"default-locale-field\"]")
	private WebElement languageDrpdown;

	@FindBy(xpath="//input[@name='proficientLocales' and contains(@value,'en_GB')]")
	private WebElement englishCeckbox;

	@FindBy(xpath="//input[@name=\"proficientLocales\"]")
	private List<WebElement> proficientLanguages;

	@FindBy(xpath="//div[@id=\"error-message\"]/descendant::p")
	private WebElement languageError;

	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[1]")
	private WebElement FindPatientRecord;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[2]")
	private WebElement ActiveVisits;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[3]")
	private WebElement CaptureVitals;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[4]")
	private WebElement Registerapatient;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[5]")
	private WebElement AppointmentScheduling;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[6]")
	private WebElement Reports;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[7]")
	private WebElement DataManagement;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[8]")
	private WebElement ConfigureMetadata;
	@FindBy(xpath = "//div[@id=\"apps\"]/child::a[9]")
	private WebElement SystemAdministration;
	@FindBy(xpath="//div[@id=\"content\"]/descendant::div[@id=\"error-message\"]")
	private WebElement invalidLoginError;
	@FindBy(xpath = "//div[@id=\"apps\"]/descendant::a[@type='button']")
	private List<WebElement>services;


	public enum Service
	{
		PATIENTRECORD,
		ACTIVEVISITS,
		CAPTUREVITALS,
		REGISTERPATIENT,
		APPOINTMENT,
		REPORTS,
		DATAMANAGEMENT,
		METADATA,
		SYSTEMADMINISTRATION
	}
	private WebElement getService(Service service)
	{
		switch(service)
		{
			case  PATIENTRECORD:
				return FindPatientRecord;
			case  ACTIVEVISITS:
				return ActiveVisits;
			case  CAPTUREVITALS :
				return CaptureVitals;
			case  REGISTERPATIENT:
				return Registerapatient;
			case APPOINTMENT:
				return AppointmentScheduling;
			case  REPORTS:
				return Reports;
			case  DATAMANAGEMENT:
				return DataManagement;
			case  METADATA:
				return ConfigureMetadata;
			case  SYSTEMADMINISTRATION:
				return SystemAdministration;

			default:
				throw new IllegalArgumentException("Invalid service: " + service);
		}
	}

	public int getTotalServices(){
		return services.size();
	}
	public void clickOnMyAccount(){
		action.click(AdminPage);
	}
	public void openChangePasswordPage(){
		action.click(changepassBtn);
	}
	public void sendOldPassword(String oldpass){
		oldpasswordField.sendKeys(oldpass);
	}
	public void sendNewPassword(String newpass){
		newpasswordField.sendKeys(newpass);}
	public void sendConfirmPassword(String confirmpass){
		confirmpasswordField.sendKeys(confirmpass);	}
	public void cilckOnPasswordSave(){
		saveBtn.click();
	}
	public String getChangePasswordError(){
		return action.getText(passwordErrormsg);
	}
	public void openAdminPage(){
		action.moveToElement(adminBtn);
		action.moveToElement(AdminPage);
		action.click(AdminPage);
		String pwindow=driver.getWindowHandle();
		action.switchToNewWindow(pwindow);
	}

	public void switchToWindow(){
		String parantWindow = driver.getWindowHandle();
		Set<String> handles = driver.getWindowHandles();
		for(String handle : driver.getWindowHandles()){
			if(!handle.equals(parantWindow)){
				driver.switchTo().window(handle);
			}
		}
	}

	public int getAllServices(){
		return services.size();
	}

	public String getFindPatientRecordService(){
		return FindPatientRecord.getText().trim();
	}
	public String getActiveVisitService(){
		return ActiveVisits.getText().trim();
	}
	public String getCaptureVitalsService (){
		return CaptureVitals.getText().trim();
	}
	public String getRegisterPatientService(){
		return Registerapatient.getText().trim();
	}
	public String getAppointmentSchedulService (){
		return AppointmentScheduling.getText().trim();
	}
	public String getReportService(){
		return  Reports.getText().trim();
	}
	public String getDataManagementService (){
		return  DataManagement.getText().trim();
	}
	public String getConfigureMetaData (){
		return  ConfigureMetadata.getText().trim();
	}
	public String getSystemAdministrationService (){
		return  SystemAdministration.getText().trim();
	}



}
