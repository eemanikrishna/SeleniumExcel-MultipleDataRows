package org.example.excel;
 
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;
 
public class ExcelReader {
 
    public static String getData(int serial, int column) throws Exception {
 
        FileInputStream file = new FileInputStream("src/test/resources/data/test1.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheet("Sheet1");
        String data = sheet.getRow(serial).getCell(column).toString();
        workbook.close();
 
        return data;
    }
}