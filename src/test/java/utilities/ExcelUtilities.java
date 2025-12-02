package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {

	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow row;
	public static XSSFCell cell;
	String path;
	
	public ExcelUtilities(String  path)
	{
		this.path=path;
	}
	
	public  int getRowCount(String xlsheet) throws IOException
	{
		fi=new FileInputStream(path);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		int totalRows=ws.getLastRowNum();
		wb.close();
		fi.close();
		return totalRows;
	}
	
	public  int getColCount(String xlsheet,int rowNum) throws IOException
	{
		fi=new FileInputStream(path);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		XSSFRow row=ws.getRow(rowNum);
		int totalCol=row.getLastCellNum();
		wb.close();
		fi.close();
		return totalCol;
		
	}
	public  String getCellData(String xlsheet,int rowNum,int cellNum) throws IOException
	{
		fi=new FileInputStream(path);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		XSSFRow currentRow=ws.getRow(rowNum);
        XSSFCell cellData=currentRow.getCell(cellNum);
        String cellStringData=cellData.toString();
//        try
//        {
//        	cellStringData=cell.toString();
//        }
//        catch(Exception e)
//        {
//        	cellStringData=" ";
//        }
		wb.close();
		fi.close();
		return cellStringData;
        
	}
	public static void setCellValue(String filePath,String xlsheet,int rowNum,int col,String data,String xlfile) throws IOException
	{
		fi=new FileInputStream(filePath);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rowNum);
		
		cell=row.createCell(col);
		cell.setCellValue(data);
		fo=new FileOutputStream(xlfile);
		wb.write(fo);
		wb.close();
		fo.close();
	}
	
	public static void fillGreenColour(String filePath,String xlsheet,int rowNum,int cellNum,String xlfile) throws IOException
	{
	        
			fi=new FileInputStream(filePath);
			wb=new XSSFWorkbook(fi);
			ws=wb.getSheet(xlsheet);

            row=ws.getRow(rowNum);
            cell =row.getCell(cellNum);

	        // Create style
	        XSSFCellStyle style = wb.createCellStyle();

	        // Set background color to green
	        style.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
	        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

	        // Apply style to the cell
	        cell.setCellStyle(style);

	        fi.close();

	        // Write back to file
			fo=new FileOutputStream(xlfile);
			wb.write(fo);
			wb.close();
			fo.close();

	}
	
	public static void fillRedColour(String filePath,String xlsheet,int rowNum,int cellNum,String xlfile) throws IOException
	{
	        
			fi=new FileInputStream(filePath);
			wb=new XSSFWorkbook(fi);
			ws=wb.getSheet(xlsheet);

            row=ws.getRow(rowNum);
            cell =row.getCell(cellNum);

	        // Create style
	        XSSFCellStyle style = wb.createCellStyle();

	        // Set background color to green
	        style.setFillForegroundColor(IndexedColors.RED.getIndex());
	        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

	        // Apply style to the cell
	        cell.setCellStyle(style);

	        fi.close();

	        // Write back to file
			fo=new FileOutputStream(xlfile);
			wb.write(fo);
			wb.close();
			fo.close();

	}
	
}
