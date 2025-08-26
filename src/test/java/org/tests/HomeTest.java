package org.tests;

import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.utils.CSVReaderUtil;
import org.utils.ExcelReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class HomeTest extends BaseTest{


    private Logger logger= LogManager.getLogger(String.valueOf(HomeTest.class));

    @Test(dataProvider = "giveUsersInfo", enabled = false)
    public void verifyInfo(String nameValue, String classValue){
        logger.debug("Started test");
        System.out.println("The name is "+nameValue);
        System.out.println("The value is "+classValue);
    }

    @DataProvider(name="giveUsersInfo")
    public Object[][] giveUserData(){
        logger.debug("Fetching data");
        return new ExcelReader().readExcel("src\\test\\resources\\data\\MyData.xlsx");
    }

    @Test(dataProvider = "fromCSV")
    public void searchOnWiki(String key, String enabled){
        logger.debug("Started test");
        System.out.println("The key is "+key+" and enabled is "+enabled);
        if(!(Boolean.valueOf(enabled))){
            throw new SkipException("Method skipped as enabled value is false.");
        }
        homePage.search(key);
    }

    @DataProvider(name="fromCSV")
    public Object[][] fromCSV(){
        logger.debug("Fetching data");
        return new CSVReaderUtil().readCSV("src\\test\\resources\\data\\MyData.csv");
    }
}
