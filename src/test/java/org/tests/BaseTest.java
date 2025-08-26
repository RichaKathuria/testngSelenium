package org.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.pages.HomePage;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.utils.PropertiesReader;
import org.utils.ScreenshotUtils;

import java.io.File;
import java.time.Duration;

public class BaseTest {

    ThreadLocal<WebDriver> threadLocal=new ThreadLocal<>();

    HomePage homePage;
    ScreenshotUtils screenshotUtils;

    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        threadLocal.set(driver);
        PropertiesReader.readProps();
        String url = PropertiesReader.getValue("URL");
        driver.get(url);
        homePage=new HomePage(driver);
        screenshotUtils=new ScreenshotUtils(driver);
        File file = new File(".//testOutput//screenshots//");
        file.mkdirs();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup(ITestResult result){
        screenshotUtils.takeScreenshot(result.getMethod().getMethodName());
        threadLocal.get().quit();
    }

    public WebDriver getDriver(){
        return threadLocal.get();
    }
}
