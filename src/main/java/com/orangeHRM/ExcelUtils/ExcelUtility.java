package com.orangeHRM.ExcelUtils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ExcelUtility {

    private Workbook workbook;
    private Sheet sheet;

    public ExcelUtility(String path, String sheetname) throws IOException {
       FileInputStream fis = new FileInputStream(path);
       workbook= new XSSFWorkbook(fis);
       sheet = workbook.getSheet(sheetname);
    }

    public String sendCellData(int row, int col,String string){
        Cell cell = sheet.getRow(row).getCell(col);
        return cell.toString().trim();
    }


}
