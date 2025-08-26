package org.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;

public class ExcelReader {

    public static void main(String[] args) {
        ExcelReader excelReader=new ExcelReader();
        Object[][] arr=excelReader.readExcel("src\\test\\resources\\data\\MyData.xlsx");
        excelReader.displayArray(arr);
    }

    public Object[][] readExcel(String pathToExcel){
        Object[][] ret = new Object[0][0];
        try(FileInputStream fis= new FileInputStream(pathToExcel)){
            Workbook workbook=new XSSFWorkbook(fis);
            XSSFSheet sheet= (XSSFSheet) workbook.getSheet("users");

            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getPhysicalNumberOfCells();

            ret = new String[rows-1][cols];

            System.out.println("Rows are: "+rows);
            System.out.println("Columns are: "+cols);

            Iterator<Row> rowIterator=sheet.iterator();

            int rowIndex=1;
            Row row = rowIterator.next();
            while (rowIterator.hasNext()){
                row = rowIterator.next();
                Iterator<Cell> cellIterator=row.cellIterator();

                String[] cells=new String[row.getLastCellNum()];
                int cellIndex=0;
                while(cellIterator.hasNext()){
                    Cell cell= cellIterator.next();
                    CellType type = cell.getCellType();
                    String value="";
                    switch (type){
                        case NUMERIC:
                            value=String.valueOf(cell.getNumericCellValue());
                            break;

                        case STRING:
                            value=cell.getStringCellValue();
                            break;
                    }
                    ret[rowIndex-1][cellIndex]=value;
                    cellIndex++;
                }
                rowIndex++;
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }

        return ret;
    }


    public void displayArray(Object[][] arr){
        for(int i=0; i< arr.length;i++){
            Object[] arrInner = arr[i];
            for (Object o : arrInner) {
                System.out.println(o);
            }
        }
    }
}
