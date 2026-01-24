package Utilities;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class Basic {
    public static Properties prop;
    public static ChromeDriver driver;
    @BeforeMethod
    public void browserInitialization() throws FileNotFoundException
    {
        System.getProperty("webdriver.chrome.driver","C:\\Browser\\chromedriver.exe");
        driver = new ChromeDriver();
        try
        {
            System.out.println("the path is "+System.getProperty("user.dir")+"");
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Utilities\\common.properties");
             prop = new Properties();
            prop.load(fis);
            String URL_Link = prop.getProperty("URL");
            driver.get(URL_Link);
            driver.manage().window().maximize();
            Thread.sleep(3000);
        }
        catch (Exception e)
        {
            System.out.println("the error is found now");
        }
    }
}

