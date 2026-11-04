package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_08_Element_Exc_1 {
    WebDriver driver;
    @BeforeClass
    public void initBrowser(){
        driver = new ChromeDriver();

    }

    @Test
    public void TC_01_Displayed() {

    }

    @Test
    public void TC_02_Enabled() {

    }

    @Test
    public void TC_03_Selected() {

    }

    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}
