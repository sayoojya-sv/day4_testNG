package org.ictkerala.test.testcases;

import org.ictkerala.test.base.TestBase;
import org.ictkerala.test.pages.AutomationConstants;
import org.ictkerala.test.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {

    LoginPage obj;
    @BeforeClass
    public void objinit()
    {
        obj=new LoginPage(driver);
    }
    @Test
    public void tc001()
    {    
    	obj.setUsername("Say");
        obj.setPassword("abcd");
        obj.setClick();
        String err=obj.gettext();
        Assert.assertEquals(err,AutomationConstants.loginerr);
    }

}
