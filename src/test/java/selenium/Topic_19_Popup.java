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
import java.util.List;

public class Topic_19_Popup {
    WebDriver driver;
    @BeforeClass
    public void  initialBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        setImplicitTimeout(longTimeout);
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

    @Test
    public void TC_04_NotInDom() throws InterruptedException {
        driver.get("https://tiki.vn/");
        Thread.sleep(5000);

        setImplicitTimeout (shortTimeout);
       List<WebElement> popupContainer = driver.findElements(By.cssSelector("div#VIP_BUNDLE"));
        setImplicitTimeout (longTimeout);

        if (popupContainer.size() >0 && popupContainer.get(0).isDisplayed()){
            driver.findElement(By.cssSelector("div#VIP_BUNDLE img[alt='close-icon']")).click();
            Thread.sleep(3000);
            System.out.println("Popup is displayed and closed!!!");
        }
        else {
            System.out.println("Popup is not displayed!");
        }
        
        driver.findElement(By.cssSelector("div[data-view-id='header_header_account_container']")).click();

        WebElement loginPopup = driver.findElement(By.cssSelector("div.ReactModal__Content"));

        Assert.assertTrue(loginPopup.isDisplayed());

        driver.findElement(By.cssSelector("p.login-with-email")).click();
        driver.findElement(By.xpath("//button[text()= 'Đăng nhập']")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//span[@class='error-mess' and text()='Email không được để trống']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//span[@class='error-mess' and text()='Mật khẩu không được để trống']")).isDisplayed());

        driver.findElement(By.cssSelector("button.btn-close>img")).click();
        Thread.sleep(3000);

        setImplicitTimeout(shortTimeout);
        Assert.assertEquals(driver.findElements(By.cssSelector("div.React_Content")).size(),0);
        setImplicitTimeout(longTimeout);
    }

    @Test
    public void TC_05_MaiPhuong_NotInDOM () throws InterruptedException {
        driver.get("https://ngoaingu24h.vn/");

        driver.findElement(By.xpath("//button[text()= 'Đăng nhập']")).click();

        List<WebElement> loginPopup = driver.findElements(By.cssSelector("div.MuiDialog-container>div"));

        //Khi popup hien thi va luon co trong HTML
        Assert.assertTrue(driver.findElement(By.cssSelector("div.MuiDialog-container>div")).isDisplayed());
        Assert.assertTrue(loginPopup.size() > 0 && loginPopup.get(0).isDisplayed());

        driver.findElement(By.cssSelector("input[autocomplete='username']")).sendKeys("testa1@gmail.com");
        driver.findElement(By.cssSelector("input[autocomplete='new-password']")).sendKeys("Pass1111@@@@");

        driver.findElement(By.xpath("//form//button[text()='Đăng nhập']")).click();
        Assert.assertEquals(driver.findElement(By.cssSelector("div#notistack-snackbar")).getText(), "Bạn đã đăng nhập sai tài khoản hoặc mật khẩu!");

        driver.findElement(By.cssSelector("button.close-btn")).click();
        Thread.sleep(2000);

        setImplicitTimeout(shortTimeout);
        loginPopup = driver.findElements(By.cssSelector("div.MuiDialog-container>div"));
        setImplicitTimeout(longTimeout);

        Assert.assertTrue(loginPopup.size()==0 && loginPopup.isEmpty());

    }

    //    3 - Clean
    @AfterClass
    public void cleanBrowser(){
        driver.quit();

    }

    private void setImplicitTimeout(long timeInSecond) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSecond));
    }

    private long shortTimeout = 5;
    private long longTimeout = 30;

}
