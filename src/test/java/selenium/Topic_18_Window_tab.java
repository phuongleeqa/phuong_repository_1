package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class Topic_18_Window_tab {
    WebDriver driver;
    @BeforeClass
    public void  initialBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void TC_01() throws InterruptedException {
        //GUID la Global Uniqe Identifier

        driver.get("https://automationfc.github.io/basic-form/index.html");

        // lay ra Window ID cua tab hien tai ma driver dang dung (Active)
        String githubID = driver.getWindowHandle();

        driver.findElement(By.xpath("//a[text()='GOOGLE']")).click();
        Thread.sleep(3000);

        //Lay ra tat ca Window ID
        switchToWindowByID(githubID);
        Thread.sleep(3000);

        driver.findElement(By.cssSelector("textarea[name='q']")).sendKeys("Search");
        Thread.sleep(1000);
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        switchToWindowByTitle("Selenium WebDriver");

        driver.findElement(By.xpath("//a[text()='FACEBOOK']")).click();
        Thread.sleep(1000);

        switchToWindowByTitle("Facebook");
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("input[name ='email']")).sendKeys("test123@gmail.com");
        driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("122334344");

        closeAllWindow(githubID);
    }

    //Chi ap dung vs 2 Window/Tab
    private void switchToWindowByID(String WindowID) {
        Set<String> allIDs = driver.getWindowHandles();

        for (String id : allIDs){
            if (!id.equals(WindowID)){
                driver.switchTo().window(id);
            }
        }
    }
    private void switchToWindowByTitle(String title){
        Set<String> allIDs = driver.getWindowHandles();

        for (String id : allIDs){
            System.out.println("Window ID = " + id);
            driver.switchTo().window(id);
            String pageTitle = driver.getTitle();
            if (pageTitle.equals(title)){
                break;
            }
        }

    }

    private void closeAllWindow(String windowID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs){
            if (!id.equals(windowID)){
                driver.switchTo().window(id);
                driver.close();
            }
        }

        driver.switchTo().window(windowID);
    }

    @Test
    public void TC_02_TechPanda(){
        driver.get("http://live.techpanda.org/");

        driver.findElement(By.xpath("//a[text()='Mobile']")).click();
        driver.findElement(By.xpath("//a[text()='Samsung Galaxy']/parent::h2/following-sibling::div[@class='actions']//a[text()='Add to Compare']")).click();
        driver.findElement(By.xpath("//a[text()='Iphone']/parent::h2/following-sibling::div[@class='actions']//a[text()='Add to Compare']")).click();
        driver.findElement(By.xpath("//a[text()='Sony Xperia']/parent::h2/following-sibling::div[@class='actions']//a[text()='Add to Compare']")).click();

        String mobileWindowID = driver.getWindowHandle();

        driver.findElement(By.cssSelector("button[title='Compare']")).click();

        switchToWindowByID(mobileWindowID);

        Assert.assertEquals(driver.findElement(By.cssSelector("div.page-title>h1")).getText(),"COMPARE PRODUCTS");

        driver.findElement(By.cssSelector("button[title='Close Window']")).click();

        switchToWindowByTitle("Mobile");

        driver.findElement(By.cssSelector("input#search")).sendKeys("Samsung Galaxy");
    }
    //    3 - Clean
    @AfterClass
    public void cleanBrowser(){
        //driver.quit();

    }
}
