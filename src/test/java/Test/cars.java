package Test;

import Base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Random;


public class cars extends BaseTest {
    private static final String NUMERIC_STRING = "1234567890";

    @Test
    public static void carTest() throws InterruptedException, IOException {
        List<WebElement> carsElements= driver.findElements(By.xpath("//div[@class='left-align']//label"));

        for(Integer i=0; i<carsElements.size();i++){
            String carNames= carsElements.get(i).getText();
            if(carNames.length()<=3){
                String smallName= carNames;
                takeScreenShots();
                System.out.println("Small car name "+smallName);
            }
            else {
                String largeName= carNames;
                takeScreenShots();
                System.out.println("large car name "+largeName);
            }
        }
    }

    public static void takeScreenShots() throws IOException {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String screenshotName = "target/report/screenshots/" + randomNumericCharacters(5) + ".png";
            File destination = new File(screenshotName);
            FileUtils.copyFile(srcFile, destination);


    }

    public static String randomNumericCharacters(int count) {

        StringBuilder builder = new StringBuilder();
        while (count-- != 0) {
            int character = (int)(Math.random()*NUMERIC_STRING.length());
            builder.append(NUMERIC_STRING.charAt(character));
        }
        return builder.toString();
    }
}
