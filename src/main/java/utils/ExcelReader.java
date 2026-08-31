package utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;


// Bad practice
// row and col > 0
public class ExcelReader {

    public static String getExcelData(
            String excelFileName,
            String sheetName,
            int rowNum,
            int colNum) {

        try (FileInputStream file = new FileInputStream(excelFileName);
             Workbook workbook = WorkbookFactory.create(file)) {

            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(rowNum - 1);

            DataFormatter formatter = new DataFormatter();

            return formatter.formatCellValue(
                    row.getCell(colNum - 1)
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to read Excel file: " + excelFileName,
                    e
            );
        }
    }
}