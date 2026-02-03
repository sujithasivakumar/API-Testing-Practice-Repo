package api.utilities;

import java.io.IOException;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.DataProvider;

public class dataProviders {
	
	static int row_count;
	
	@DataProvider(name="Data")
	public  static String[][] getAlldata() throws IOException
	{
	
		System.out.println("Hi");
		String path= System.getProperty("user.dir")+ "\\src\\test\\resources\\users_data.xlsx";
		System.out.println(path);
		
		XlUtility xl = new XlUtility(path);
		 System.out.println("hi22");
	
		try {
		 row_count= xl.getRowCount("Sheet1");
		 //System.out.println(row_count);
		}
		catch(Exception e)
		{
			System.out.println("rowcount Excep  !"+e);
		}
		 System.out.println("hi22");
		int col_count= xl.get_colCount("Sheet1", 1);
		 System.out.println("hi22");
		String apidata[][] = new String[row_count][col_count];
		
	    for(int i=1;i<=row_count;i++)
	    {
	    	for(int j=0;j<col_count;j++)
	    	{
	   		 System.out.println("inside4");
	    		apidata[i-1][j]= xl.getCellData("Sheet1",row_count,col_count);
	    	}
	    }
		return apidata;
		
		
	}

}
