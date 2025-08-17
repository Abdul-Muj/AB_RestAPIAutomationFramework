package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name = "AllData")
	public String [][] AllDataProvider()
	{
		String filename = System.getProperty("user.dir")+"//TestData//TestData.xlsx";
		int ttlRowCnt =  ReadExcelFile.getRowCount(filename, "Sheet1");
		int ttlColCnt = ReadExcelFile.getColCount(filename, "Sheet1");
		
		String userdata[][] = new String[ttlRowCnt-1][ttlColCnt];
		
		for(int rowNo=1; rowNo<ttlRowCnt; rowNo++)
		{
			for(int colNo=1; colNo<ttlColCnt; colNo++)
			{
				userdata[rowNo-1][colNo] = ReadExcelFile.getCellValue(filename, "Sheet1", rowNo, colNo);
					
			}
		}
		return userdata;
		
	}
	
	@DataProvider(name = "UserNamesData")
	public String [] UserNamesDataProvider()
	{
		String filename = System.getProperty("user.dir")+"//TestData//TestData.xlsx";
		int ttlRowCnt =  ReadExcelFile.getRowCount(filename, "Sheet1");
		//int ttlColCnt = ReadExcelFile.getColCount(filename, "Sheet1");
		
		String UserNamesData[] = new String[ttlRowCnt-1];
		
		for(int rowNo = 1; rowNo<ttlRowCnt; rowNo++)
		{
			UserNamesData[rowNo-1] = ReadExcelFile.getCellValue(filename, "Sheet1", rowNo, 1);
		}
		return UserNamesData;
		
	}

}
