package org.utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Date;

public class ScreenshotUtils {

    WebDriver driver;
    Logger logger= LogManager.getLogger(ScreenshotUtils.class);

    public ScreenshotUtils(WebDriver driver){
        this.driver=driver;
    }
    public void takeScreenshot(String fileName){
        try {
            logger.debug("Taking screenshot for method.");
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Date date=new Date();
            String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmmss").format(date);

            FileUtils.copyFile(src, new File(".//testOutput//screenshots//"+fileName+"_"+timeStamp+".png"));
        }
        catch(Exception e){
            logger.error("Error occurred while taking screenshot");
            }
        }
}
