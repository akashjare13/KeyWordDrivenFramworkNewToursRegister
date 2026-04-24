package TestExecution;

import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import ReadExcelFile.ReadExcel;
import UiOperationEx.ReadPropertyFile;
import UiOperationEx.UiOperationPgm;

public class RegisterTestCase {

	WebDriver driver;
	
	@Test
	public void register() throws Exception {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		ReadExcel readExcel = new ReadExcel();
		ReadPropertyFile readPropertyFile = new ReadPropertyFile();
		Properties readProperties = readPropertyFile.getProperty();
		UiOperationPgm uiOperationPgm = new UiOperationPgm(driver);
		
		Sheet sheet = readExcel.readExcelFile("C:\\NetTech\\Selenium\\Notes" +"\\", "KeywordDrivenNewTours.xlsx", "Register");
		int rowCount = sheet.getLastRowNum();
		//int rowCount = sheet.getLastRowNum()-sheet.getFirstRowNum();
		for(int i=1;i<=rowCount;i++) {
			Row row = sheet.getRow(i);
			if(row.getCell(0).toString().length()==0) {
				//Print test cases details on console
				System.out.println(row.getCell(1).toString()+"---"+row.getCell(2).toString()+"---"+row.getCell(3).toString()+"---"+row.getCell(4).toString());
				//call perform function to perform operation on UI
				uiOperationPgm.perform(readProperties, row.getCell(1).toString(), row.getCell(2).toString(),row.getCell(3).toString(),row.getCell(4).toString());
				Thread.sleep(1000);
			}
			else {
				//print the new test cases when it started
				System.out.println("New test case "+row.getCell(0).toString()+" Started");
			}
		}
		
		driver.quit();
	}
}
