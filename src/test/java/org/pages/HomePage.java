package org.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.utils.SeleniumUtils;

public class HomePage extends BasePage{

    WebDriver driver;
    Logger logger= LogManager.getLogger(HomePage.class);

    public HomePage(WebDriver driver){
        super(driver);
        this.driver=driver;
        actions=new Actions(driver);

    }

    public void search(String word){
        logger.debug("Searching on Wiki Homepage");
        WebElement searchBox =wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("#search-input input"))));
        actions.click(searchBox).sendKeys(word).build().perform();
        SeleniumUtils.waitForSeconds(2);
        driver.findElement(By.cssSelector("button[type=\"submit\"]")).click();
        SeleniumUtils.waitForSeconds(10);

    }
}
