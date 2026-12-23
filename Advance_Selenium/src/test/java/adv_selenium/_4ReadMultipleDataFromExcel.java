package adv_selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class _4ReadMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\BrandsName.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Brands");
		int rowCount = sh.getLastRowNum();

		for (int i = 1; i <= rowCount; i++) {
			Row row = sh.getRow(i);

			String brandname = row.getCell(0).toString();
			String products = row.getCell(1).toString();
			String productsn = row.getCell(2).toString();

			System.out.println(brandname + "\t" + products + "\t" + productsn);
		}

		wb.close();

	}

}
