package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic_16_Actions {
    WebDriver driver;
    Actions actions;

    @BeforeClass
    public void  initialBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        actions = new Actions(driver);
    }


    @Test
    public void TC_01_Hover(){
        driver.get("https://automationfc.github.io/jquery-tooltip/");

        actions.moveToElement(driver.findElement(By.cssSelector("input#age")))
                .perform();
        actions.pause(Duration.ofSeconds(3)).perform();

        Assert.assertEquals(driver.findElement(By.cssSelector("div.ui-tooltip-content")).getText(),
                "We ask for your age only for statistical purposes.");

    }

    @Test
    public void TC_02_login(){
        driver.get("https://coinmarketcap.com/");

        //actions.moveToElement(driver.findElement(By.xpath("//div[text()='Dashboard']"))).perform();
        //actions.pause(Duration.ofSeconds(5)).perform();

        //driver.findElement(By.xpath("//div.[@class='section']//a[text()='Bitcoin ETFs']")).click();

        //Actions click
        //actions.click(driver.findElement(By.xpath("//div.[@class='section']//a[text()='Bitcoin ETFs']"))).perform();

        Assert.assertTrue(driver.findElement(By.xpath("//div/a[text()= 'Bitcoin ETFs']")).isDisplayed());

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
