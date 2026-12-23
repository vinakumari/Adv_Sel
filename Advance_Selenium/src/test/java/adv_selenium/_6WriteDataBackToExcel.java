package adv_selenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class _6WriteDataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\testcasedata1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Sheet1");
//		Row row = sh.getRow(1);
//		Cell cel = row.createCell(3);
		
//		cel.setCellType(CellType.STRING);
//		cel.setCellValue("fail");
		
		wb.getSheet("Sheet1").getRow(1).createCell(3).setCellValue("pass");
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\testcasedata1.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("=======Executed===========");

	}

}
