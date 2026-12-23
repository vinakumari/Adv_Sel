package adv_selenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class _7WriteMultipleDataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		  // Step 1: Specify the Excel file path
        FileInputStream fis =
                new FileInputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\BrandsName.xlsx");

        // Step 2: Open the workbook
        Workbook wb = WorkbookFactory.create(fis);

        // Step 3: Access the sheet
        Sheet sh = wb.getSheet("newsheet");

        // Step 4: Create a row
        Row row = sh.createRow(0);

        // Step 5: Create cells and write data
        row.createCell(0).setCellValue("Bike Brand");
        row.createCell(1).setCellValue("Bike Name");
        row.createCell(2).setCellValue("Price");

        // Step 6: Create another row
        Row row1 = sh.createRow(1);

        row1.createCell(0).setCellValue("Hero");
        row1.createCell(1).setCellValue("Xpulse 200");
        row1.createCell(2).setCellValue(160000);

        // Step 7: Write data into Excel file
        FileOutputStream fos =
                new FileOutputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\BrandsName.xlsx");

        wb.write(fos);

        // Step 8: Close resources
        fos.close();
        wb.close();
        fis.close();

        System.out.println("Data written successfully");

	}

}
