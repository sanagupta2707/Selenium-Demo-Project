package Utils;

import Base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class WebElementActions extends BaseTest {

    private static WebElementActions instanceElement;
    protected String url, title, pageSource;
    protected int noOfOpenTabs;
    protected JavascriptExecutor js;
    private static final String NUMERIC_STRING = "1234567890";

    public static synchronized WebElementActions getActions() {
        if (instanceElement == null) {
            instanceElement = new WebElementActions();
        }
        return instanceElement;
    }

    public  String readDataFromJsonFile(String fileName, String data) {
        JSONParser parser = new JSONParser();
        Object obj = null;
        try {



            obj = parser.parse(new FileReader(fileName));
        } catch (IOException e) {
            e.printStackTrace();
        } catch (org.json.simple.parser.ParseException e) {
            e.printStackTrace();
        }
        JSONObject jsonObject = (JSONObject) obj;
        return (String) jsonObject.get(data);
    }

    /**
     * Use this method to input text into text box, rich text box etc.
     *
     * @param element
     * @param text
     */
    public void inputText(WebElement element, String text) {
        WaitActions.getWaits().WaitUntilWebElementIsVisible(element);
        element.clear();
        element.sendKeys(text);

    }

    /**
     * Use this method to click on any clickable element. i.e. button
     *
     * @param element
     */
    public void clickElement(WebElement element) {
        WaitActions.getWaits().WaitUntilWebElementIsVisible(element);
        WaitActions.getWaits().waitForElementTobeClickable(element);
        element.click();

    }

    /**
     * Navigate to Back Page
     */
    public void navigateToBackPage() {

        driver.navigate().back();
    }

    /**
     * Navigate to Forward Page
     */
    public void navigateToForwardPage() {

        driver.navigate().forward();
    }

    /**
     * refresh page
     */
    public void refreshPage() {

        driver.navigate().refresh();
    }

    /**
     * Get current URL
     *
     * @return
     */
    public String getCurrentURL() {
        try {
            url = driver.getCurrentUrl();
            System.out.println("Found(Got) the following URL: " + url);
            return url;
        } catch (Exception e) {
            System.out.println("Unable to locate (Get) the current URL, Exception: " + e.getMessage());
            return e.getMessage();
        }
    }

    /**
     * Get title
     *
     * @return
     */
    public String getTitle() {
        try {
            title = driver.getTitle();
            System.out.println("Found(Got) the following page title: " + title);
            return title;
        } catch (Exception e) {
            System.out.println("Unable to get the page title, Exception: " + e.getMessage());
            return e.getMessage();
        }
    }

    /**
     * Get page Source
     *
     * @return
     */
    public String getPageSource() {
        try {
            pageSource = driver.getPageSource();
            System.out.println("Found(Got) the following page Source: " + pageSource);
            return pageSource;
        } catch (Exception e) {
            System.out.println("Unable to get the pageSource, Exception: " + e.getMessage());
            return e.getMessage();
        }
    }

    /**
     * Get No of open tabs
     *
     * @return
     */
    public int getNoOfOpenTabs() {
        try {
            ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
            noOfOpenTabs = tabs.size();
            System.out.println("Total NO of Open tabs: " + noOfOpenTabs);
            return noOfOpenTabs;
        } catch (Exception e) {
            System.out.println("Unable to get the No of open tabs, Exception: " + e.getMessage());
            return e.hashCode();
        }
    }


    /**
     * Switch  to tab
     */
    public void SwitchToTab() {
        try {
            ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
            driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL + "t");
            driver.switchTo().window(tabs.get(1));
            //
            driver.switchTo().window(tabs.get(0));
            System.out.println("Successfully switch to another tab");
        } catch (Exception e) {
            System.out.println("Unable to switch a tab.");
            Assert.fail("Unable to switch  a tab." + e.getMessage());
        }

    }


    /**
     * switch to window
     */

    public void SwitchToWindow() {
        try {
            ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(1));
            driver.close();
            driver.switchTo().window(tabs.get(0));
            System.out.println("Successfully switch to another window");
        } catch (Exception e) {
            System.out.println("Unable to switch a window.");
            Assert.fail("Unable to switch a window." + e.getMessage());
        }
    }


    public void getSize(WebDriver driver){
        js = (JavascriptExecutor) driver;
        Long Height=(Long)js.executeScript("return window.innerHeight;");
        Long width=(Long)js.executeScript("return window.innerWidth;");
        System.out.println("Height is :"+Height);
        System.out.println("width is :"+Height);
    }
    /**
     * Scrolling up of window
     * @param driver
     */
    public void scrollUp(WebDriver driver){
        js = (JavascriptExecutor) driver;
        js.executeScript("scrollBy(0, -700);");
    }

    /**
     * Scrolling down of window
     * @param driver
     */
    public void scrollDown(WebDriver driver){
        js = (JavascriptExecutor) driver;
        js.executeScript("scrollBy(0, 710);");
    }

    /**
     * Scroll to top of page
     * @param driver
     */
    public void scrollToTop(WebDriver driver){
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight, 0)");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Scroll to bottom of page
     * @param driver
     */
    public void scrollToBottom(WebDriver driver){
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,document.body.scrollHeight)");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void hoverOnElement(WebElement element){
        Actions actions = new Actions(driver);
        actions.moveToElement(element).build().perform();

    }

    public void doubleClick(WebElement element){
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();;

    }

    public void rightClick(WebElement element){
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();;

    }

    public void actionClick(WebElement element){
        Actions actions = new Actions(driver);
        actions.click(element).perform();;

    }

    public String randomNumericCharacters(int count) {

        StringBuilder builder = new StringBuilder();
        while (count-- != 0) {
            int character = (int)(Math.random()*NUMERIC_STRING.length());
            builder.append(NUMERIC_STRING.charAt(character));
        }
        return builder.toString();
    }

    public void takeScreenShots() throws IOException {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String screenshotName = "target/report/screenshots/" + randomNumericCharacters(5) + ".png";
        File destination = new File(screenshotName);
        FileUtils.copyFile(srcFile, destination);

    }

    /**
     * Read data from Json File.
     *
     * @param fileName
     * @param data
     * @return
     * @throws IOException
     * @throws ParseException
     */
   /* public  String readDataFromJsonFile(String fileName, String data) throws IOException, ParseException {
        JSONParser parser = new JSONParser();
        Object obj = parser.parse(new FileReader(fileName));
        JSONObject jsonObject = (JSONObject) obj;
        return (String) jsonObject.get(data);
    }*/
}
