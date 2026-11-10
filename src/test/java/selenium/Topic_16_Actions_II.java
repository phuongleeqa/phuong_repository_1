package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;
import java.util.List;

public class Topic_16_Actions_II {
    WebDriver driver;
    Actions actions;


    @BeforeClass
    public void  initialBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        actions = new Actions(driver);

        System.out.println("Driver Info: " + driver.toString());
    }


    @Test
    public void TC_01_Double_Click(){
        driver.get("https://automationfc.github.io/basic-form/index.html");

        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

        if (driver.toString().contains("Firefox")){
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(By.xpath("//button[text()='Double click me']")));}

        actions.pause(Duration.ofSeconds(3)).perform();

        actions.doubleClick(driver.findElement(By.xpath("//button[text()='Double click me']"))).perform();

        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='Hello Automation Guys!']")).isDisplayed());
    }

    @Test
    public void TC_02_Right_Click() throws InterruptedException {
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

        actions.contextClick(driver.findElement(By.xpath("//span[text()='right click me']"))).perform();
        actions.pause(Duration.ofSeconds(2)).perform();

        Assert.assertTrue(driver.findElement(By.cssSelector("li.context-menu-icon-quit")).isDisplayed());

        actions.moveToElement(driver.findElement(By.cssSelector("li.context-menu-icon-quit"))).perform();
        actions.pause(Duration.ofSeconds(2)).perform();

        Assert.assertTrue(driver.findElement(By.cssSelector("li.context-menu-icon-quit.context-menu-visible.context-menu-hover")).isDisplayed());

        actions.click(driver.findElement(By.cssSelector("li.context-menu-icon-quit"))).perform();
        Thread.sleep(2000);

        driver.switchTo().alert().accept();
        Thread.sleep(2000);

        Assert.assertFalse(driver.findElement(By.cssSelector("li.context-menu-icon-quit")).isDisplayed());

    }

    @Test
    public void TC_03_Fahasa(){
        driver.get("https://www.fahasa.com/");
        actions.pause(Duration.ofSeconds(15)).perform();


        actions.moveToElement(driver.findElement(By.cssSelector("span.icon_menu"))).perform();
        actions.pause(Duration.ofSeconds(2)).perform();

        actions.moveToElement(driver.findElement(By.xpath("//span[@class='menu-title' and text()='Sách Trong Nước'"))).perform();
        actions.pause(Duration.ofSeconds(2)).perform();

        actions.moveToElement(driver.findElement(By.xpath("//div[contains(@class,'fhs_menu_content')]//a[text()='Quản Trị - Lãnh Đạo']"))).perform();
        actions.pause(Duration.ofSeconds(2)).perform();

        Assert.assertTrue(driver.findElement(By.xpath("//ol[@class='breadcrumb']//strong[text()= 'Quản Trị - Lãnh Đạo']")).isDisplayed());
    }

    @Test
    public void TC_04_ClickAndHold_Block(){
        driver.get("https://automationfc.github.io/jquery-selectable/");

        List<WebElement> numbers = driver.findElements(By.cssSelector("ol#selectable>li"));
        actions.clickAndHold(numbers.get(5))
                .pause(Duration.ofSeconds(2)).moveToElement(numbers.get(23))
                .pause(Duration.ofSeconds(2)).release()
                .perform();
        Assert.assertEquals(driver.findElement(By.cssSelector("ol#selectable>li.ui-selected")).getSize(), 15);
    }

    @Test
    public void TC_05_ClickAndHold_Random(){
        driver.get("https://automationfc.github.io/jquery-selectable/");

        List<WebElement> numbers = driver.findElements(By.cssSelector("ol#selectable>li"));
        actions.keyUp(Keys.CONTROL).perform();

        actions.click(numbers.get(4))
                .click(numbers.get(11))
                .click(numbers.get(13))
                .click(numbers.get(20))
                .click(numbers.get(23))
                .perform();

        actions.keyDown(Keys.CONTROL).perform();

        Assert.assertEquals(driver.findElement(By.cssSelector("ol#selectable>li.ui-selected")).getSize(), 5);

    }

    //    3 - Clean
    @AfterClass
    public void cleanBrowser(){
        driver.quit();

    }
}
