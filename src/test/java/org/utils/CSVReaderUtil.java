package org.utils;

import com.opencsv.CSVReader;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReaderUtil {

    public static void main(String[] args) {
        Object[][] arr=new CSVReaderUtil().readCSV("src\\test\\resources\\data\\MyData.csv");
        new ExcelReader().displayArray(arr);
    }
    public Object[][] readCSV(String pathToCSV){

        List<Object[]> list = new ArrayList<>();
        try(CSVReader br = new CSVReader(new FileReader(pathToCSV));){

            String[] nextLine;

            boolean isHeader=true;

            while ((nextLine=br.readNext())!=null){

                if(isHeader){
                    isHeader=false;
                    continue;
                }

                list.add(nextLine);
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }

        Object[][] arr=new Object[list.size()][];

        for(int i=0; i<list.size(); i++){
            arr[i]=list.get(i);
        }
        return arr;
    }
}
