package Selenium_Grid;

import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class MyOwnGrid
{
    @Test
    public void test1() throws InterruptedException, MalformedURLException
    {
        String cmdurl = "http://172.16.174.50:4444/wd/hub";
        DesiredCapabilities cap = new DesiredCapabilities();
        cap.setPlatform(Platform.WIN11);
        cap.setBrowserName("chrome");

        WebDriver driver = new RemoteWebDriver(new URL(cmdurl),cap);
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("king pokiri");
        Thread.sleep(5000);
    }
    @Test
    public void test2() throws InterruptedException,MalformedURLException
    {
        String cmdurl = "http://172.16.174.50:4444/wd/hub";
        DesiredCapabilities cap = new DesiredCapabilities();
        cap.setPlatform(Platform.WIN11);
        cap.setBrowserName("MicrosoftEdge");

        WebDriver driver = new RemoteWebDriver(new URL(cmdurl),cap);
        driver.get("https://www.geeksforgeeks.org/");
        Thread.sleep(5000);
    }
}