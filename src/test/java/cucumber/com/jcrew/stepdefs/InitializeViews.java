package cucumber.com.jcrew.stepdefs;

import com.cucumber.listener.Reporter;
import com.jcrew.cucumber.container.DomPOJO;
import com.jcrew.cucumber.util.ExcelUtils;
import com.jcrew.cucumber.util.e2e.E2ECommon;
import com.jcrew.cucumber.view.DomView;
import com.jcrew.helper.BrowserDriver;
import com.jcrew.helper.GenericMethods;
import com.jcrew.helper.PropertyLoader;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Saurav on 5/9/19.
 */
public class InitializeViews extends E2ECommon {

	protected WebDriver driver = null;
	private static boolean dunit = false;
	public static String Filename ="e2eReport.xlsx";
    int execute = 1;
    int MAOorderprocesscounter=0;
    int passcounter=0;

	@Before("@Initialize")
	public void beforeScenario() throws Throwable {
		init();
	}

	private void init() throws Throwable {
		driver = BrowserDriver.getCurrentDriver(PropertyLoader.getBrowserType());
		DomView.init();
		
	}

	@After("@Initialize")
	public void afterScenario() throws Throwable {
		try {
		BrowserDriver.close();
		}catch(Exception e) {
			System.out.println("");
		}
		DomPOJO.cleanPojo();		
		writeExceldata();
		writeExcelWMSdata();
		countorderfulfilledMAO();
		writedatafulfilledbyMAO();
		List<String> errors = new ArrayList<>();
		GenericMethods.setAssertFails(errors);
	}
	
	 public void writeExcelWMSdata() throws FileNotFoundException, Throwable{
		 
		 ExcelUtils testDataReader;
	    	testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + Filename, "e2e", "");
	    	
	    	int fRow = testDataReader.getSearchTextFirstRowNum();
	    	int lRow = testDataReader.getSearchTextLastRowNum();
	    	int ColumnExecstsvalue;
	    	int MAOfinalsts;
	    	int ColumnExecutedBy;
	    
	    	String isExecutionCompleted=null;
	    	String MAOfinalstsdata=null;
	    	String user =null;
	    	
