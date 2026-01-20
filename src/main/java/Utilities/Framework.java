package Utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Framework {

    Logger log = LogManager.getLogger(WebDriver.class);
    public Framework()
    {
        log.info("this is the start");
    }

    public void FClick(WebElement ele)
    {
        ele.click();
        log.info("element is clicked");
    }
    public  void FsendKeys(WebElement ele, String data)
    {
        ele.sendKeys(data);
        log.info("element is filled with "+data+" data");
    }
}
