package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class Topic_06_Element_Command
{
    WebDriver driver;

    @BeforeClass
    public void initBrowser(){
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
    }

    @Test
    public void TC_01() {

    }

    @AfterClass
    public void closeBrowser(){driver.quit();}
}
