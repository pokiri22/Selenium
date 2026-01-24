package Selenium_Basics;

import PageObjects.LoginPage;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Utilities.Framework;
import Utilities.Basic;

public class WebDriver_Basics extends Basic {
  @BeforeMethod
  public void easyfun() throws InterruptedException
  {
      Framework x = new Framework();
      LoginPage LP = PageFactory.initElements(driver,LoginPage.class);
      x.FsendKeys( LP.Name ,(prop).getProperty("UserName"));
      Thread.sleep(3000);
  }
}
