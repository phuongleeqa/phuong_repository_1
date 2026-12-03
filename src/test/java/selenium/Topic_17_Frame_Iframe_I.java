package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic_17_Frame_Iframe_I {


    WebDriver driver;
    Actions actions;

    @BeforeClass
    public void  initialBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        //Tương tác với Browser
        //Windows/Alert/Frame (Iframe)/ Cookies/Log

    }


    @Test
    public void TC_01_Iframe() throws InterruptedException {
        //Home (Site A)
        driver.get("https://toidicodedao.com/");

        //Switch site A to site B
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[title*='Facebook Social Plugin")));
        Thread.sleep(5000);

       driver.findElement(By.xpath("//a[text()='Tôi đi code dạo']")).isDisplayed();

        Assert.assertEquals(driver.findElement(
                By.xpath("//a[text()='Tôi đi code dạo']/parent::div/following-sibling::div")).getText(),
                "379,034 followers");
    }

    @Test
    public void TC_02_JQuery() throws InterruptedException {
        driver.get("https://jqueryui.com/dialog/");

        driver.switchTo().frame(driver.findElement(By.cssSelector("div#content iframe.demo-frame")));

        Assert.assertTrue(driver.findElement(By.cssSelector("div.ui-dialog")).isDisplayed());

        driver.findElement(By.cssSelector("button.ui-dialog-titlebar-close")).click();
        Thread.sleep(3000);

        Assert.assertFalse(driver.findElement(By.cssSelector("div.ui-dialog")).isDisplayed());

        driver.switchTo().defaultContent();

        driver.findElement(By.cssSelector("input[name='s']")).sendKeys("Dialog");
        Thread.sleep(3000);
    }

    @Test
    public void TC_03_FormSite() throws InterruptedException {
        driver.get("https://www.formsite.com/templates/education/campus-safety-survey/");

        driver.findElement(By.cssSelector("img[alt='Campus Safety Survey']")).click();
        Thread.sleep(3000);

        //driver.switchTo().frame("frame-one85593366");
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe#frame-one85593366")));


        new Select(driver.findElement(By.xpath("//label[contains(text(), 'Year')]//following-sibling::select"))).selectByVisibleText("Sophomore");

        new Select(driver.findElement(By.xpath("//label[contains(text(), 'Residence')]//following-sibling::select"))).selectByVisibleText("West Dorm");

        new Select(driver.findElement(By.xpath("//label[contains(string(), 'Public Safety')]//following-sibling::select"))).selectByVisibleText("Good");

        Assert.assertTrue(driver.findElement(By.cssSelector("input#FSsubmit")).isDisplayed());

        driver.switchTo().defaultContent();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//a[contains(text(), 'Class Registration Form")).click();

    }

    @Test
    public void TC_04_HDFC() throws InterruptedException {
        driver.get("https://now.hdfc.bank.in/auth/realms/retail/protocol/openid-connect/auth?response_type=code&client_id=bb-web-client&state=c1RMaTR5QVY0cEVDQm1qQTVYbUVvQ2E1QUUyUEhyRkFvWE9TempIeGQ5TXJT&redirect_uri=https%3A%2F%2Fnow.hdfc.bank.in%2Fretail-app%2Fselect-context&scope=openid&code_challenge=CTD6e4Hodyl__xANXvoSayaGG3M90GSPUlBk-uCXhWo&code_challenge_method=S256&nonce=c1RMaTR5QVY0cEVDQm1qQTVYbUVvQ2E1QUUyUEhyRkFvWE9TempIeGQ5TXJT");

        driver.switchTo().frame(driver.findElement(By.xpath("//frame")));

        driver.findElement(By.cssSelector("input[name='fldLoginUserId']")).sendKeys("john.terry");
        driver.findElement(By.cssSelector("a.login-btn")).click();

        driver.switchTo().defaultContent();
        Thread.sleep(3000);

        driver.findElement(By.cssSelector("input#keyboard")).sendKeys("john.terry2026");
        driver.findElement(By.cssSelector("a.login-btn")).click();
        Thread.sleep(3000);

        Assert.assertEquals(driver.findElement(By.cssSelector("p.error-msg")).getText(), "Customer ID/IPIN (Password) is invalid. Please try again");
    }

    //    3 - Clean
    @AfterClass
    public void cleanBrowser(){
        driver.quit();

    }
}
