package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	@DataProvider(name="loginData")
	public String[][] getData() throws IOException
	{
		String path=".\\testData\\openCart_loginData.xlsx";//taking xl files from test data
		
		ExcelUtilities xlUtil=new ExcelUtilities(path);//Creating object for xl utilities
		
		int totalRows=xlUtil.getRowCount("Sheet1");
		int totalCols=xlUtil.getColCount("Sheet1",1);
		
		String logindata[][]= new String[totalRows][totalCols];//Creating two dimensional array which can store xl data
		
		for (int i=1;i<totalRows;i++)//bcz i=1 ===leaving header in xl
		{
			for(int j=0;j<totalCols;j++)
			{
				logindata[i-1][j]=xlUtil.getCellData("Sheet1", i, j);//i-1 bcz array index start with 0 not with 1
			}
		}
		
		
		return logindata;
	}

}
