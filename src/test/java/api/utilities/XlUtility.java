package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XlUtility {

	 public FileInputStream fi;
	 public FileOutputStream fo;
	 public XSSFWorkbook workbook;
	 public XSSFSheet sheet;
	 public XSSFRow row;
	 public XSSFCell cell;
	 String filepath;
	 

	    public  XlUtility(String filePath) throws IOException {
	      this.filepath= filepath;
	    }

	  
	    public int getRowCount(String sheetName) throws IOException
	    {
	    	System.out.println("Hi33");
	    	fi= new FileInputStream(filepath);
	    	System.out.println("Hi4");
	    	workbook = new XSSFWorkbook(fi);
	    	System.out.println("Hi5");
	    	sheet = workbook.getSheet(sheetName);
	    	System.out.println("Hi6");
	    	int rowcount= sheet.getLastRowNum();
	    	System.out.println("Hi");
	    	workbook.close();
	    	System.out.println("Hi");
	    	fi.close();
	    	return rowcount;    	
	    }
	    
	    public int get_colCount(String sheetName, int rownum) throws IOException
	    {
	    	fi = new FileInputStream(filepath);
	    	workbook = new XSSFWorkbook(fi);
	    	sheet= workbook.getSheet(sheetName);
	    	row=sheet.getRow(rownum);
	    	int cell_count= row.getLastCellNum();    
	    	workbook.close();
	    	fi.close();
	    	return cell_count;
	    }
	   
	    
	  public String getCellData(String sheetName, int rownum, int col) throws IOException
	  {
		  	fi = new FileInputStream(filepath);
		  	workbook = new XSSFWorkbook(fi);
	    	sheet = workbook.getSheet(sheetName);
	    	row = sheet.getRow(rownum);
	    	cell= row.getCell(col);
	    	DataFormatter formatter= new DataFormatter();
	    	String data;
	    	try {
	    		data = formatter.formatCellValue(cell);
	    	}
	    	catch(Exception e)
	    	{
	    		data="";
	    	}
			return data;
	  }
	}

