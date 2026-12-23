package adv_selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class _3ReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\BrandsName.xlsx");
		
		// add dependency for read data from excel
		
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet("Brands").getRow(7).getCell(1).toString();
	//	Row r ow = sh.getRow(7);
	//	String data = row. (1).getStringCellValue();
		
		System.out.println(data);
		wb.close();

	}

}
