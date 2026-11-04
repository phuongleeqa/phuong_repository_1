package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_05_WebBrowser_Commands {

    WebDriver driver;


    @BeforeClass
    public void  initialBrowser() {
        driver = new FirefoxDriver();

        driver.get("https://demo.nopcommerce.com/login");
    }


    @Test
    public void TC_01_Register(){

    }

    @Test
    public void TC_02_login(){

    }
    //    3 - Clean
    @AfterClass
    public void cleanBrowser(){
        driver.quit();

    }

}