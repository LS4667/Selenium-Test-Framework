package com.orangeHRM.tests;


import com.orangeHRM.baseTest.BaseTest;
import com.orangeHRM.page.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest
{

    @Test
    public void login(){
        LoginPage lp = new LoginPage(getdriver());
        lp.loginToWard(
                prop.getProperty("username"),
                prop.getProperty("password"),
                LoginPage.Ward.INPATIENT
        );
        String actualValue = lp.getLogingMassage();
        String expectedValue = "Logged in as Super User (admin) at Inpatient Ward.";
        Assert.assertEquals(actualValue,expectedValue,"Login message text missmatch");
    }

    @Test
    public void logout(){
        LoginPage lp = new LoginPage(getdriver());
        lp.loginToWard(prop.getProperty("username"),prop.getProperty("password"), LoginPage.Ward.INPATIENT);
        lp.clickLogout();

        String actualValue =lp.getLogutMassage();
        String expectedValue = "LOGIN";
        Assert.assertEquals(expectedValue,actualValue,"Logut text missmatch");
    }

    @Test
    public void invalidLogin(){
        LoginPage lp = new LoginPage(getdriver());
        lp.loginToWard(prop.getProperty("password"),prop.getProperty("password"), LoginPage.Ward.INPATIENT);

        String expectedValue = "Invalid username/password. Please try again.";
        String actualValue = lp.getInvalidLoginError();

        Assert.assertEquals(expectedValue, actualValue, "Invalid login error message missmatch");
    }


    @Test
    public void getTotalWards(){
        LoginPage lp = new LoginPage(getdriver());
        int actualWardSize= lp.getTotalWards();
        int expectedWardSize = 6;

        Assert.assertEquals(actualWardSize,expectedWardSize,"Ward size missmatched");
    }


}


