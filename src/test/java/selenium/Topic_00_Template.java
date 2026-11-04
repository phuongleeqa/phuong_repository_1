package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_00_Template {

//    1 - Setup: OS/Browser/Web/Page/Data
      WebDriver driver;
     @BeforeClass
     public void  initialBrowser() {
         driver = new FirefoxDriver();

         driver.get("https://demo.nopcommerce.com/login");
     }

//    2 - Action/Execute: Tuong tac len elements enter verify/....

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
