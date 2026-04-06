package utils;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileUtil {

	XSSFWorkbook wb;
	//constructor for reading excel path
	public ExcelFileUtil(String ExcelPath)throws Throwable
	{
		FileInputStream fi = new FileInputStream(ExcelPath);
		wb = new XSSFWorkbook(fi);
	}
	//method for counting no of rows
	public int rowCount(String Sheetname)
	{
		return wb.getSheet(Sheetname).getLastRowNum();
	}
	//method for reading celldata
	public String getCellData(String sheetname,int row,int column)
	{
		String data ="";
		if(wb.getSheet(sheetname).getRow(row).getCell(column).getCellType()==CellType.NUMERIC)
		{
			int celldata =(int) wb.getSheet(sheetname).getRow(row).getCell(column).getNumericCellValue();
			data =String.valueOf(celldata);
		}
		else
		{
			data = wb.getSheet(sheetname).getRow(row).getCell(column).getStringCellValue();
		}
		return data;
		
	}
	//method for writing results
	public void setCelldata(String sheetname,int row,int column,String status,String Results)throws Throwable
	{
		FileInputStream fi = new FileInputStream(Results);
		XSSFWorkbook wbout = new XSSFWorkbook(fi);
		fi.close();
		
		XSSFSheet ws = wbout.getSheet(sheetname);
		XSSFRow rowNum = ws.getRow(row);
		if(rowNum == null) {
			rowNum = ws.createRow(row);
			
		}
		XSSFCell cell = rowNum.createCell(column);
		cell.setCellValue(status);
		
		FileOutputStream fo = new FileOutputStream(Results);
		wbout.write(fo);
		fo.close();
		wbout.close();
	}

	


}
