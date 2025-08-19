package Page;

import Utils.WaitActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

    @FindBy(id = "email")
    WebElement uname;
    @FindBy(id = "password")
    WebElement pass;
    @FindBy(xpath = "//input[@type=\"submit\"]")
    WebElement loginbtn;


    public void loginToCrm(String usrname,String Passwrd){
        WaitActions.getWaits().WaitUntilWebElementIsVisible(uname);
        uname.sendKeys(usrname);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        //   System.out.println("Username is:"+uname);
        WaitActions.getWaits().WaitUntilWebElementIsVisible(pass);
        pass.sendKeys(Passwrd);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // System.out.println("Username is:"+pass);
    }
    public  void clickBtn() throws InterruptedException {
        WaitActions.getWaits().WaitUntilWebElementIsVisible(loginbtn);
        loginbtn.click();
        Thread.sleep(7000);
    }

}
