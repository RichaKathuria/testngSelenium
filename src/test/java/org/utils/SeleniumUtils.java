package org.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SeleniumUtils {
    static Logger logger= LogManager.getLogger(SeleniumUtils.class);

    public static void waitForSeconds(int seconds){
        try{
        Thread.sleep(seconds);}
        catch (InterruptedException e) {
           logger.error(e.getMessage());
        }
    }
}
