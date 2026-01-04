package com.orangeHRM.tests;


import com.orangeHRM.baseTest.BaseTest;
import com.orangeHRM.page.HomePage;
import com.orangeHRM.page.LoginPage;
import org.apache.commons.logging.Log;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HomePageTest extends BaseTest {

    @Test
    public void countAllServices(){
        LoginPage lp = new LoginPage(getdriver());
        HomePage hp = new HomePage(getdriver());

        lp.loginToWard(prop.getProperty("username"),prop.getProperty("password"), LoginPage.Ward.INPATIENT);
        int actualServiceCount = hp.getTotalServices();
        int expectedServiceCount =9;

        Assert.assertEquals(actualServiceCount, expectedServiceCount, "Service count missmatch");
    }

    @Test
    public void changePasswordError(){
        LoginPage lp = new LoginPage(getdriver());
        HomePage hp = new HomePage(getdriver());

        lp.loginToWard(prop.getProperty("username"),prop.getProperty("password"), LoginPage.Ward.INPATIENT);
        hp.openAdminPage();
        hp.switchToWindow();
        hp.openChangePasswordPage();
        hp.sendOldPassword(prop.getProperty("password"));
        hp.sendNewPassword(prop.getProperty("password"));
        hp.sendConfirmPassword(prop.getProperty("password"));
        hp.cilckOnPasswordSave();

        String actualErrorMsg=hp.getChangePasswordError();
        String expectedErrorMsg ="Failed to change your new password";

        Assert.assertEquals(actualErrorMsg,expectedErrorMsg,"Expected and Actual change password error is missmatch");

    }

    @Test
    public void validateServiceNamesAsperRequirement(){
        SoftAssert softAssert = new SoftAssert();
        LoginPage lp = new LoginPage(getdriver());
        HomePage hp = new HomePage(getdriver());
        lp.loginToWard(prop.getProperty("username"), prop.getProperty("password"), LoginPage.Ward.INPATIENT);

        softAssert.assertEquals(hp.getFindPatientRecordService(), "Find Patient Record", "Find Patient Record text mismatch");
        softAssert.assertEquals(hp.getActiveVisitService(), "Active Visits", "Active Visits text mismatch");
        softAssert.assertEquals(hp.getCaptureVitalsService(), "Capture Vitals", "Capture Vitals text mismatch");
        softAssert.assertEquals(hp.getRegisterPatientService(), "Register a patient", "Register Patient text mismatch");
        softAssert.assertEquals(hp.getAppointmentSchedulService(), "Appointment Scheduling", "Appointment Scheduling text mismatch");
        softAssert.assertEquals(hp.getReportService(), "Reports", "Reports text mismatch");
        softAssert.assertEquals(hp.getDataManagementService(), "Data Management", "Data Management text mismatch");
        softAssert.assertEquals(hp.getConfigureMetaData(), "Configure Metadata", "Configure Metadata text mismatch");
        softAssert.assertEquals(hp.getSystemAdministrationService(), "System Administration", "System Administration text mismatch");

        softAssert.assertAll();

    }

}
