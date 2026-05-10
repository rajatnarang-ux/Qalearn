package utils;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    // Login Data

    public static Object[][] getLoginData() {

        Object[][] data = null;

        try {

            FileInputStream fis =
                    new FileInputStream(
                    "testdata/LoginData.xlsx");

            XSSFWorkbook workbook =
                    new XSSFWorkbook(fis);

            XSSFSheet sheet =
                    workbook.getSheet("LoginData");

            int rows =
                    sheet.getPhysicalNumberOfRows();

            int cols =
                    sheet.getRow(0)
                    .getPhysicalNumberOfCells();

            data = new Object[rows - 1][cols];

            for(int i = 1; i < rows; i++) {

                for(int j = 0; j < cols; j++) {

                    data[i - 1][j] =
                            sheet.getRow(i)
                            .getCell(j)
                            .toString();
                }
            }

            workbook.close();

        } catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }

    // Registration Data

    public static Object[][] getRegistrationData() {

        Object[][] data = null;

        try {

            FileInputStream fis =
                    new FileInputStream(
                    "testdata/RegistrationData.xlsx");

            XSSFWorkbook workbook =
                    new XSSFWorkbook(fis);

            XSSFSheet sheet =
                    workbook.getSheet("RegisterData");

            int rows =
                    sheet.getPhysicalNumberOfRows();

            int cols =
                    sheet.getRow(0)
                    .getPhysicalNumberOfCells();

            data = new Object[rows - 1][cols];

            for(int i = 1; i < rows; i++) {

                for(int j = 0; j < cols; j++) {

                    data[i - 1][j] =
                            sheet.getRow(i)
                            .getCell(j)
                            .toString();
                }
            }

            workbook.close();

        } catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }
}