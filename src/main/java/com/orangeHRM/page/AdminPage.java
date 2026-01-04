package com.orangeHRM.page;

import com.orangeHRM.ExcelUtils.ExcelUtility;
import com.orangeHRM.actionsdriver.ActionDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.util.List;
import java.util.Properties;

import static jdk.internal.misc.PreviewFeatures.isEnabled;

public class AdminPage {

    private WebDriver driver;
    private Properties prop = new Properties();
    private ActionDriver action;

    public AdminPage(WebDriver driver) throws IOException {
        this.driver = driver;
        this.action = new ActionDriver(driver);
        PageFactory.initElements(driver,this);
    }


    @FindBy(xpath="//div[@id=\"apps\"]//a[@type=\"button\"]")
    private WebElement totalServices;
    @FindBy(xpath="//li[@class=\"nav-item logout\"]/descendant::i")
    private WebElement logoutBtn;
    @FindBy(xpath="//div[@id=\"navbarSupportedContent\"]/descendant::i[@class=\"icon-user small\"]")
    private WebElement adminBtn;
    @FindBy(xpath="//li[@class=\"nav-item identifier\"]/descendant::li//a")
    private WebElement myaccountBtn;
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
    @FindBy(xpath="//input[@id=\"cancel-button\"]")
    private WebElement cancelBtn;
    @FindBy(xpath="//input[@id=\"save-button\"]")
    private WebElement saveBtn;
    @FindBy(xpath="//div[@id=\"error-message\"]/child::div")
    private WebElement passwordErrormsg;
    @FindBy(xpath="//*[@id=\"adminui-changePassword\"]/form/span[3]")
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
    @FindBy(xpath = "//div[@id='apps']//a[1]")
    private WebElement FindPatientRecord;
    @FindBy(xpath = "//div[@id='apps']//a[2]")
    private WebElement ActiveVisits;
    @FindBy(xpath = "//div[@id='apps']//a[3]")
    private WebElement CaptureVitals;
    @FindBy(xpath = "//div[@id='apps']//a[4]")
    private WebElement Registerapatient;
    @FindBy(xpath = "//div[@id='apps']//a[5]")
    private WebElement AppointmentScheduling;
    @FindBy(xpath = "//div[@id='apps']//a[6]")
    private WebElement Reports;
    @FindBy(xpath = "//div[@id='apps']//a[7]")
    private WebElement DataManagement;
    @FindBy(xpath = "//div[@id='apps']//a[8]")
    private WebElement ConfigureMetadata;
    @FindBy(xpath = "//div[@id='apps']//a[9]")
    private WebElement SystemAdministration;
    @FindBy(xpath="//div[@id=\"content\"]/descendant::div[@id=\"error-message\"]")
    private WebElement invalidLoginError;
    @FindBy(xpath = "//div[@id=\"body-wrapper\"]/descendant::div[@class='text']/p")
    private WebElement UpperandLowercaseError;
    @FindBy(xpath = "//div[@id=\"body-wrapper\"]/descendant::div[@class='text']/p")
    private WebElement numberRequiredError;
    @FindBy(xpath = "//div[@id=\"error-message\"]/descendant::i[1]")
    private WebElement PasswordChangeFailedError;
    @FindBy(xpath = "//div[@id=\"apps\"]/descendant::a[@type='button']")
    private List<WebElement>services;
    @FindBy (xpath = "//*[@id=\"adminui-changePassword\"]/form/span[2]/span[1]")
    private WebElement NewPassword_thisfieldrequrederror;
    @FindBy (xpath = "//*[@id=\"adminui-changePassword\"]/form/span[2]/span[2]")
    private WebElement NewPassword_atleast8characterrequrederror;
    @FindBy (xpath = "//*[@id=\"adminui-changePassword\"]/form/span[1]/span")
    private WebElement OldPassword_thisfieldisrequirederror;


    public void OpenChangePasswordPage(){
        action.moveToElement(adminBtn);
        action.moveToElement(myaccountBtn);
        myaccountBtn.click();
        changepassBtn.click();

    }
    public void enterOldPassword(String string){
        oldpasswordField.sendKeys(string);
    }

    public void enterNewPassword(String string){
        newpasswordField.sendKeys(string);
    }

    public void enterConfirmPassword(String string){
        confirmpasswordField.sendKeys(string);
    }

    public void clickOnCancelbutton(){
        cancelBtn.click();
    }

    public void clickOnSaveButton(){
        saveBtn.click();
    }

    public String getPasswordRequiredNumberError(){
        return numberRequiredError.getText();
    }
    public String  getUppercaseAndLowercaseError(){
       return UpperandLowercaseError.getText();
    }
    public String getOldPasswordRequiredError(){
       return oldpassRequiredError.getText();
    }
    public String getNewPasswordRequiredError(){
       return newpassRequiredError.getText();
    }
    public String getEightDigitRequiredError(){
        return e8digitpassError.getText();
    }
    public String getPasswordchangeFailedError(){
        return PasswordChangeFailedError.getText();
    }
    public String getPasswordMissmatchError(){
        return missmatchError.getText();
    }
    public String OldPasswordRequiredError(){
        return OldPassword_thisfieldisrequirederror.getText();
    }
    public void clearOldPassword(){
        oldpasswordField.clear();
    }
    public void clearNewPassword(){
        newpasswordField.clear();
    }
    public void cleareConfirmPassword(){
        confirmpasswordField.clear();
    }
    public boolean saveBtnEnable(){
        return saveBtn.isEnabled();
    }

    public void moveToChangePasswordPage(){
        String parent = action.getCurrentWindow();
        OpenChangePasswordPage();
        action.switchToNewWindow(parent);
    }



}
