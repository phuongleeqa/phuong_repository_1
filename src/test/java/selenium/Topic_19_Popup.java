package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Topic_19_Popup {
    WebDriver driver;
    @BeforeClass
    public void  initialBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    //    2 - Action/Execute: Tuong tac len elements enter verify/....

    @Test
    public void TC_01_DeHieu() throws InterruptedException {
        driver.get("https://dehieu.vn/");

        WebElement registerPopup = driver.findElement(By.cssSelector("div.modal-dialog"));

        if (registerPopup.isDisplayed()) {
            driver.findElement(By.cssSelector("div.modal-dialog button.close")).click();
            Thread.sleep(3000);
        }

        String courseName = "Khóa học Lập Trình PLC Mitsubishi";
        driver.findElement(By.cssSelector("input.search-form")).sendKeys(courseName);
        driver.findElement(By.cssSelector("i.fa-search")).click();

        Assert.assertEquals(driver.findElement(By.cssSelector("h3.title>a")).getDomAttribute("title"),courseName );

    }

    @Test
    public void TC_02_VNK_InDom() throws InterruptedException {
        driver.get("https://vnk.edu.vn/");

        Thread.sleep(5000);

        WebElement marketingPopup = driver.findElement(By.cssSelector("div.pum-container"));

        if (marketingPopup.isDisplayed()) {
            driver.findElement(By.cssSelector("button.pum-close")).click();
            Thread.sleep(3000);
        }

        driver.findElement(By.cssSelector("button.btn-danger")).click();

        Assert.assertEquals(driver.getCurrentUrl(),"https://vnk.edu.vn/lich-khai-giang/");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.title-content>h1")).getText(), "Lịch Khai Giảng Trung Tâm VNK EDU");
    }

    @Test
    public void TC_03_KMPlayer_InDom() throws InterruptedException {
        driver.get("https://www.kmplayer.com/home");

        WebElement popupContainer = driver.findElement(By.cssSelector("div.pop-container"));

        if (popupContainer.isDisplayed()) {
            driver.findElement(By.cssSelector("span.close_icon")).click();
            Thread.sleep(3000);
        }

        new Select(driver.findElement(By.cssSelector("select#selectLang"))).selectByVisibleText("한국어");

    }

    //    3 - Clean
    @AfterClass
    public void cleanBrowser(){
        driver.quit();

    }

}
