package ReadExcelFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
	
	public Sheet readExcelFile(String filePath,String fileName,String sheetName) throws IOException {
		
		File file = new File(filePath +"\\"+fileName);
		FileInputStream fis = new FileInputStream(file);
		String extensionFile = fileName.substring(fileName.indexOf("."));
		Workbook wb = null;
		
		if(extensionFile.equalsIgnoreCase(".xlsx")) {
			wb = new XSSFWorkbook(fis);
		}
		else if(extensionFile.equalsIgnoreCase(".xls")) {
			wb = new HSSFWorkbook(fis);
		}
		else {
			System.out.println("No extension match");
		}
		Sheet sheet = wb.getSheet(sheetName);
		return sheet;
		
		
	}

}
