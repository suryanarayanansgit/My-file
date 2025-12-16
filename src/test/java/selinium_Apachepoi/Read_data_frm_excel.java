package selinium_Apachepoi;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_data_frm_excel {
	public static void main(String [] args) throws IOException {
//workbook >sheets > row > column 
	FileInputStream fs= new FileInputStream(System.getProperty("user.dir")+"\\TestData\\opencart_testData.xlsx");
	XSSFWorkbook wb= new XSSFWorkbook(fs);
	XSSFSheet sf =wb.getSheet("Sheet1");
	int row_no= sf.getLastRowNum();
	System.out.println("your row size is *****************------"+row_no);
	int colum_no=sf.getRow(0).getLastCellNum();
	System.out.println("column number is --------------"+colum_no);
	
	System.out.println("----------------------------------------------------------------------------");
	for(int r=1;r<=row_no;r++) {
		
		for(int c=0;c<colum_no;c++) {
			
XSSFRow row=sf.getRow(r);
XSSFCell cell=row.getCell(c);
System.out.print(cell.toString()+"\t");
		
		}
		System.out.println();
	}
	System.out.println("-----------------------------------------------------------------------------");
	
}
}
