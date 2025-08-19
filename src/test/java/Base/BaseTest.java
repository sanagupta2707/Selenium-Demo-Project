package Base;

import Page.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public  class BaseTest {

    public static WebDriver driver;
    public static Properties prop= new Properties();
    public static FileReader fr;
    public static LoginPage lgn;

    @BeforeTest
    public void setUp() throws IOException {
        if(driver==null){
            fr= new FileReader(System.getProperty("user.dir")+"/src/main/resources/config.properties");
            prop.load(fr);
        }

        if (prop.getProperty("browser").equalsIgnoreCase("Chrome")) {
            WebDriverManager.chromedriver().setup();
            driver= new ChromeDriver();
            driver.get(prop.getProperty("testUrl"));
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        lgn= PageFactory.initElements(driver,LoginPage.class);
    }

    @AfterTest
    public void tearDown(){
        driver.close();
    }
}
