package Test;

import Base.BaseTest;
import Utils.WebElementActions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class LoginTest extends BaseTest {

    @Test(priority = 0)
    public void Tescase1() throws InterruptedException, IOException {

        lgn.loginToCrm(prop.getProperty("uname"),prop.getProperty("upass"));
        lgn.clickBtn();
        WebElementActions.getActions().takeScreenShots();
    }

 /*   @Test(priority = 1)
    public void testCase2(){
        Assert.assertTrue(false);
        System.out.println("Fail Test Case");
    }*/
}
