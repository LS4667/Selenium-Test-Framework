package com.orangeHRM.tests;

import com.orangeHRM.ExcelUtils.ExcelUtility;
import com.orangeHRM.baseTest.BaseTest;
import com.orangeHRM.page.AdminPage;
import com.orangeHRM.page.HomePage;
import com.orangeHRM.page.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class AdminPageTest extends BaseTest {
    private ExcelUtility excel;
    @BeforeMethod
    public void setupExcel() throws IOException {
        String sheet = prop.getProperty("SheetName").trim();
        excel = getExcel(sheet);
    }


    @Test
    public void validateChangePasswordFaildError() throws IOException {
        LoginPage lp = new LoginPage(getdriver());
        AdminPage adminPage = new AdminPage(getdriver());
        lp.loginToWard(prop.getProperty("username"),prop.getProperty("password"), LoginPage.Ward.INPATIENT);
        adminPage.moveToChangePasswordPage();

        adminPage.enterOldPassword(prop.getProperty("username"));
        adminPage.enterNewPassword(prop.getProperty("password"));
        adminPage.enterConfirmPassword(prop.getProperty("password"));
        adminPage.clickOnSaveButton();
    }

    @Test
    public void verifyMinimumLengthFieldError() throws IOException {
        LoginPage lp = new LoginPage(getdriver());
        AdminPage adminPage = new AdminPage(getdriver());
        lp.loginToWard(prop.getProperty("username"),prop.getProperty("password"), LoginPage.Ward.INPATIENT);
        adminPage.moveToChangePasswordPage();

        adminPage.enterOldPassword(excel.sendCellData(2,1,"Enter old password"));
        adminPage.enterNewPassword(excel.sendCellData(1,1,"Enter New Password field"));
        adminPage.enterConfirmPassword(excel.sendCellData(2,1,"Enter Confirm password"));
        adminPage.clickOnSaveButton();

        System.out.println(adminPage.getEightDigitRequiredError());
        System.out.println(adminPage.getPasswordMissmatchError());
        System.out.println(adminPage.getOldPasswordRequiredError());
        System.out.println(adminPage.getNewPasswordRequiredError());


    }

    public void verifyFieldRequiredError(){

    }

    public void verifyNewAndConfirmPasswordMissmatchError(){

    }

    public void verifyUpperandLowercaseError(){

    }

    public void verifyPasswordRequiredNumberError(){

    }

    public void verifySaveButtonDisableBeforePassword(){

    }
}
