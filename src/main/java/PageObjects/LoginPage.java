package PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import javax.naming.spi.InitialContextFactoryBuilder;

public class LoginPage {

    @FindBy(xpath = "//*[@id=\"name\"]")
    public WebElement Name;
}
