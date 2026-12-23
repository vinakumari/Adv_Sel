package adv_selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class _5ReadDataBasedOnCondition {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		 String expectedTestId = "tc_01";
	        String data1 = "";
	        String data2 = "";
	       
	        boolean flag = false;

	        FileInputStream fis = new FileInputStream("C:\\Users\\sonu4\\OneDrive\\Desktop\\data\\BrandsName.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);

	        Sheet sh = wb.getSheet("Brands");

	        int rowCount = sh.getLastRowNum();

	        for (int i = 0; i <= rowCount; i++) {

	            String data = "";

	            try {
	                data = sh.getRow(i).getCell(0).toString();

	                if (data.equals(expectedTestId)) {

	                    flag = true;

	                    data1 = sh.getRow(i).getCell(1).toString();
	                    data2 = sh.getRow(i).getCell(2).toString();
	                  break;
	                }

	            } catch (Exception e) {

	            }
	        }

	        if (flag == true) {

	            System.out.println(data1);
	            System.out.println(data2);
	          
	        } else {

	            System.out.println(expectedTestId + " data is not available");

	        }

	        wb.close();

	}

}