	    	for(int wmsrec=fRow;wmsrec<=lRow; wmsrec++) {
	    		
	    		ColumnExecutedBy = testDataReader.getColumnNumberFromExcel(0, "ExecutionUserMAO");
	            user = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(wmsrec).getCell(ColumnExecutedBy)));
	            
	    		ColumnExecstsvalue = testDataReader.getColumnNumberFromExcel(0, "ExecutionStatusMAO");
	        	isExecutionCompleted = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(wmsrec).getCell(ColumnExecstsvalue)));
	        	
	        	MAOfinalsts =testDataReader.getColumnNumberFromExcel(0, "MAOOrderUpdatedStatus");
	            MAOfinalstsdata=String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(wmsrec).getCell(MAOfinalsts)));
	            
	            if(!(user.isEmpty())) {
	    		if(((MAOfinalstsdata.contains("Partially")))|| (isExecutionCompleted.contains("LDC"))) {
	    			
	    			testDataReader.setCellValueInExcel(wmsrec, "ExecuteInWMS", "Yes");
	    			
	    		}else {
	    			testDataReader.setCellValueInExcel(wmsrec, "ExecuteInWMS", "No");
	    		}
	    	  }
	      }
		 
	    	testDataReader.writeAndSaveExcel();
	 }
	
     public void writeExceldata() throws FileNotFoundException, Throwable{
    	
    	ExcelUtils testDataReader;
    	testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + Filename, "e2e", "");
    	
    	int fRow = testDataReader.getSearchTextFirstRowNum();
    	int lRow = testDataReader.getSearchTextLastRowNum();
    	
    	String isExecute = null; 
    	String isExecutionCompleted = null;
    	String user =null;
    	String Orderlinesdataval=null;
    	String MAOfinalstsdata=null;
    	String MAOdestActvaldata=null;
    	
    	int ColumnExecstsvalue;
    	int ColumnExecutedBy;
    	int Orderlines;
    	int MAOfinalsts;
    	int MAOdestActval;
     
    	
    	for(int i=fRow;i<=lRow;i++) {
    	isExecute = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(execute)));
    	ColumnExecstsvalue = testDataReader.getColumnNumberFromExcel(0, "ExecutionStatusMAO");
    	isExecutionCompleted = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ColumnExecstsvalue)));
    	ColumnExecutedBy = testDataReader.getColumnNumberFromExcel(0, "ExecutionUserMAO");
        user = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ColumnExecutedBy)));
        Orderlines = testDataReader.getColumnNumberFromExcel(0, "MAOOrderLines");
        Orderlinesdataval =String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(Orderlines)));
        MAOfinalsts =testDataReader.getColumnNumberFromExcel(0, "MAOOrderUpdatedStatus");
        MAOfinalstsdata=String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(MAOfinalsts)));
        MAOdestActval = testDataReader.getColumnNumberFromExcel(0, "MAODestinationAction");
        MAOdestActvaldata=String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(MAOdestActval)));
    	
        if(isExecute.equalsIgnoreCase("yes")&&isExecutionCompleted.isEmpty()){
    	if(!(user.isEmpty())){
    		if(!(Orderlinesdataval.isEmpty())&&(!(MAOdestActvaldata.isEmpty()))){
    			if(!(MAOfinalstsdata.isEmpty())){
    				String setcolumn = "ExecutionStatusMAO";
    				String setdata = "Complete";
    				testDataReader.setCellValueInExcel(i, setcolumn, setdata);
//    				testDataReader.writeAndSaveExcel();
//    				break;
    			}
    			else if((MAOfinalstsdata.isEmpty())){
    				
    				String setcolumn = "ExecutionStatusMAO";
    				String setdata = "LDC items Released";
    				testDataReader.setCellValueInExcel(i, setcolumn, setdata);
 //   				testDataReader.writeAndSaveExcel();
//    				break;
    			}
    			else if((MAOdestActvaldata.contains("merge")) && (MAOdestActvaldata.contains("pickup"))){
    				
    				String setcolumn = "ExecutionStatusMAO";
    				String setdata = "Out of Scope scenario";
    				testDataReader.setCellValueInExcel(i, setcolumn, setdata);
 //   				testDataReader.writeAndSaveExcel();
 //   				break;
    			}
    	
      
    	}else {
    		String setcolumn = "ExecutionStatusMAO";
          	String setdata = "InComplete";
          	testDataReader.setCellValueInExcel(i, setcolumn, setdata);
 //         	testDataReader.writeAndSaveExcel();  
 //         	break;
    	}
       }
      }
    }
    	testDataReader.writeAndSaveExcel(); 	
  }
   
   public void countorderfulfilledMAO() throws FileNotFoundException, Throwable{
	   	
	   String Reportname ="e2eReport.xlsx";
		ExcelUtils testDataReader;
		testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + Reportname, "e2e", "");
		int fRow = testDataReader.getSearchTextFirstRowNum();
		int lRow = testDataReader.getSearchTextLastRowNum();
		int executecolumn=1;
		int fulfillmentTypecol;
		String fulfillmentTypecolval=null;
		String Execute =null;
		String ExecutionCompleted=null;
		String user=null;
		String MAOordercolmndata=null;
		String MAOupdatedstsdata=null;
		
		for(int i=fRow;i<=lRow;i++) {
   		Execute = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(executecolumn)));
   		int ExecutionCompletedcolm = testDataReader.getColumnNumberFromExcel(0, "ExecutionStatusMAO");
   		ExecutionCompleted = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ExecutionCompletedcolm)));
   		int ExecutedBycolm = testDataReader.getColumnNumberFromExcel(0, "ExecutionUserMAO");
   		user =String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ExecutedBycolm)));
   		int ColumnMAOorder = testDataReader.getColumnNumberFromExcel(0, "MAOOrderNumStatus");
		MAOordercolmndata=String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ColumnMAOorder)));
		int Finalcolumndata = testDataReader.getColumnNumberFromExcel(0, "MAOOrderUpdatedStatus");
		MAOupdatedstsdata =String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(Finalcolumndata)));
		fulfillmentTypecol = testDataReader.getColumnNumberFromExcelwithpartialmatch(0, "Fulfilment");
		fulfillmentTypecolval = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(fulfillmentTypecol)));
		
		if(Execute.equalsIgnoreCase("yes")&&(!(ExecutionCompleted.isEmpty()))) {
		if((fulfillmentTypecolval.equalsIgnoreCase("MAO")) || (fulfillmentTypecolval.equalsIgnoreCase("BOTH"))) {
   		if(!(user.isEmpty())){
   		if(!(MAOordercolmndata.isEmpty())){
   		if(!(ExecutionCompleted.isEmpty())){
   			if(!(ExecutionCompleted.contains("Incomplete") && ExecutionCompleted.contains("Out of Scope scenario"))){
   				passcounter = passcounter+1;
   		  }
   		}
   		if(!(MAOupdatedstsdata.isEmpty())){
   			
   			MAOorderprocesscounter =MAOorderprocesscounter+1;
   			
   		  }
   		 }
   		}
   	  }
	}
   }
		System.out.println(" Total Rows processed by MAO -" + passcounter);
		System.out.println(" Total Rows fulfilled by MAO -" + MAOorderprocesscounter);
 }

   
   public void writedatafulfilledbyMAO() throws FileNotFoundException, Throwable{
	   	
	   String Reportname ="e2eReport.xlsx";
		ExcelUtils testDataReader;
		testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + Reportname, "e2estatus", "");
		int fRow = testDataReader.getSearchTextFirstRowNum();
		int lRow = testDataReader.getSearchTextLastRowNum();
		int jobcolumn=0;
		String jobcolumntext=null;
		
		for(int i=fRow;i<=lRow;i++) {
		
		jobcolumn = testDataReader.getColumnNumberFromExcel(0, "Job Details");
		jobcolumntext = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(jobcolumn)));
		
		if(!(jobcolumntext.isEmpty())){
			if(jobcolumntext.contains("MAO")){
				
				String processsetcolumn = "No.of orders/Line Items Processed";
				
				int processdata = MAOorderprocesscounter;
				String processsetdata = Integer.toString(processdata);
				
		      	testDataReader.setCellValueInExcel(i, processsetcolumn, processsetdata);
		      	BrowserDriver.waitForSec(5);
		      	
		      	String passsetcolumn = "Status";
		      	
		      	int passdata = passcounter;
				String passsetdata = Integer.toString(passdata);
				String passsetdatupdt = "Pass".concat(passsetdata);
				
				testDataReader.setCellValueInExcel(i, passsetcolumn, passsetdatupdt);
				BrowserDriver.waitForSec(5);
		      	
		      	testDataReader.writeAndSaveExcel();
		      	BrowserDriver.waitForSec(5);
		      	break;
				
			}
		  }
		}
   }
   
}