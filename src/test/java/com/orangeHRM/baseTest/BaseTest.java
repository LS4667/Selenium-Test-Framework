package com.orangeHRM.baseTest;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.page.LoginPage;
import org.testng.annotations.BeforeMethod;

public class BaseTest extends BaseClass {
    protected LoginPage loginpage;

    @BeforeMethod
    public void initPage(){
       loginpage = new LoginPage(getdriver())  ;
    }
}
