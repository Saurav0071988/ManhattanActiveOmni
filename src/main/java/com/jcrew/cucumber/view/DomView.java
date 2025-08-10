package com.jcrew.cucumber.view;


import com.cucumber.listener.Reporter;
import com.jcrew.cucumber.container.DomContainer;
import com.jcrew.cucumber.container.DomPOJO;
import com.jcrew.cucumber.util.E2EPropertyReader;
import com.jcrew.cucumber.util.ExcelUtils;
import com.jcrew.cucumber.util.e2e.E2ECommon;
import com.jcrew.helper.BrowserDriver;
import com.jcrew.helper.DatabaseReader;
import com.jcrew.helper.HttpJcrewClient;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;



public class DomView extends E2ECommon {
	static String UName;
	static String pwd;
	static String orderStatus;
	static int itm;
	static int locpath;
	static int PickupLines;
	static int entrybarcode;
	static int OrderLines;
	static String itemdata;
	public static String packagenumber;
	static String Pckupitemdata;
	static String PackageNum;
	static String locdata;
	static String Pklocdata;
	static String Deliverymethodtxt;
	static String shipfromloc;
	static String DestinationActiontxt;
	private static DomContainer domContainer;
	static String devToolsPwd = "whap319";
	protected static E2EPropertyReader e2ePropertyReader = E2EPropertyReader.getPropertyReader();
	static String domUrl = null;
	static String devToolsUrl = null;
	static String actualWeight = "1.05";
	static ArrayList<String> items =null;
	static ArrayList<String> allitems = null;
	static ArrayList<String> packagedata = null;
	static ArrayList<String> DestAct = null;
	static ArrayList<String> ShipLoc = null;
	static ArrayList<String> Pckupitems = null;
	static ArrayList<String> locs = null;
	static ArrayList<String> Pklocs = null;
	static ArrayList<String> itemFC = null;
	public static String orderNum;
	public static String Itemdata;
	public static String DestAction;
	public static String locname;
	public static String FCdata;
	public static String signatuteURL = "http://jue-esmsf-q11/saving-signature-SPU_5/index_jcrew.php?";
	public static String ManualRcvingURL = "http://jue-esmsf-q11/Manual_receiving/T_R_drop_down.php";
	

	public static void loginUser(String username, String password) throws InterruptedException, Throwable, IOException{
		domContainer.MAOusername.sendKeys(username);
		BrowserDriver.waitForSec(2);
		domContainer.MAOuserlogin.click();
		BrowserDriver.waitForSec(3);
		domContainer.MAOpassword.sendKeys(password);
		BrowserDriver.waitForSec(2);
		domContainer.MAOlogin.click();
		BrowserDriver.waitForElementToVisible(domContainer.MenuOption, 360);
//		BrowserDriver.waitForElementToVisible(domContainer.MenuOption, 5);
	}

	
	public static void getEnvUrl() throws Exception {
		if (e2ePropertyReader.getProperty("env").equalsIgnoreCase("Steel")) {
			domUrl = e2ePropertyReader.getProperty("q5URL");
			devToolsUrl = e2ePropertyReader.getProperty("q5DevToolsUrl");
		} else if (e2ePropertyReader.getProperty("env").equalsIgnoreCase("Platinum")) {
			domUrl = e2ePropertyReader.getProperty("q3Url");
			devToolsUrl = e2ePropertyReader.getProperty("q3DevToolsUrl");
		}
	}

	public static void selectMenu() {
		// BrowserDriver.waitForElementToBeClickable(domContainer.menu, 30);
		
		domContainer.menu.click();
		domContainer.orderLifeCycle.click();
		domContainer.salesOrders.click();
		domContainer.showFilterOptions.click();
		for (int i = 0; i <= 10; i++) {
			domContainer.selectFilterOptions.click();
			try {
				domContainer.selectFilterOptionsAll.click();
				domContainer.selectFilterButtonOk.click();
				break;
			} catch (ElementNotVisibleException e) {
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e1) {
					e1.printStackTrace();
				}
				System.out.println("failed to select filter option in try " + i);
				if (i == 10) {
					e.printStackTrace();
					Assert.fail("Failed to select filter");
				}
			}
		}
	}

	public static void OrdersMenu() throws AWTException {
		domContainer.MenuOption.click();
		BrowserDriver.waitForSec(7);
		domContainer.OrderOption.click();
		BrowserDriver.waitForSec(7);
		domContainer.KeyboardArrow.click();
		BrowserDriver.waitForSec(2);
		domContainer.BMOrder.click();
		BrowserDriver.waitForSec(2);
		domContainer.Applybtn.click();
		BrowserDriver.waitForSec(5);
	}
	
	public static void enterOrderNumber(String orderNum) {
		domContainer.BMOrderNum.clear();
		BrowserDriver.waitForSec(4);
		domContainer.BMOrderNum.sendKeys(orderNum);
		System.out.println(" Order Number entered  - " + orderNum);
		Reporter.addStepLog(" Order Number entered  - " + orderNum);
		
		BrowserDriver.waitForSec(2);
	}
		

	public static void enterStoreOrder(String orderNum) {
			domContainer.SearchArea.clear();
			BrowserDriver.waitForSec(2);
			domContainer.SearchArea.sendKeys(orderNum);
			BrowserDriver.waitForSec(2);
		}
	
	public static void selectordertype() {
		domContainer.SelectorderTypeFilter.click();
		domContainer.SelectorderType.click();
		domContainer.OKbutton.click();
		BrowserDriver.waitForSec(2);
	}

	public static void Reenter(String orderNumberUsed) throws Throwable {
		domContainer.BMOrderNum.sendKeys(orderNumberUsed);
		BrowserDriver.waitForSec(2);
	}
	
	public static void clickOnApply() throws Throwable {
		domContainer.applyFilter.click();
		BrowserDriver.waitForSec(2);
	}

	public static void Apply() throws Throwable {
		domContainer.applyFilterMAO.click();
		BrowserDriver.waitForSec(2);
	}

	public static void verifyOrderInSearchResults() {
		String orderTpe = domContainer.orderType.getText();
		DomPOJO.setOrderType(orderTpe);
		Assert.assertTrue(!domContainer.orderStatus.isEmpty());
		
	}
	
	
	public static void MAOOrderInitialDetails() throws Throwable {
		String Reportname ="e2eReport.xlsx";
		ExcelUtils testDataReader;
		testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + Reportname, "e2e", "");
		int fRow = testDataReader.getSearchTextFirstRowNum();
    	int lRow = testDataReader.getSearchTextLastRowNum();
    	int fulfillmentTypecol;
    	String fulfillmentTypecolval=null;
    	String Execute = null; 
    	String ExecutionCompleted = null;
    	String user=null;
    	String MAOordercolmndata=null;
    	int executecolumn=1;
    	ArrayList<String> MAOorder = new ArrayList<String>();
    	ArrayList<String> MAOinists = new ArrayList<String>();
		ArrayList<String> ReleaseItem = new ArrayList<String>();
		ArrayList<String> ReleaseItemLoc = new ArrayList<String>();
		ArrayList<String> DestAction = new ArrayList<String>();
	
    	for(int i=fRow;i<=lRow;i++) {
    		fulfillmentTypecol = testDataReader.getColumnNumberFromExcelwithpartialmatch(0, "Fulfilment");
    		fulfillmentTypecolval = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(fulfillmentTypecol)));
    		Execute = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(executecolumn)));
    		int ExecutionCompletedcolm = testDataReader.getColumnNumberFromExcel(0, "ExecutionStatusMAO");
    		ExecutionCompleted = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ExecutionCompletedcolm)));
    		int ExecutedBycolm = testDataReader.getColumnNumberFromExcel(0, "ExecutionUserMAO");
    		user =String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ExecutedBycolm)));
    		int ColumnMAOorder = testDataReader.getColumnNumberFromExcel(0, "MAOOrderNumStatus");
			MAOordercolmndata=String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(i).getCell(ColumnMAOorder)));
    		if(Execute.equalsIgnoreCase("yes")&&ExecutionCompleted.isEmpty()) {
    		if((fulfillmentTypecolval.equalsIgnoreCase("MAO")) || (fulfillmentTypecolval.equalsIgnoreCase("BOTH"))) {
    		if(!(user.isEmpty())){
    			if(MAOordercolmndata.isEmpty()){
    			String setcolumnorderlevel = "MAOOrderNumStatus";
    			String setcolumnlinelevel = "MAOOrderLines";
    			String setcolumnDeliverytypedata = "MAODestinationAction";
    			
    			int RowCount = (domContainer.RowCountOrder.size());
    			
    			System.out.println("BM order has orderlines -" +RowCount);
    			
    			if(RowCount>0){
    			
    			for(int ordercount=0; ordercount<RowCount; ordercount++){
    				String MAOordernum = domContainer.BMMAOOrdernum.get(ordercount).getText();	
    				BrowserDriver.waitForSec(2);
    				MAOorder.add(MAOordernum);
    				String MAOOrdersts=domContainer.BMMAOOrderstatus.get(ordercount).getText();
    				MAOinists.add(MAOOrdersts);
    		
    				domContainer.OrderLinecheckbox.get(ordercount).click();
    				BrowserDriver.waitForSec(2);
    				
    				if((MAOinists.get(ordercount).equalsIgnoreCase("Released"))|| (MAOinists.get(ordercount).equalsIgnoreCase("Partially Released"))){
    					ViewOrderDetails();
    					int ReleaseLineIdcount =domContainer.Orderdetailsheader.size();
    					for(int RelLines=0;RelLines<ReleaseLineIdcount;RelLines++)
    					{
    						String releaseditem = domContainer.MAOItems.get(RelLines).getText();
    						ReleaseItem.add(releaseditem);
    						String releaseloc = domContainer.Shipfromloc.get(RelLines).getAttribute("title");
    						ReleaseItemLoc.add(releaseloc);
    						String destActionval = domContainer.DestActiontype.get(RelLines).getText();
    						DestAction.add(destActionval);
    					}
    							
    				}
    				try {
    				domContainer.OrderLineclear.click();
					BrowserDriver.waitForSec(3);
    				}catch(Exception e) {
    					System.out.println("");
    				}
					domContainer.OrderLinecheckbox.get(ordercount).click();
					BrowserDriver.waitForSec(3);
    			}	 
    			
    			String getMAOorder = MAOorder.toString();
    			String getinists =MAOinists.toString();
    			String setdata = getMAOorder.concat("-").concat(getinists).concat(";").concat("\n");
				testDataReader.setCellValueInExcel(i, setcolumnorderlevel, setdata);
				BrowserDriver.waitForSec(3);
				
				String getLineitm = ReleaseItem.toString();
				String getLineloc = ReleaseItemLoc.toString();
				String setdatalineval = getLineitm.concat("-").concat(getLineloc).concat(";").concat("\n");
				testDataReader.setCellValueInExcel(i, setcolumnlinelevel, setdatalineval);
				BrowserDriver.waitForSec(3);
				
				String getDestval = DestAction.toString();
				String setdatadestactval = getDestval.concat("\n");
				testDataReader.setCellValueInExcel(i, setcolumnDeliverytypedata, setdatadestactval);
				BrowserDriver.waitForSec(3);
				
    			testDataReader.writeAndSaveExcel();
				BrowserDriver.waitForSec(5);
				break;
    			    
    			   }else{
    					  String setcloumnfornoorderline ="MAOOrderNumStatus";
    					  String setdatafornoorderline = "No Data Found";
    					  
    					  testDataReader.setCellValueInExcel(i, setcloumnfornoorderline, setdatafornoorderline);
    					  testDataReader.writeAndSaveExcel();
    					  BrowserDriver.waitForSec(5);
    					  Reporter.addStepLog(" No MAO Order lines found ");
    					  break;
    				  }
    			
    			
    			}
    		}
     	}
	  }
	}
 }
	public static void updateMAOOrderFinalStatus() throws Throwable {
		String Reportname ="e2eReport.xlsx";
		ExcelUtils testDataReader;
		testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + Reportname, "e2e", "");
		int fRow = testDataReader.getSearchTextFirstRowNum();
    	int lRow = testDataReader.getSearchTextLastRowNum();
    	int executecolumn=1;
		String Execute =null;
		String ExecutionCompleted=null;
		String user=null;
		String MAOordercolmndata=null;
		String MAOupdatedstsdata=null;
		ArrayList<String> updtMAOorder = new ArrayList<String>();
		ArrayList<String> updtordersts = new ArrayList<String>();
		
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
    		if(Execute.equalsIgnoreCase("yes")&&ExecutionCompleted.isEmpty()) {
    		if(!(user.isEmpty())){
    		if(!(MAOordercolmndata.isEmpty())){	
    		if(MAOupdatedstsdata.isEmpty()){
    			
    			int updatedordercount = domContainer.MAOOrderstatus.size();
    			for(int reccount=0; reccount<updatedordercount; reccount++){
    				
    				String updatedMAOordernum = domContainer.BMMAOOrdernum.get(reccount).getText();
    				updtMAOorder.add(updatedMAOordernum);
    				String updatedordersts = domContainer.MAOOrderstatus.get(reccount).getText();
    				updtordersts.add(updatedordersts);	
    			}
    			
    			String setcolumnfinalsts = "MAOOrderUpdatedStatus";
				String setfinalstsdata = updtMAOorder.toString().concat("-").concat(updtordersts.toString()).concat(";").concat("\n");
				
				testDataReader.setCellValueInExcel(i, setcolumnfinalsts, setfinalstsdata);
				testDataReader.writeAndSaveExcel();
				BrowserDriver.waitForSec(2);
				break;
    		  }
    		 }
    		}
    	  }
		}	
	}
	
	
		public static boolean verifyMAOOrderInSearchResults(String orderNumberUsed) throws Throwable {
		
		int NotAvailRow =0;
		String Execute = null; 
		boolean result =true;
    	
		int RowCount = domContainer.RowCountOrder.size();
		if(RowCount==0){
			System.out.println(" No Order lines found in MAO for the Order " +orderNumberUsed);
			Reporter.addStepLog(" No Order lines found in MAO for the Order " +orderNumberUsed);
//			Assert.fail("No Order lines found in MAO for the Order " +orderNumberUsed);
			result= false;

		}else{
		if(RowCount>1){
		for(int iter=0;iter<RowCount; iter++){
		int	DCcount =0;
		int flag =0;
		
			String Ordersts=domContainer.BMMAOOrderstatus.get(iter).getText();
			BrowserDriver.waitForSec(2);

			if((Ordersts.equalsIgnoreCase("Released")) || (Ordersts.equalsIgnoreCase("Partially Released"))|| (Ordersts.equalsIgnoreCase("In Process"))){
			System.out.println(" **** The status of the Order :"+Ordersts);
			BrowserDriver.waitForSec(2);
			domContainer.OrderLinecheckbox.get(iter).click();
			BrowserDriver.waitForSec(2);
			ViewOrderDetails();
			
			OrderLines =domContainer.Orderdetailsheader.size();
			for(int Rcount=0;Rcount<OrderLines;Rcount++)
			{
			String shipfromlocation =domContainer.Shipfromtype.get(Rcount).getText();
			if(shipfromlocation.equalsIgnoreCase("LDC"))
			{
				flag=flag+1;
			System.out.println("Order line contains item to be fulfilled from DC");
			}else{
			System.out.println("Order line contains item to be fulfilled from Store");
			DCcount = DCcount+1;
			}
		}
			
		  }else{
			    NotAvailRow =NotAvailRow+1;
				System.out.println(" *** The status of the OrderLine is -"+Ordersts);
				if(NotAvailRow == RowCount){
				System.out.println("The status of the Order -"+ orderNumberUsed + " is not RELEASED or PARTIALLY RELEASED");
				Reporter.addStepLog("The status of the Order -"+ orderNumberUsed + " is not RELEASED or PARTIALLY RELEASED");
//				Assert.fail("The status of the Order -"+ orderNumberUsed + " is not RELEASED or PARTIALLY RELEASED");
				result=false;
				}
			}
			if(!(NotAvailRow>=1)){
			if(!(DCcount>=1)){
			domContainer.OrderLineclear.click();
			BrowserDriver.waitForSec(3);
			domContainer.OrderLinecheckbox.get(iter).click();
			BrowserDriver.waitForSec(3);
			if(flag>=RowCount){
			System.out.println("The Order -"+orderNumberUsed +" is an LDC order");
			Reporter.addStepLog("The Order -"+orderNumberUsed +" is an LDC order");
//			Assert.fail("The Order -"+orderNumberUsed +" is an LDC order");
			result=false;
			}
		  }else{
			  break;
		  }
		 }
		}	
		}else{
		
		int RowCountval = domContainer.RowCountOrder.size();
		for(int rowval=0; rowval<RowCountval; rowval++){
		String Ordersts=domContainer.MAOOrderstatus.get(rowval).getText();
		BrowserDriver.waitForSec(2);

		if((Ordersts.equalsIgnoreCase("Released")) || (Ordersts.equalsIgnoreCase("Partially Released"))|| (Ordersts.equalsIgnoreCase("In Process"))){
		System.out.println(" **** The status of the Order :"+Ordersts);
		Reporter.addStepLog(" **** The status of the Order :"+Ordersts);
		BrowserDriver.waitForSec(2);
		domContainer.MAOOrderselect.click();
		BrowserDriver.waitForSec(5);
		ViewOrderDetails();
		}else{
			System.out.println(" *** The status of the Order is -"+Ordersts);
			Reporter.addStepLog(" *** The status of the Order is -"+Ordersts);
			System.out.println("The status of the Order -" + orderNumberUsed +" is not RELEASED or PARTIALLY RELEASED");
			Reporter.addStepLog("The status of the Order -" + orderNumberUsed +" is not RELEASED or PARTIALLY RELEASED");
			result=false;
		    }
		   }
		  }
		 }
		
		return result;
    	}
	   
		
		public static void verifyMAOOrderInSearchResultsasPicked() {
			
			int Orderstscnt = domContainer.MAOOrderstatus.size();
			
			for(int stscount=0; stscount<Orderstscnt; stscount++){
			String Ordersts=domContainer.MAOOrderstatus.get(stscount).getText();
			BrowserDriver.waitForSec(2);

			if(Ordersts.equalsIgnoreCase("Picked"))
			{
			System.out.println(" **** The status of the Order :"+Ordersts);
			BrowserDriver.waitForSec(2);
			domContainer.MAOOrderselect.click();
			BrowserDriver.waitForSec(2);
			}else{
				System.out.println(" *** The status of the Order is -"+Ordersts);
				Assert.fail("The status of the Order is not PICKED");
			}
		}
    }
		
		public static void verifyMAOOrderstsTocancel(String orderNumberUsed) throws Throwable {
			
			int Orderstscount = domContainer.MAOOrderstatus.size();
			
			for(int stscount=0; stscount<Orderstscount; stscount++){
			
			String Ordersts=domContainer.MAOOrderstatus.get(stscount).getText();
			BrowserDriver.waitForSec(2);
			
			if(Ordersts.equalsIgnoreCase("Released"))
			{
			System.out.println(" **** The status of the Order :"+Ordersts+"The Order should be cancelled from PICK UP screen");
			BrowserDriver.waitForSec(2);
			
			domContainer.MAOOrderselect.click();
			BrowserDriver.waitForSec(2);
			ViewOrderDetails();
			
			OrderLines =domContainer.Orderdetailsheader.size();
			
			System.out.println("**** Number of order Lines present :"+OrderLines);
			
			for(int Rcount=0;Rcount<OrderLines;Rcount++){
				
				Deliverymethodtxt =domContainer.DeliveryMethodtype.get(Rcount).getText();
				DestAction = domContainer.DestActiontype.get(Rcount).getText();
				}
			
			for(int Rcount=0;Rcount<OrderLines;Rcount++)
			{
				
				 String shipfromloc =domContainer.Shipfromtype.get(Rcount).getText();
					
					if(!shipfromloc.equalsIgnoreCase("LDC"))
					{
					getItemdata();
					BrowserDriver.waitForSec(2);
					getlocation();
				   }
			     }
			 System.out.println("The item/items present in the order :"+allitems +"are allocated in the FC:"+locs);
		     domContainer.Closebtn.click();
		     
		     try{
		    	 BrowserDriver.loadPage(e2ePropertyReader.getProperty("Storeurl"));
		    	 BrowserDriver.waitForSec(40);
		     }catch(Throwable e){
			   System.out.println("");
		     }
		  
		     cancelOrder(orderNumberUsed); 
		     
		     try{
		    	 BrowserDriver.loadPage(e2ePropertyReader.getProperty("MAOurl"));
		    	 BrowserDriver.waitForSec(40);
		     }catch(Throwable e){
		    	 System.out.println("");
		     }
		     OrdersMenu();
		     enterOrderNumber(orderNumberUsed);
		     Apply();
		     verifyMAOOrderFinalStatus(orderNumberUsed);
		     
		}
			
			
			else if((Ordersts.equalsIgnoreCase("Back Ordered"))||(Ordersts.equalsIgnoreCase("Allocated"))){
					
				System.out.println(" **** The status of the Order :"+Ordersts+" should be cancelled from ORDERS screen");
				BrowserDriver.waitForSec(2);
				
				verifyMAOOrderUIcancel();
				
					}else{
						Assert.fail("Order having status - "+ Ordersts +" cannot be canceled");
						Reporter.addStepLog("Order having status - "+ Ordersts +" cannot be canceled");
					}
			}
		}
		public static void verifyMAOOrderUIcancel() {
			
			domContainer.MAOOrderselect.click();
			BrowserDriver.waitForSec(5);
			domContainer.MAOUIcancelbtn.click();
			BrowserDriver.waitForSec(5);
			String CancelBoxHeaderName =domContainer.Cancelboxheader.getText();
			BrowserDriver.waitForSec(4);
			if(CancelBoxHeaderName.equalsIgnoreCase("Cancel Order")){
			
				Select cancelreason = new Select(domContainer.CancelSelectDropdownmenu);
				cancelreason.selectByValue("CancelLine");
				BrowserDriver.waitForSec(4);
				domContainer.CancelDescription.click();
				BrowserDriver.waitForSec(4);
				domContainer.CancelDescription.sendKeys("Cancel The Order");
				BrowserDriver.waitForSec(2);
				domContainer.CancelDonebutton.click();
				BrowserDriver.waitForSec(2);
				try{
					
					    domContainer.CancelErrorSignal.isDisplayed();
						System.out.println("The selected Order Cannot be canceled as the order status has changed from Allocated");
						Reporter.addStepLog("The selected Order Cannot be canceled as the order status has changed from Allocated");
						BrowserDriver.waitForSec(3);
						domContainer.CancelErrorSignalOK.click();
						BrowserDriver.waitForSec(2);
					
				}catch(Throwable e){
					System.out.println("");
				}
				
				int Cancelordercount = domContainer.MAOOrderstatus.size();
				for(int ordercnt=0;ordercnt<Cancelordercount; ordercnt++){
				String Orderstscancel=domContainer.MAOOrderstatus.get(ordercnt).getText();
				BrowserDriver.waitForSec(2);
				
				Assert.assertTrue(Orderstscancel.equalsIgnoreCase("Canceled"));
				BrowserDriver.waitForSec(2);
				
				System.out.println(" **** The status of the Order is -"+Orderstscancel+" ****");
				BrowserDriver.waitForSec(2);
				}
				}else{
				Assert.fail("Cancel Order Reason selecting Window Not Operative");
				}
			}	
			
		
		
	/*	public static void MAOOrderFinalStatus() {
			
			Ordersts=domContainer.MAOOrderstatus.getText();
			BrowserDriver.waitForSec(2);
			String statusmsg ="Released";
			BrowserDriver.waitForSec(2);
			Assert.assertTrue(Ordersts.equalsIgnoreCase(statusmsg));
			BrowserDriver.waitForSec(2);
			domContainer.MAOOrderselect.click();
			BrowserDriver.waitForSec(2);
			System.out.println(Ordersts);
			
			}*/
		
		public static void verifyMAOOrderFinalStatus(String orderNumberUsed) {
			
			int Finalordercount = domContainer.MAOOrderstatus.size();
			
			for(int rowcount =0; rowcount<Finalordercount; rowcount++){
			String Ordersts=domContainer.MAOOrderstatus.get(rowcount).getText();
			BrowserDriver.waitForSec(4);
			if((Ordersts.equalsIgnoreCase("Packed")) ||(Ordersts.equalsIgnoreCase("Fulfilled")) ||(Ordersts.equalsIgnoreCase("Partially Fulfilled"))
					||(Ordersts.equalsIgnoreCase("Partially Packed")))
			{
				String MAOOrdernumFinal = domContainer.BMMAOOrdernum.get(rowcount).getText();
			
			
				
				System.out.println("The order has been completed successfully");
				BrowserDriver.waitForSec(2);
			}
			else if(Ordersts.equalsIgnoreCase("Back Ordered")){
				System.out.println("The order has been cancelled successfully");
				Reporter.addStepLog("The order has been cancelled successfully");
				BrowserDriver.waitForSec(2);
			}else{
				Reporter.addStepLog(" The Order -" + orderNumberUsed + " having final status as -" +Ordersts+ " has not been completed successfully");
				System.out.println(" The Order -" + orderNumberUsed + " having final status as -" +Ordersts+ " has not been completed successfully");
			}
		  }
		}
		public static void PerformMAOLogout() {
			
			domContainer.User.click();
			BrowserDriver.waitForSec(5);
			domContainer.LogoutBtn.click();
			BrowserDriver.waitForSec(5);
			String LogoutTxt =domContainer.LogoutMsg.getText();
			if(LogoutTxt.contains("out")){
				System.out.println("User has been Signed out successfully");
			} 
			if((allitems) != null) {
			allitems.clear();
			locs.clear();
			}
			
		}
		public static void ViewOrderDetails() throws Throwable{
			BrowserDriver.waitForSec(2);
			domContainer.orderstsbtn.click();
			BrowserDriver.waitForSec(4);
			Select choice = new Select(domContainer.OrderselectOptions);
			choice.selectByValue("fulfillment");
			BrowserDriver.waitForSec(5);
			}
			

		public static void itemstoreallocation() throws Throwable{
		
			domContainer.MenuOption.click();
			BrowserDriver.waitForSec(4);
			domContainer.InvSupplyOption.click();
			BrowserDriver.waitForSec(3);
			for (int i = 0; i < allitems.size(); i++) {
			domContainer.itemtxt.clear();		
			domContainer.itemtxt.sendKeys(allitems.get(i));

			BrowserDriver.waitForSec(3);
            Robot rob7 =new Robot();
			rob7.keyPress(KeyEvent.VK_ENTER);
			rob7.keyRelease(KeyEvent.VK_ENTER);
			BrowserDriver.waitForSec(3);
			getitemFC();			
					}

				
			System.out.println("The Facility for items from the list: "+allitems+ " is allocated to store :"+ itemFC);
}

		public static ArrayList<String> getitemFC() {
			itemFC = new ArrayList<String>();	
					
				int FCcount =domContainer.MAOFC.size();
				
				for(int count=0;count< FCcount; count++ )
				 {
					
				String AvalQty =domContainer.MAOAvalQty.get(count).getText();
				int qty =Integer.parseInt(AvalQty);
						
				if(qty>10)
				{
					 
				FCdata =domContainer.MAOFC.get(count).getText();
			         
				itemFC.add(FCdata);
				    }
				 }
					return itemFC;
			 }
		

		
	public static void LoginToStoreToPack(String orderNumberUsed) throws Throwable{

		        if(locs.size()>0){
			    for (int FC = 0; FC < locs.size(); FC++) {
			    try{	
				domContainer.storesearchOption.click();
			    }catch(Throwable e){
			     domContainer.storesearchOptionalt.click();
			    }
				BrowserDriver.waitForSec(4);
				domContainer.storesearchOption.clear();
				BrowserDriver.waitForSec(4);
				domContainer.storesearchOption.sendKeys(locs.get(FC));
	            BrowserDriver.waitForSec(4);
				String Storetitle =domContainer.settingsTitleOption.getText();
				
				if(!Storetitle.equalsIgnoreCase("SELECT STORE"))
				{   
					domContainer.storeselectOption.click();
					BrowserDriver.waitForSec(4);
					domContainer.settingsSAVEOption.click();
					BrowserDriver.waitForSec(2);
					domContainer.SettingsHomebtn.click();
					BrowserDriver.waitForSec(2);
					domContainer.settingsHOMEOption.click();
					BrowserDriver.waitForSec(4);
					domContainer.PrepareShipments.click();
					BrowserDriver.waitForSec(7);
				
				}
				else{
				domContainer.storeselectOption.click();
				BrowserDriver.waitForElement(domContainer.PrepareShipments, 60);
				try{
					if(domContainer.PrepareShipments.isDisplayed()){
						domContainer.PrepareShipments.click();
						BrowserDriver.waitForSec(5);
					}
				
				}catch(Exception Ex){
					System.out.println(" Prepare Shipments Option is not displayed ");
//					Assert.fail(" Prepare shipments option was not visible for the store :" + locs.get(FC));
				}
				
				}
				domContainer.OrderFilter.click();
				BrowserDriver.waitForSec(3);
				enterStoreOrder(orderNumberUsed);
				BrowserDriver.waitForSec(2);
				domContainer.PickApplybtn.click();
				BrowserDriver.waitForSec(3);
				String UnitOrder =domContainer.Units.getText();
				BrowserDriver.waitForSec(2);
				int Unitvalue =Integer.parseInt(UnitOrder);
				if(Unitvalue==0)
				{
					System.out.println("*****  No Record found for PICK/PACK in this store  *****");
					break;
		
				}
				PickSTHitem();
				PackAndShipSTH();
				ChangeStoreSTH();
				
			   }
			
		    }
	      }
	
	public static void RejectPickSTHitem(){
		domContainer.StartPickingbtn.click();
		BrowserDriver.waitForSec(4);
		domContainer.RejectItem.click();
		BrowserDriver.waitForSec(2);
		String RejectPage = domContainer.RejectRemainingTxt.getText();
		BrowserDriver.waitForSec(2);
		if(RejectPage.equalsIgnoreCase("REJECT REMAINING")){
			domContainer.RejectReasonbtn.click();
			BrowserDriver.waitForSec(4);
			domContainer.RejectReasonDamaged.click();
			BrowserDriver.waitForSec(2);
			domContainer.RejectReasonOK.click();
			BrowserDriver.waitForSec(2);
			domContainer.RejectOK.click();
			BrowserDriver.waitForSec(2);
			domContainer.PickSubmitbtn.click();
			BrowserDriver.waitForSec(4);
			domContainer.RejectHome.click();
		}
	}
	         
				public static void PickSTHitem() throws Throwable{
				BrowserDriver.waitForSec(3);
				domContainer.StartPickingbtn.click();
				BrowserDriver.waitForSec(4);
				
				
					for (itm = 0; itm < allitems.size(); itm++) {
						BrowserDriver.waitForSec(2);
						domContainer.enterBarcode.click();
						domContainer.enterBarcode.sendKeys(allitems.get(itm));
						BrowserDriver.waitForSec(2);
						domContainer.GObtn.click();
					    BrowserDriver.waitForSec(2);
         			    if(!domContainer.Invalidbarcode.isDisplayed())
					    {
					     System.out.println("Proper Barcode has been entered for Picking");	
					     
					     try{
					    	 if(domContainer.PickSubmitbtn.isDisplayed()){
					    		 break;
					    	 }
					     }catch(Throwable e){
					    	System.out.println("");  
					     }
					   }
					}  	
					    BrowserDriver.waitForSec(2);
						domContainer.PickSubmitbtn.click();
						BrowserDriver.waitForSec(4);

				}
						
	                    public static void PackAndShipSTH() throws Throwable{
	                    domContainer.PackOrderbutton.click();
	 					BrowserDriver.waitForSec(2);
						String Packscreentxt =domContainer.Packscreentitle.getText();
	 					
						BrowserDriver.waitForSec(2);
						
						if(Packscreentxt.equalsIgnoreCase("PACK"))
						{
							        domContainer.Packsbarcode.click();
									BrowserDriver.waitForSec(2);
									domContainer.Packsbarcode.clear();
								    for (itm = 0; itm < allitems.size(); itm++) {
									BrowserDriver.waitForSec(2);
									domContainer.Packsbarcode.clear();
									BrowserDriver.waitForSec(2);
									domContainer.Packsbarcode.sendKeys(allitems.get(itm));
									BrowserDriver.waitForSec(2);
									domContainer.PackGobtn.click();
									BrowserDriver.waitForSec(5);
									try{
										if(domContainer.PackErrorpage.isDisplayed())
										{
											domContainer.PackErrorpage.click();
											BrowserDriver.waitForSec(2);
										}
									}catch(Throwable e){
										System.out.println("");
										
										}
			
									if(!domContainer.PackGobtn.isDisplayed()){
										break;
									}
								 }	
									Robot robMAO4 =new Robot();
									robMAO4.keyPress(KeyEvent.VK_ESCAPE);
									robMAO4.keyRelease(KeyEvent.VK_ESCAPE);
									}
						               
						              try{
						            	  if(domContainer.ClosePackage.isDisplayed()){	
						                 for (itm = 0; itm < allitems.size(); itm++) {
						        	    domContainer.Packsaddbarcode.sendKeys(allitems.get(itm));
						        		BrowserDriver.waitForSec(2);
						        		domContainer.PackaddGobtn.click();
						        		BrowserDriver.waitForSec(3);
						        		Robot robMAO3 =new Robot();
										robMAO3.keyPress(KeyEvent.VK_ESCAPE);
										robMAO3.keyRelease(KeyEvent.VK_ESCAPE);
						        		try{
											if(domContainer.PackErrorpage.isDisplayed())
											{
											domContainer.PackErrorpage.click();
											BrowserDriver.waitForSec(2);
											domContainer.Packsbarcode.clear();
												
											}
										}catch(Throwable e){
											System.out.println("");
											}
						        		try{
						        		if(domContainer.PackSubmitPrint.isDisplayed()){
						        			break;
						        		}
						        		}catch(Throwable e){
											System.out.println("");
											}
						        		}
						        	   }
						              }catch(Throwable e){
						            	  System.out.println("");  
						              }
						               
							        	String RemainingUnits =domContainer.Remainingqty.getText();
							        	int RemainingUnitscount =Integer.parseInt(RemainingUnits);
							        	if(!(RemainingUnitscount==0)){
							        		System.out.println("All the quantities in the order could not been packed successfully");
							        		Assert.fail("All the quantities in the order could not been packed successfully");
							        	}else{
							        	PackageNum =domContainer.PackageNumber.getText();
									    System.out.println("The Package Number:"+PackageNum);
									    BrowserDriver.waitForSec(2);
							        	domContainer.shippingBox.click();
							        	BrowserDriver.waitForSec(2);
							        	domContainer.PackageType.click();
							        	BrowserDriver.waitForSec(2);
							        	domContainer.PackageOK.click();
							        	BrowserDriver.waitForSec(4);
							        	String shipParentWindow = BrowserDriver.getCurrentDriver().getWindowHandle();
							    		domContainer.PackSubmitPrint.click();
							    		Set<String> shipWindows = BrowserDriver.getCurrentDriver().getWindowHandles();
							    		BrowserDriver.waitForSec(2);
							    		Iterator<String> iter=shipWindows.iterator();
							    		while(iter.hasNext())
							    		{
							    			 String ChildWindow=iter.next();
							    			 if(!shipParentWindow.equalsIgnoreCase(ChildWindow))			
							    	            { 
							    				 BrowserDriver.getCurrentDriver().switchTo().window(ChildWindow);
							    				 BrowserDriver.waitForSec(3);
							    				 Robot robMAO1 =new Robot();
									    			robMAO1.keyPress(KeyEvent.VK_ENTER);
									    			robMAO1.keyRelease(KeyEvent.VK_ENTER);
									    			BrowserDriver.getCurrentDriver().close();
							    	            }
                                            }
									BrowserDriver.getCurrentDriver().switchTo().window(shipParentWindow);
									BrowserDriver.waitForSec(3);
							        	domContainer.PackAndPrintOK.click();
							        	BrowserDriver.waitForSec(4);
							        	domContainer.PackingFinishbtn.click();
							        	BrowserDriver.waitForSec(5);
							        }
	                    }
			       
				        
				public static void ChangeStoreSTH() throws FileNotFoundException, IOException{
				if(locs.size()>0){
				BrowserDriver.waitForSec(5);
				domContainer.PackHomebtn.click();
				BrowserDriver.waitForSec(5);
				domContainer.StoreSettingsbtn.click();
				BrowserDriver.waitForSec(7);
				domContainer.StoreSettingmenu.click();
				BrowserDriver.waitForSec(5);
				}
			}	
				
				public static void ChangeStoreSTS(){
					if(locs.size()>0){
					BrowserDriver.waitForSec(10);	
					domContainer.StoreHomebtn.click();
					BrowserDriver.waitForSec(4);
					domContainer.StoreSettingsbtn.click();
					BrowserDriver.waitForSec(15);
					domContainer.StoreSettingmenu.click();
					BrowserDriver.waitForSec(4);
					}			
				}
				public static void ChangeDiffStoreSTS(){
					if(Pklocs.size()>1){
					BrowserDriver.waitForSec(10);	
					domContainer.PickUpHomebtn.click();
					BrowserDriver.waitForSec(4);
					domContainer.StoreSettingsbtn.click();
					BrowserDriver.waitForSec(15);
					domContainer.StoreSettingmenu.click();
					BrowserDriver.waitForSec(4);
					}			
				}
				
				public static void differentStorePickup(String orderNumberUsed) throws Throwable{

					 if(Pklocs.size()>0){
						 try{
							 
						 if(domContainer.InvRcvHomeicon.isDisplayed()){
						    domContainer.RCVHome.click();
						    BrowserDriver.waitForElement(domContainer.StoreSettingsbtn, 20);
						    domContainer.StoreSettingsbtn.click();
							BrowserDriver.waitForSec(7);
							domContainer.StoreSettingmenu.click();
							BrowserDriver.waitForSec(5);
							
						 }
						 }catch(Throwable e){
							 System.out.println("");
						 }
						    
						    for (int FC = 0; FC < Pklocs.size(); FC++) { 	
							domContainer.storesearchOption.click();
							BrowserDriver.waitForSec(4);
							domContainer.storesearchOption.clear();
							BrowserDriver.waitForSec(2);
							domContainer.storesearchOption.sendKeys(Pklocs.get(FC));
				         BrowserDriver.waitForSec(2);
							String Storetitle =domContainer.settingsTitleOption.getText();
							
							if(!Storetitle.equalsIgnoreCase("SELECT STORE"))
							{   
								domContainer.storeselectOption.click();
								BrowserDriver.waitForSec(2);
								try{
									domContainer.settingsSAVEOption.click();	
								}catch(Throwable e){
									domContainer.settingsSecondSAVEOption.click();
								}
								BrowserDriver.waitForSec(2);
								domContainer.SettingsHomebtn.click();
								BrowserDriver.waitForSec(4);
								domContainer.settingsHOMEOption.click();
								BrowserDriver.waitForElement(domContainer.RcvConfirmPkupHome, 60);
								if(domContainer.RcvConfirmPkupHome.isDisplayed()){
								domContainer.RcvConfirmPkupHome.click();
								BrowserDriver.waitForSec(5);
								}else{
									Assert.fail(" Receive Confirm Option not found in the store ");
								}
       
							}
							else{
							domContainer.storeselectOption.click();
							BrowserDriver.waitForSec(12);
							BrowserDriver.waitForElement(domContainer.RcvConfirmPkupHome, 60);
							if(domContainer.RcvConfirmPkupHome.isDisplayed()){
							domContainer.RcvConfirmPkupHome.click();
							BrowserDriver.waitForSec(5);
							}else{
								Assert.fail(" Receive Confirm Option not found in the store ");
							}
						  }
				            confirmPickupDiffstore(orderNumberUsed);
				            break;
						    }
					 }	
				}

 
		

				public static ArrayList<String> getPackagedata() {
					packagedata = new ArrayList<String>();	
					String [] iniPackage = PackageNum.split("#", 2);
					String FinalPackage = iniPackage[1].replace(" ", "");
					packagedata.add(FinalPackage);
					
					return packagedata;
						 } 
				
				
@SuppressWarnings("static-access")
public static void confirmPickupDiffstore(String orderNumberUsed) throws Throwable{
	domContainer.PickupSearch.click();
	 BrowserDriver.waitForSec(2);
	 domContainer.PickupSearch.sendKeys(orderNumberUsed);
	 BrowserDriver.waitForSec(3);
	 domContainer.PickupGo.click();
	 BrowserDriver.waitForSec(3);
	 try{
	 int Pickupcount =domContainer.PickupSts.size();
	 if(Pickupcount==0){
		 System.out.print("No Orders Present to be PICKED");
	 }
	 else{
	 for(int PK=0;PK<Pickupcount; PK++){
	 
	 String PickupText=domContainer.PickupSts.get(PK).getText();
	 BrowserDriver.waitForSec(3);
	 if(PickupText.equalsIgnoreCase("Picked"))
	 {
	  domContainer.PickupselectOrder.click();
	  BrowserDriver.waitForSec(5);
	 domContainer.ConfirmPkup.click();
	 BrowserDriver.waitForSec(5);
	 try{
		Actions builder = new Actions(BrowserDriver.getCurrentDriver());
		Action drawAction = builder.moveToElement(DomContainer.PickupSign, 300, 100).clickAndHold()
				.moveByOffset(330, 130).moveByOffset(340, 140).release().build();
		drawAction.perform();
		domContainer.PickupSignDone.click();
		BrowserDriver.waitForSec(5);
	 }catch(Throwable e){
		 System.out.println(" Customer Signature System not enabled for this store ");
		 Reporter.addStepLog(" Customer Signature System not enabled for this store ");
	 }
		domContainer.CnfmPickup.click();
		domContainer.PickupSearch.sendKeys(orderNumberUsed);
		 BrowserDriver.waitForSec(3);
		 domContainer.PickupGo.click();
	     BrowserDriver.waitForSec(5);
	    }
	  }
	 }
	} catch(Throwable e){
		  System.out.println("No More orderlines left to be picked up");
	}
 }	
	
				
public static void sameStorePickup(String orderNumberUsed) throws Throwable{

	 if(locs.size()>0){
		    for (int FC = 0; FC < locs.size(); FC++) {
		    	try {
		    		
		    		if(domContainer.StoreHometitle.isDisplayed()) {
						BrowserDriver.waitForSec(3);
						String StoreHometext = domContainer.StoreHometitle.getText();
						if(StoreHometext.contains(locs.get(FC))) {
							BrowserDriver.waitForElement(domContainer.PreparePickups, 60);
							if(domContainer.PreparePickups.isDisplayed()){
							domContainer.PreparePickups.click();
							BrowserDriver.waitForSec(5);
							break;
						}
					}
		    	}
		    }catch(Exception e) {
		    	System.out.println("");
		    }
		    	
		    
		    try{
		    
		    	if(domContainer.StoreHomebutton.isEnabled()){
		    		domContainer.StoreHomebutton.click();
		    		BrowserDriver.waitForElement(domContainer.StoreHomesettingbutton, 60);
		    		if(domContainer.StoreHomesettingbutton.isDisplayed()){
						domContainer.StoreHomesettingbutton.click();
						BrowserDriver.waitForSec(2);
						
						BrowserDriver.waitForElement(domContainer.StoreHomeStoreselbutton, 20);
			    		if(domContainer.StoreHomeStoreselbutton.isDisplayed()){
							domContainer.StoreHomeStoreselbutton.click();
							BrowserDriver.waitForSec(2);
			    		}
		    		}
		    		
		    	}
			domContainer.storesearchOption.click();
		    }catch(Throwable e){
		    	domContainer.storesearchOptionalt.click();
		    }
			BrowserDriver.waitForSec(4);
			domContainer.storesearchOption.clear();
			BrowserDriver.waitForSec(2);
			domContainer.storesearchOption.sendKeys(locs.get(FC));
         BrowserDriver.waitForSec(2);
			String Storetitle =domContainer.settingsTitleOption.getText();
			
			if(!Storetitle.equalsIgnoreCase("SELECT STORE"))
			{   
				domContainer.storeselectOption.click();
				BrowserDriver.waitForSec(2);
				domContainer.settingsSAVEOption.click();
				BrowserDriver.waitForSec(2);
				domContainer.SettingsHomebtn.click();
				BrowserDriver.waitForSec(2);
				domContainer.settingsHOMEOption.click();
				BrowserDriver.waitForSec(4);
				domContainer.PreparePickups.click();
				BrowserDriver.waitForSec(4);
				break;

				
			}else{
			domContainer.storeselectOption.click();
			BrowserDriver.waitForElement(domContainer.PreparePickups, 60);
			if(domContainer.PreparePickups.isDisplayed()){
			domContainer.PreparePickups.click();
			BrowserDriver.waitForSec(5);
			break;
			}else{
				System.out.println(" Prepare Pickup menu is not displayed for the store -" + locs.get(FC));
				Assert.fail(" Prepare Pickup menu is not displayed for the store -" + locs.get(FC));
			}
			}
		   }
			domContainer.OrderFilter.click();
			BrowserDriver.waitForSec(2);
			enterStoreOrder(orderNumberUsed);
			BrowserDriver.waitForSec(2);
			domContainer.PickApplybtn.click();
			BrowserDriver.waitForSec(2);
			String UnitOrder =domContainer.Units.getText();
			BrowserDriver.waitForSec(2);
			int Unitvalue =Integer.parseInt(UnitOrder);
			if(Unitvalue==0)
			{
				System.out.println("*****  No Record found for PICK/PACK in this store  *****");
			}
		    
	 
			PickSTHitem();
			configPutty_MAOsameStore_Load();
		    configPutty_MAOsameStore_RP(orderNumberUsed);
			confirmPickup(orderNumberUsed);
		
		    }
	 }	


     public static void confirmPickup(String orderNumberUsed) throws FileNotFoundException, IOException{
		 domContainer.HomePostPickingbtn.click();
		 BrowserDriver.waitForSec(7);
    	 domContainer.ConfirmPickup.click();
    	 BrowserDriver.waitForSec(5);
    	 domContainer.PickupSearch.click();
    	 BrowserDriver.waitForSec(2);
    	 domContainer.PickupSearch.sendKeys(orderNumberUsed);
    	 BrowserDriver.waitForSec(2);
    	 domContainer.PickupGo.click();
    	 BrowserDriver.waitForSec(3);
    	 try{
    	 int Pickupcount =domContainer.PickupSts.size();
    	 if(!(Pickupcount==0))
    	 {
    	 for(int PK=0;PK<Pickupcount; PK++){
    	 String PickupText=domContainer.PickupSts.get(PK).getText();
    	 BrowserDriver.waitForSec(4);
    	
    	 if(PickupText.equalsIgnoreCase("Picked"))
    	 {
    		 domContainer.PickupselectOrder.click();
    		 BrowserDriver.waitForSec(2);
    	     domContainer.ConfirmPkup.click();
    	 
    	 try{
			Actions builder = new Actions(BrowserDriver.getCurrentDriver());
			Action drawAction = builder.moveToElement(DomContainer.PickupSign, 300, 100).clickAndHold()
					.moveByOffset(330, 130).moveByOffset(340, 140).release().build();
			drawAction.perform();
			DomContainer.PickupSignDone.click();
    	 }catch(Throwable e){
    		 System.out.println(" Customer signature system not enabled in this store ");
    		 Reporter.addStepLog(" Customer signature system not enabled in this store ");
    	 }
			BrowserDriver.waitForSec(5);
			domContainer.CnfmPickup.click();
			BrowserDriver.waitForSec(5);
			domContainer.PickupSearch.sendKeys(orderNumberUsed);
			 BrowserDriver.waitForSec(3);
			 domContainer.PickupGo.click();
			 BrowserDriver.waitForSec(3);
    	 }
       }
    }
   }catch(Throwable e){
	   System.out.println(" No more Orders to be picked up ");
	   Reporter.addStepLog(" No more Orders to be picked up ");
   }
}
     public static void cancelSTSOrder(String orderNumberUsed){
    	 if(locs.size()>0){
 		    for (int FC = 0; FC < locs.size(); FC++) { 
 		    try{	
 			domContainer.storesearchOption.click();
 		    }catch(Throwable e){
 		    	domContainer.storesearchOptionalt.click();
 		    }
 			BrowserDriver.waitForSec(4);
 			domContainer.storesearchOption.clear();
 			BrowserDriver.waitForSec(2);
 			domContainer.storesearchOption.sendKeys(locs.get(FC));
          BrowserDriver.waitForSec(2);
 			String Storetitle =domContainer.settingsTitleOption.getText();
 			
 			if(!Storetitle.equalsIgnoreCase("SELECT STORE"))
 			{   
 				domContainer.storeselectOption.click();
 				BrowserDriver.waitForSec(2);
 				domContainer.settingsSAVEOption.click();
 				BrowserDriver.waitForSec(2);
 				domContainer.SettingsHomebtn.click();
 				BrowserDriver.waitForSec(2);
 				domContainer.settingsHOMEOption.click();
 				BrowserDriver.waitForSec(4);
 				domContainer.PreparePickups.click();
 				BrowserDriver.waitForSec(4);

 				try{
 				if(domContainer.ErrorpageRetry.isDisplayed()){
 				BrowserDriver.waitForSec(2);
 				domContainer.ErrorpageRetry.click();
 				BrowserDriver.waitForSec(2);
 				domContainer.ErrorCancelbtn.click();
 				BrowserDriver.waitForSec(2);
 				domContainer.PreparePickups.click();
 				BrowserDriver.waitForSec(2);
 				}
 			}
 				catch (Throwable e){
                 System.out.println(" **** No Exception Found while Loading Configurations ****");
 				
 				}
 			}
 			else{
 			domContainer.storeselectOption.click();
 			BrowserDriver.waitForSec(12);
 			domContainer.PreparePickups.click();
 			BrowserDriver.waitForSec(5);
 			}
 			domContainer.OrderFilter.click();
 			BrowserDriver.waitForSec(2);
 			enterStoreOrder(orderNumberUsed);
 			BrowserDriver.waitForSec(2);
 			domContainer.PickApplybtn.click();
 			BrowserDriver.waitForSec(2);
 			String UnitOrder =domContainer.Units.getText();
 			BrowserDriver.waitForSec(2);
 			int Unitvalue =Integer.parseInt(UnitOrder);
 			if(Unitvalue==0)
 			{
 				System.out.println("*****  No Record found to Cancel in this store  *****");
 				break;
 	
 			}
 		    
 	 
 			RejectPickSTHitem();
 			ChangeStoreSTS();
 		    }
    	 }
     }
     
     
     public static void cancelSTHOrder(String orderNumberUsed){
    	 
    	 if(locs.size()>0){
			    for (int FC = 0; FC < locs.size(); FC++) { 	
				domContainer.storesearchOption.click();
				BrowserDriver.waitForSec(4);
				domContainer.storesearchOption.clear();
				BrowserDriver.waitForSec(2);
				domContainer.storesearchOption.sendKeys(locs.get(FC));
	            BrowserDriver.waitForSec(2);
				String Storetitle =domContainer.settingsTitleOption.getText();
				
				if(!Storetitle.equalsIgnoreCase("SELECT STORE"))
				{   
					domContainer.storeselectOption.click();
					BrowserDriver.waitForSec(2);
					domContainer.settingsSAVEOption.click();
					BrowserDriver.waitForSec(2);
					domContainer.SettingsHomebtn.click();
					BrowserDriver.waitForSec(2);
					domContainer.settingsHOMEOption.click();
					BrowserDriver.waitForSec(4);
					domContainer.PrepareShipments.click();
					BrowserDriver.waitForSec(4);
				
					
					
				}
				else{
				domContainer.storeselectOption.click();
				BrowserDriver.waitForSec(12);
				domContainer.PrepareShipments.click();
				BrowserDriver.waitForSec(5);
				}
				domContainer.OrderFilter.click();
				BrowserDriver.waitForSec(2);
				enterStoreOrder(orderNumberUsed);
				BrowserDriver.waitForSec(2);
				domContainer.PickApplybtn.click();
				BrowserDriver.waitForSec(2);
				String UnitOrder =domContainer.Units.getText();
				BrowserDriver.waitForSec(2);
				int Unitvalue =Integer.parseInt(UnitOrder);
				if(Unitvalue==0)
				{
					System.out.println("*****  No Record found to Cancel in this store  *****");
					break;
		
				}
				RejectPickSTHitem();
				ChangeStoreSTS();
			  }
    	 }
     }	
	public static void verifyOrderStatus() throws Throwable {
	
		BrowserDriver.waitForSec(3);
		WebElement statusElement = domContainer.orderStatus.get(0);
		String statusTxt = statusElement.getText();
		BrowserDriver.waitForSec(2);
		Assert.assertTrue((statusTxt.equalsIgnoreCase("DO Created"))||(statusTxt.equalsIgnoreCase("Partially Completed")));
/*		if(statusTxt.equalsIgnoreCase("DO Created"))
		{
			doubleClickOnOrder();
			verifyOrderDetailsPageShouldDisplay();
		}*/
	}
	
	public static void verifyFulfillOrderStatus(){
	String	baseURI = "https://omni-jcrws.omni.manh.com/fulfillment/api/batch/jobSchedule/trigger";
	String body ="{\"JobScheduleId\":\"trackAndShipPackagesJob1\"}";
	if(HttpJcrewClient.isPostStatusIsOk(baseURI,body)){
		System.out.println("Shipping Completed");
	}
}
	
	public static void verifyFailedAllocationOrderStatus() throws Throwable {
			BrowserDriver.waitForSec(3);
			WebElement statusElement = domContainer.orderStatus.get(0);
			String statusTxt = statusElement.getText();
			BrowserDriver.waitForSec(3);
			Assert.assertTrue(statusTxt.equalsIgnoreCase("Allocation Failed")|| statusTxt.equalsIgnoreCase("Partially Allocated")||statusTxt.equalsIgnoreCase("DO Partially Created"));
		}
	
	public static void validateAllocatedOrderStatus() throws Throwable {
		BrowserDriver.waitForSec(3);
		WebElement statusElement = domContainer.orderStatus.get(0);
		String statusTxt = statusElement.getText();
		BrowserDriver.waitForSec(3);
		Assert.assertTrue(statusTxt.equalsIgnoreCase("Allocated")|| statusTxt.equalsIgnoreCase("DO Created"));
	}

	public static void allocateunallocItemsDetails() throws Throwable { 
		BrowserDriver.waitForSec(4);
		int Failedcount = 0;
	    int RowCount=domContainer.OrderDetailsRow.size();
	    
	    
		System.out.println("**** Number of Rows found in Order Details:"+ RowCount);
		
		
		
		for(int Row = 0; Row< RowCount; Row++)
		{
			String allocfailedstatusTxt=domContainer.Linestatus.get(Row).getText();
			BrowserDriver.waitForSec(4);
			
			if((allocfailedstatusTxt.equalsIgnoreCase("Allocation Failed")))
					{
				domContainer.Linestatus.get(Row).click();
				BrowserDriver.waitForSec(2);
				String Itemtxt = domContainer.LineItem.get(Row).getText();
				BrowserDriver.waitForSec(2);
				List<String> ItemList = new ArrayList<String>();
				ItemList =Arrays.asList(Itemtxt);
				
				for (String Itemdata:ItemList )
				 {
				
				System.out.println("*** Item numbers failed Allocation ***" + Itemdata);
				 }
				
				selectItemAllocationFailedReason(); // Checks whether the Facilities have inventory or NOT
				
				BrowserDriver.waitForSec(2);
				
				ValidateSupplyBalanceDetails(Itemtxt); // Determines the Supply type, whether Store or LDC item
				BrowserDriver.waitForSec(2);
		//		 }
				Failedcount ++;
				 
					}
			else{
				System.out.println("**** No records with status as Allocation Failed is present ****");
	}
		}
		System.out.println("****Number of Records with Allocation Failed status:" +Failedcount);
		BrowserDriver.waitForSec(2);
		selectMenu();
		BrowserDriver.waitForSec(5);
		clickOnApply();
		BrowserDriver.waitForSec(2);
		validateAllocatedOrderStatus();
		BrowserDriver.waitForSec(2);
		System.out.println("**** Order has been allocated successfully ****");
		domContainer.logout.click();
		domContainer.logoutOk.click();
 }
		
	
   public static void selectItemAllocationFailedReason(){
	   
	   int RowCountNoInv=domContainer.NoInventory.size();
	   
//	   while(  domContainer.NextFC.isEnabled()){ //closed as of now
	   
	     for( int FacilityRec=0; FacilityRec<= RowCountNoInv-1; FacilityRec++){
	    	 
	    	 String RejectedFC = domContainer.NoInventoryFC.get(FacilityRec).getText();
	    	
	    	 
	    	 List<String> FCList = new ArrayList<String>();
			 FCList =Arrays.asList(RejectedFC);
			 
			 for (String NoInv:FCList )
			 {
				 BrowserDriver.waitForSec(1);
	    	    System.out.println("*** FC with No Inventory :" + NoInv);
				
			 }
				
	//     }
	//			domContainer.NextFC.click();
	//			BrowserDriver.waitForSec(4);
			   }
			
	 }
   public static void ValidateSupplyBalanceDetails(String Itemtxt) throws Throwable{
	   
	   GetSupplyBalanceType(Itemtxt);
	   BrowserDriver.waitForSec(2);
	   
	   String ItemInventoryTypeTxt = domContainer.SupplyBalanceInv.getText();
	   
	   if(ItemInventoryTypeTxt.isEmpty()){
	   
		  DatabaseReader.LDCTrackFlags(Itemtxt); 
		    BrowserDriver.waitForSec(2);
		    domContainer.menu.click();
	 	    domContainer.orderLifeCycle.click();
	 	    domContainer.AddInv.click();
	 	    BrowserDriver.waitForSec(2);
	 	    domContainer.FacilityTxtBox.sendKeys("LDC");
	 	    domContainer.FacilityAddbtn.click();
	 	    BrowserDriver.waitForSec(5);
	 	    domContainer.ItemField.sendKeys(Itemtxt);
	 	    domContainer.quantities.sendKeys("100");
	 	    domContainer.Inventorytypefield.click();
	 	    domContainer.Inventorytypeval.click();
	 	    domContainer.AddAnotherbtn.click();
	 	    BrowserDriver.waitForSec(2);
	 	    
	   }
	  
	   else{
		   
	     if(ItemInventoryTypeTxt.equalsIgnoreCase("Retail")||ItemInventoryTypeTxt.equalsIgnoreCase("Madewell")||ItemInventoryTypeTxt.equalsIgnoreCase("Factory")) {
		   
		   System.out.println("Item should be allocated for Retail Stores");
	       DatabaseReader.StoreTrackFlags(Itemtxt);
	       
	   }   
		 
	   else{
		   System.out.println("Item should be allocated for LDC stores");
		   BrowserDriver.waitForSec(2);
		   DatabaseReader.LDCTrackFlags(Itemtxt);
		   BrowserDriver.waitForSec(2);
		     	
                domContainer.menu.click();
		 	    domContainer.orderLifeCycle.click();
		 	    domContainer.AddInv.click();
		 	    BrowserDriver.waitForSec(2);
		 	    domContainer.FacilityTxtBox.sendKeys("LDC");
		 	    domContainer.FacilityAddbtn.click();
		 	    BrowserDriver.waitForSec(5);
		 	    domContainer.ItemField.sendKeys(Itemtxt);
		 	    domContainer.quantities.sendKeys("100");
		 	    domContainer.Inventorytypefield.click();
		 	    domContainer.Inventorytypeval.click();
		 	    domContainer.AddAnotherbtn.click();
		 	    BrowserDriver.waitForSec(2);
		 	    
	   }
	   
	}	 	    selectMenu();
		 	    BrowserDriver.waitForSec(5);
		 	    domContainer.SelectorderTypeFilter.click();
		 	    domContainer.SelectorderType.click();
		 	    domContainer.OKbutton.click();
		 	    BrowserDriver.waitForSec(1);
		 	    clickOnApply();
		 	    BrowserDriver.waitForSec(2);
		 	    verifyOrderInSearchResults();
		 	    BrowserDriver.waitForSec(2);
		 	    ClickOnAllocationFailedOrder();
		 	    BrowserDriver.waitForSec(5); 
		 	    verifyOrderDetailsPageShouldDisplay();
		 	    BrowserDriver.waitForSec(2);
		 	    domContainer.Moreoption.click();
		 	    BrowserDriver.waitForSec(2);
		 	    domContainer.AdditionalDetails.click();
		 	    BrowserDriver.waitForSec(2);
		 	    domContainer.lineAdditionalDetails.click();
		 	    BrowserDriver.waitForSec(2);
		 	    
		 	   int valCount=domContainer.AdditionalDetailsRow.size();
		 	   
			System.out.println("**** Number of Rows found in Additional Details:"+ valCount);
			BrowserDriver.waitForSec(2);
				
				
				for(int val = 0; val<valCount; val++)
				{
		//			String LUnallocatedItemTxt=domContainer.AdditionalItemLinestatus.get(val).getText();
					String LAllocationstatus =domContainer.AllocateItemLinestatus.get(val).getText();
					    
		//			if((LUnallocatedItemTxt.equalsIgnoreCase(Itemtxt)))
						//	{
						if((LAllocationstatus.equalsIgnoreCase("Allocation Failed")))
						{
							
		 	    domContainer.checkbox.get(val).click();
		 	    BrowserDriver.waitForSec(2);
		 	    domContainer.Sourcebtn.click();
		 	    BrowserDriver.waitForSec(2);
		 	    Robot robonext = new Robot();
		 	    robonext.keyPress(KeyEvent.VK_ENTER);
		 	    robonext.keyRelease(KeyEvent.VK_ENTER);
		 	    BrowserDriver.waitForSec(4);
		 	    domContainer.checkbox.get(val).click();
		 	    BrowserDriver.waitForSec(4);
		 	    domContainer.Allocatebtn.click();
		 	    BrowserDriver.waitForSec(4);
		 	    domContainer.checkbox.get(val).click();
		 	    BrowserDriver.waitForSec(4);
		 	    domContainer.Allocatebtn.click();
		 	    BrowserDriver.waitForSec(4);

//              robonext.keyPress(KeyEvent.VK_ENTER);
//		 	    robonext.keyRelease(KeyEvent.VK_ENTER);
		 	    
		 	    
						}
//	                }
				}
				System.out.println("**** Order Line/Lines Allocated successfully ****");
				BrowserDriver.waitForSec(2);
		 	    Select Trace = new Select(domContainer.Moreoption);
		 	    Trace.selectByVisibleText("Allocation Trace");
		 	    BrowserDriver.waitForSec(2);
		 	    
			  }
		   
	    
     		
	   		
   			 
 
   private static int parseint(String allocStores) {
	
	return 0;
}

public static void GetSupplyBalanceType(String Itemtxt){
	   
	   BrowserDriver.waitForSec(2);
	   domContainer.menu.click();
	   domContainer.orderLifeCycle.click();
	   domContainer.SupplyBalance.click();
	   BrowserDriver.waitForSec(2);
	   domContainer.AddSupplyBalance.click();
	   BrowserDriver.waitForSec(2);
	   domContainer.ItemSupplyBalance.sendKeys(Itemtxt);
	   domContainer.InventoryType.click();
	   domContainer.InventoryTypeAll.click();
	   domContainer.SupplyType.click();
	   domContainer.SupplyTypeAll.click();
	   BrowserDriver.waitForSec(1);
	   domContainer.SupplyBalancebtn.click();  
   }
	public static void ClickOnAllocationFailedOrder() throws Throwable {
	
		BrowserDriver.waitForSec(5);
		WebElement status = domContainer.orderStatus.get(0);
		String statusTxt = status.getText();
		if (statusTxt.equalsIgnoreCase("Allocation Failed")) {
			Actions action = new Actions(BrowserDriver.getCurrentDriver());
			action.moveToElement(domContainer.orderStatus.get(0)).doubleClick().build().perform();
		} else {
			Actions action = new Actions(BrowserDriver.getCurrentDriver());
			action.moveToElement(domContainer.orderStatus.get(0)).doubleClick().build().perform();
		}
		
	}
	
	public static void doubleClickOnOrder() throws Throwable {
		//	BrowserDriver.waitForPageToBestable();
			BrowserDriver.waitForSec(5);
			WebElement status = domContainer.orderStatus.get(0);
			String statusTxt = status.getText();
			if (statusTxt.equalsIgnoreCase("DO Created")) {
				Actions action = new Actions(BrowserDriver.getCurrentDriver());
				action.moveToElement(domContainer.orderStatus.get(0)).doubleClick().build().perform();
			} else {
				Actions action = new Actions(BrowserDriver.getCurrentDriver());
				action.moveToElement(domContainer.orderStatus.get(0)).doubleClick().build().perform();
			}
	}
	@SuppressWarnings("unused")
	public static void doubleClickOnDoOrder() throws Throwable {
		Thread.sleep(2000);
	//	BrowserDriver.waitForPageToBestable();
	//	BrowserDriver.waitForSec(20);
		WebElement status = domContainer.doOderStatus;
		String statusTxt = status.getText();
		// if (statusTxt.equalsIgnoreCase("Allocated")) {
		Actions action = new Actions(BrowserDriver.getCurrentDriver());
		action.moveToElement(status).doubleClick().build().perform();
	}

	public static void selectOption(String optionValue) throws Throwable {
	//	BrowserDriver.waitForPageToBestable();
		BrowserDriver.waitForSec(2);
	//	BrowserDriver.waitForElementToBeClickable(domContainer.selectOptions, 30);
		Select select = new Select(domContainer.selectOptions);
		select.selectByValue(optionValue);
		
	}
	
	public static void cancelOrder(String orderNumberUsed){
		
		if(Deliverymethodtxt.equalsIgnoreCase("ShipToStore")){
			if(DestAction.equalsIgnoreCase("Merge")){
				cancelSTHOrder(orderNumberUsed);
				
			 }else{
			cancelSTSOrder(orderNumberUsed);
			Reporter.addStepLog("The order has been cancelled successfully");
			 }
		}
		
		else if(Deliverymethodtxt.equalsIgnoreCase("ShipToAddress")){
			
				cancelSTHOrder(orderNumberUsed);
				Reporter.addStepLog("The order has been cancelled successfully");
			}
	else{
		System.out.println(" **** No Order Lines Present to be Cancelled ****");
	}
}
	
	public static void verifyPickupStore(){
		
		 OrderLines =domContainer.Orderdetailsheader.size();
		
		System.out.println("**** Number of order Lines present :"+OrderLines);
		
		for(int Rcount=0;Rcount<OrderLines;Rcount++)
		{
			 Deliverymethodtxt =domContainer.DeliveryMethodtype.get(Rcount).getText();
			 
			 DestinationActiontxt =domContainer.DestActiontype.get(Rcount).getText();
			
			if((Deliverymethodtxt.equalsIgnoreCase("ShipToStore"))&(DestinationActiontxt.equalsIgnoreCase("Pickup")))
			{
				String shipfromloc =domContainer.Shipfromtype.get(Rcount).getText();
				
				if(!shipfromloc.equalsIgnoreCase("LDC"))
				{
			    getItemPickup();
				BrowserDriver.waitForSec(2);
				getPckuplocation();
	
		  } else{
			  System.out.println("One Order Line To Be Fulfilled from DC");
		  }
	     }
		}	
	    System.out.println("The item/items present in the order :"+Pckupitems +"will be Picked up from FC:"+Pklocs);
			 
		domContainer.Closebtn.click();
		
		}
	
	public static boolean verifyOrderFulfillment(String orderNumberUsed) throws Throwable{
		
		boolean ordersts =true;
	
		OrderLines =domContainer.Orderdetailsheader.size();
		
		for(int Rcount=0;Rcount<OrderLines;Rcount++){
		
		Deliverymethodtxt =domContainer.DeliveryMethodtype.get(Rcount).getText();
		}
			
		if(Deliverymethodtxt.equalsIgnoreCase("ShipToAddress")){
			
			Reporter.addStepLog("The order has to be fulfilled by Ship To Home Process");
			System.out.println("The order has to be fulfilled by Ship To Home Process");
			
			boolean LDCitemspresent =verifydeliverymethodSTH(orderNumberUsed);
			if(LDCitemspresent==false) {
			
			try{
			BrowserDriver.loadPage(e2ePropertyReader.getProperty("Storeurl"));
		/*	Robot windowdimrel = new Robot();
		 	windowdimrel.keyPress(KeyEvent.VK_F11);
	 		windowdimrel.keyRelease(KeyEvent.VK_F11); */
			BrowserDriver.waitForElementToVisible(domContainer.StoreContainer, 20);

	 		} catch(Throwable e){
				
				BrowserDriver.waitForElementToVisible(domContainer.StoreHometitle, 10);
				if(domContainer.StoreHometitle.isDisplayed()) {
					domContainer.StoreHomebutton.click();
					BrowserDriver.waitForSec(3);
					BrowserDriver.waitForElementToVisible(domContainer.StoreHomesettingbutton, 40);
					domContainer.StoreHomesettingbutton.click();
					BrowserDriver.waitForSec(3);
					BrowserDriver.waitForElementToVisible(domContainer.StoreHomeStoreselbutton, 40);
					domContainer.StoreHomeStoreselbutton.click();
					BrowserDriver.waitForSec(5);
				}
			}
	    	try {
	    	LoginToStoreToPack(orderNumberUsed);
	    	}catch(Throwable e) {
	   		 System.out.println("Incomplete Fulfillment " + e);
			 Reporter.addStepLog("Incomplete Fulfillment" + e);
			 BrowserDriver.waitForSec(5);
			 Incompletestatus(orderNumberUsed);
		  }
		 }else {
			 ordersts=false;
		 }
		}else{ 
			if((Deliverymethodtxt.equalsIgnoreCase("ShipToStore")) || (Deliverymethodtxt.equalsIgnoreCase("PickUpAtStore"))){
				
				OrderLines =domContainer.Orderdetailsheader.size();
				
				DestAct = new ArrayList<String>();
				ShipLoc = new ArrayList<String>();
				
				for(int Rcount=0;Rcount<OrderLines;Rcount++) 
				{
					
					DestAction = domContainer.DestActiontype.get(Rcount).getText();
					DestAct.add(DestAction);

					 shipfromloc =domContainer.Shipfromtype.get(Rcount).getText();
					 ShipLoc.add(shipfromloc);
				    }
				
					if(!ShipLoc.contains("LDC"))
					{
						if(!(DestAct.contains("Pickup")))
							
						{
							System.out.println("Order Line is of type - Different Store");
							System.out.println("The order has to be fulfilled by Ship To Store Different store Process");
							Reporter.addStepLog("The order has to be fulfilled by Ship To Store Different store Process");
							verifydeliverymethodSTS();
							
							try{
								BrowserDriver.loadPage(e2ePropertyReader.getProperty("Storeurl"));
							/*	Robot windowdimrel = new Robot();
							 	windowdimrel.keyPress(KeyEvent.VK_F11);
						 		windowdimrel.keyRelease(KeyEvent.VK_F11); */
						 		BrowserDriver.waitForElementToVisible(domContainer.StoreContainer, 20);
								}catch(Throwable e){
									
									BrowserDriver.waitForElementToVisible(domContainer.StoreHometitle, 10);
									if(domContainer.StoreHometitle.isDisplayed()) {
										domContainer.StoreHomebutton.click();
										BrowserDriver.waitForSec(5);
										BrowserDriver.waitForElementToVisible(domContainer.StoreHomesettingbutton, 40);
										domContainer.StoreHomesettingbutton.click();
										BrowserDriver.waitForElementToVisible(domContainer.StoreHomeStoreselbutton, 40);
										domContainer.StoreHomeStoreselbutton.click();
										BrowserDriver.waitForSec(5);
								    }
								}
							try {
							LoginToStoreToPack(orderNumberUsed);
							
							// **** Time set for the shipment scheduler to Change the status of the order ****//
							BrowserDriver.waitForSec(180);
							
							}catch(Throwable e) {
								 System.out.println("Incomplete Fulfillment " + e);
								 Reporter.addStepLog("Incomplete Fulfillment" + e);
								 BrowserDriver.waitForSec(5);
								 Incompletestatus(orderNumberUsed);
							  }
							
							// ********************************************************* //
							
							System.out.println(" Putty Jobs followed by Database Actions are In Progress ... ");
							configPutty_MAOsameStore_Load();
							boolean deliverysts =configPutty_MAOdiffStore_BL(orderNumberUsed);
							if(deliverysts==true) {
							configPutty_MAOdiffStore_RP(orderNumberUsed);
							BrowserDriver.waitForSec(2);
							
							try{
						    	BrowserDriver.loadPage(e2ePropertyReader.getProperty("MAOurl"));

						    	BrowserDriver.waitForElementToVisible(domContainer.MenuOption, 200); 

							
						}catch(Throwable e){
							BrowserDriver.loadPage(e2ePropertyReader.getProperty("MAOurl"));
							BrowserDriver.waitForElementToVisible(domContainer.MenuOption, 200); 
						}
							
							OrdersMenu();
							DomView.enterOrderNumber(orderNumberUsed);
							Apply();
							verifyMAOOrderInSearchResultsasPicked();
							ViewOrderDetails();
							try {
							verifyPickupStore();
							}catch(Throwable e) {
								 System.out.println("Incomplete Fulfillment " + e);
								 Reporter.addStepLog("Incomplete Fulfillment" + e);
								 BrowserDriver.waitForSec(5);
								 Incompletestatus(orderNumberUsed);
							  }
							
							try{
								BrowserDriver.loadPage(e2ePropertyReader.getProperty("Storeurl"));
								BrowserDriver.waitForElementToVisible(domContainer.RcvConfirmPkupHome, 20); 
								
								}catch(Throwable e){
									
									BrowserDriver.waitForElementToVisible(domContainer.RcvConfirmPkupHome, 10); 
								}
							try {
							differentStorePickup(orderNumberUsed);
							}catch(Throwable e) {
								 System.out.println("Incomplete Fulfillment " + e);
								 Reporter.addStepLog("Incomplete Fulfillment" + e);
								 BrowserDriver.waitForSec(5);
								 Incompletestatus(orderNumberUsed);
							  }
							
							}else {
								
								System.out.println("Incomplete Fulfillment ");
								 Reporter.addStepLog("Incomplete Fulfillment");
								 BrowserDriver.waitForSec(2);
								 Incompletestatus(orderNumberUsed);
								
							}
					}
							
						else if(!(DestAct.contains("Merge"))){
							System.out.println("Order Line is of type - Same Store");	
							Reporter.addStepLog("The order has to be fulfilled by Ship To Store Same store Process");
							
							verifydeliverymethodSTS();
							
							try{
							BrowserDriver.loadPage(e2ePropertyReader.getProperty("Storeurl"));
						/*	Robot windowdimrel = new Robot();
						 	windowdimrel.keyPress(KeyEvent.VK_F11);
					 		windowdimrel.keyRelease(KeyEvent.VK_F11); */
					 		BrowserDriver.waitForElementToVisible(domContainer.StoreContainer, 20); 
							}catch(Throwable e){
								BrowserDriver.waitForElementToVisible(domContainer.StoreHometitle, 20); 	
							}
					    	try {
					    	sameStorePickup(orderNumberUsed);
					    	}catch(Throwable e) {
					   		 System.out.println("Incomplete Fulfillment " + e);
							 Reporter.addStepLog("Incomplete Fulfillment" + e);
							 BrowserDriver.waitForSec(5);
							 Incompletestatus(orderNumberUsed);
						  }
						}else{
							System.out.println(" The Order -" + orderNumberUsed +" is a mix of Same and Different store order lines making it out of scope");
							Reporter.addStepLog(" The Order -" + orderNumberUsed +" is a mix of Same and Different store order lines making it out of scope");
							ordersts=false;
							try {
			    				domContainer.OrderLineclear.click();
								BrowserDriver.waitForSec(3);
			    				}catch(Exception e) {
			    					System.out.println("");
			    				}
						}
				 }else{
					 System.out.println(" The Order -" + orderNumberUsed +" contains LDC order lines making it out of scope");
					 Reporter.addStepLog(" The Order -" + orderNumberUsed +" contains LDC order lines making it out of scope");
					 ordersts=false;
					 try {
		    				domContainer.OrderLineclear.click();
							BrowserDriver.waitForSec(3);
		    				}catch(Exception e) {
		    					System.out.println("");
		    				}
				 }
		 }
	  }
		return ordersts;
	}
	
	public static void Incompletestatus(String orderNumberUsed) throws Throwable, IOException {
		
		String Filename ="e2eReport.xlsx";
		String setcolumn ="ExecutionStatusMAO";
		String setdata ="Incomplete Fulfillment";
		int orderNumbervalue=3;
		
		ExcelUtils testDataReader;
    	testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + Filename, "e2e", "");
    	
    	int fRow = testDataReader.getSearchTextFirstRowNum();
    	int lRow = testDataReader.getSearchTextLastRowNum();
    	
    	for(int i=fRow;i<=lRow;i++) {
    		
    		Object Orderdata = "";
           	Cell dataCellrecord = testDataReader.getRowFromExcel(i).getCell(orderNumbervalue);
            DataFormatter formatter = new DataFormatter();
            Orderdata = formatter.formatCellValue(dataCellrecord);
  
           	String valueofOrder = String.valueOf(Orderdata);
           	if(valueofOrder.equalsIgnoreCase(orderNumberUsed)) {
           		testDataReader.setCellValueInExcel(i, setcolumn, setdata);
           		testDataReader.writeAndSaveExcel();
           		break;
           	}
           	
    	}
	}
	
	public static boolean verifydeliverymethodSTH(String orderNumberUsed){
		
	 boolean LDCitems =false;
	 OrderLines =domContainer.Orderdetailsheader.size();
	
	System.out.println("**** Number of order Lines present :"+OrderLines);
	Reporter.addStepLog("**** Number of order Lines present :"+OrderLines);
	
	for(int Rcount=0;Rcount<OrderLines;Rcount++)
	{
		 Deliverymethodtxt =domContainer.DeliveryMethodtype.get(Rcount).getText();
		
		if(Deliverymethodtxt.equalsIgnoreCase("ShipToAddress"))
		{

			getItemdata();
			BrowserDriver.waitForSec(2);
			getlocation();
     } 
	}	
    System.out.println("The item/items present in the order :" + allitems +" are allocated in the FC:" +locs);
    try{
    	if(!allitems.isEmpty()){
    		LDCitems =false;
    		System.out.println("Shipment Process initiated ...");
      }else{
    	  LDCitems =true;
    	  System.out.println("Order -"+ orderNumberUsed +" Contains LDC line items only");
    	  Reporter.addStepLog("Order -"+ orderNumberUsed +" Contains LDC line items only"); 
      }
    }catch(Throwable e){
    	LDCitems =true;
  	    System.out.println("Order -"+ orderNumberUsed +" Contains LDC line items only");
        Reporter.addStepLog("Order -"+ orderNumberUsed +" Contains LDC line items only");
    }
    domContainer.Closebtn.click();
	return LDCitems;
	}
	
	public static void verifydeliverymethodSTS(){
		
		 OrderLines =domContainer.Orderdetailsheader.size();
		
		System.out.println("**** Number of items Lines present :"+OrderLines);
		
		for(int Rcount=0;Rcount<OrderLines;Rcount++)
		{
			 Deliverymethodtxt =domContainer.DeliveryMethodtype.get(Rcount).getText();
			
			if((Deliverymethodtxt.equalsIgnoreCase("ShipToStore")) || (Deliverymethodtxt.equalsIgnoreCase("PickUpAtStore")))
			{
				getItemdata();
				BrowserDriver.waitForSec(2);
				getlocation();
				
	     }
		}	
	    System.out.println("The item/items present in the order :"+allitems +"will be allocated in the FC:"+locs);
		}
	
	public static void verifyShipToStoreType(){
		
		 OrderLines =domContainer.Orderdetailsheader.size();
		
		for(int Rcount=0;Rcount<OrderLines;Rcount++)
		{
			 Deliverymethodtxt =domContainer.DeliveryMethodtype.get(Rcount).getText();
			
			if((Deliverymethodtxt.equalsIgnoreCase("ShipToStore")) || (Deliverymethodtxt.equalsIgnoreCase("PickUpAtStore")))
			{
				DestAction = domContainer.DestActiontype.get(Rcount).getText();
				
				String shipfromloc =domContainer.Shipfromtype.get(Rcount).getText();
				
				if(!shipfromloc.equalsIgnoreCase("LDC"))
				{
					if(DestAction.equalsIgnoreCase("Merge"))
					{
						System.out.println("Order Line is of type - Different Store");	
					}
					else{
						System.out.println("Order Line is of type - Same Store");	
					}
				 
				
		  } else{
			  System.out.println("One Order Line To Be Fulfilled & Picked from DC");
		  }
	     }
		}	
	   domContainer.Closebtn.click();
	   
		
		}
		
	
	
	public static ArrayList<String> getItemPickup() {
		Pckupitems = new ArrayList<String>();	
		
		PickupLines =domContainer.DestActiontype.size();
		for(int count=0;count<PickupLines;count++){
			
		DestinationActiontxt =domContainer.DestActiontype.get(count).getText();
		if(DestinationActiontxt.equalsIgnoreCase("Pickup"))
		{
			
		Pckupitemdata =domContainer.MAOItems.get(count).getText();
		Pckupitems.add(Pckupitemdata);
		}
			    }
				return Pckupitems;
			 } 
	
	public static  ArrayList<String> getItemdata() {
	     allitems = new ArrayList<String>();
				
			int itemcount =domContainer.MAOItems.size();
			
			 
			 for(int count=0;count< itemcount; count++ )
			 {
				 String location =domContainer.Shipfromtype.get(count).getText();
				 if(!location.equalsIgnoreCase("LDC")){
				 itemdata =domContainer.MAOItems.get(count).getText();
				 allitems.add(itemdata);
				 }
			    }
				return allitems;
			 } 
	
	public static ArrayList<String> getPckuplocation() {
	     Pklocs = new ArrayList<String>();	
				
	     PickupLines =domContainer.DestActiontype.size();
			 
			 for(int count=0;count< PickupLines; count++ )
			 {
				 DestinationActiontxt =domContainer.DestActiontype.get(count).getText();
					if(DestinationActiontxt.equalsIgnoreCase("Pickup"))
					{
				 Pklocdata =domContainer.Shipfromloc.get(count).getAttribute("title");
				 
				 if(!Pklocdata.equalsIgnoreCase("ldc"))// add break
				 {
				
				 Pklocs.add(Pklocdata);
				 }
				 }
			 }
				return Pklocs;
			 } 

	public static ArrayList<String> getlocation() {
	     locs = new ArrayList<String>();	
				
			locpath =domContainer.Shipfromloc.size();
			 
			 for(int count=0;count< locpath; count++ )
			 {
				 locdata =domContainer.Shipfromloc.get(count).getAttribute("title");
				 
				 if(!locdata.equalsIgnoreCase("ldc"))
				 {
				
				 locs.add(locdata);
				 }
			 }
				return locs;
			 } 
	
	public static void clickOnLineAddDetails() {

		domContainer.lineAdditionalDetails.click();
	}

	public static void verifyOrderDetailsPageShouldDisplay() {
		Assert.assertTrue(domContainer.orderPageHeader.getText().equalsIgnoreCase("Order Details"));
	}

	public static void checkOnLines() throws Throwable {
		for (WebElement lineId : domContainer.lineIds) {
		//	BrowserDriver.waitForElementToBeClickable(lineId, 10);
			BrowserDriver.waitForSec(2);
			lineId.click();
//			BrowserDriver.waitForSec(1);
//			domContainer.Nextbtn.click();
//			lineId.click();
			
		}
	}

	public static void clickOnCreateDo() throws Throwable {
	//	BrowserDriver.waitForElementToBeClickable(domContainer.createDo, 60);
		// domContainer.createDo.click();
		BrowserDriver.waitForSec(2);
		BrowserDriver.clickOnElementWithJS(domContainer.createDo);
		BrowserDriver.waitForSec(2);
		/*
		 * BrowserDriver.waitForTextPresent(BrowserDriver.getCurrentDriver(), By.xpath(
		 * "//table[@id='dataForm:coLineViewAdditionalListTable_body']//tr/td[5]/span"),
		 * "DO Created", 100);
		 */
		// BrowserDriver.waitForElementToDisappear(By.id("dataForm:coLViewAI_createDOButton"),
		// 60);
	}

	public static void verifyDoStatusFromAdditionDetailsPage(String doStatus) throws Throwable {
		BrowserDriver.waitForSec(2);
		BrowserDriver.getCurrentDriver().navigate().refresh();
		init();
	//	BrowserDriver.waitForPageToBestable();
	//	BrowserDriver.waitForElementToVisible(domContainer.doStatus, 60);
		BrowserDriver.waitForSec(2);
		BrowserDriver.waitForElement(domContainer.doStatusText(doStatus), 60);
		Assert.assertTrue(domContainer.doStatus.getText().equalsIgnoreCase(doStatus));
	}

	public static void verifyDoStatusFromDoPage(String doFilStatus) throws Throwable {
		//BrowserDriver.waitForPageToBestable();
		//BrowserDriver.waitForElementToVisible(domContainer.doFulfillStatus, 60);
		BrowserDriver.waitForSec(2);
		Assert.assertTrue(domContainer.doFulfillStatus.getText().equalsIgnoreCase(doFilStatus));
	}

	public static void copyDoNum() throws Throwable {
		// DomPOJO.getStoreDos().put("3070025200", "0306");
		// Set ldcSet= new HashSet();
		BrowserDriver.waitForSec(2);
		getItemsList();
		for (int i = 1; i <= domContainer.doDetails.size(); i++) {
			String fulfillmentFacility = BrowserDriver.getCurrentDriver().findElement(By.xpath(
					"//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']["
							+ i + "]/td[7]/a"))
					.getText().trim();
			String destinationFacility = BrowserDriver.getCurrentDriver().findElement(By.xpath(
					"//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']["
							+ i + "]/td[8]/a"))
					.getText().trim();
			String doId = BrowserDriver.getCurrentDriver().findElement(By.xpath(
					"//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']["
							+ i + "]/td[1]/span[1]"))
					.getText().trim();
			String itemId = BrowserDriver.getCurrentDriver().findElement(By.xpath(
					"//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']["
							+ i + "]/td[9]/a[1]"))
					.getText().trim();

			if (fulfillmentFacility.equalsIgnoreCase("LDC")) {
				DomPOJO.getLdcDos().put(doId, fulfillmentFacility);
			} else {
				DomPOJO.getStoreDos().put(doId, fulfillmentFacility);
				DomPOJO.getDestinationFacilities().put(doId, destinationFacility);
			}
			DomPOJO.getItemsInOrder().put(doId, itemId);
		}
		/*
		 * String doNum = domContainer.doNum.getText(); DomPOJO.setDoNum(doNum);
		 * System.out.println("Do: " + doNum);
		 */
	}

	public static void clickOnDisOrdersMenu() {
		domContainer.menu.click();
		domContainer.orderLifeCycle.click();
		//BrowserDriver.waitForElementToBeClickable(domContainer.dcOrdersMenu, 50);
		domContainer.dcOrdersMenu.click();
	}

	public static void enterDcOrderId() {
		domContainer.dcOrderId.sendKeys(DomPOJO.getDoNum());
	}

	public static void clickOnApplyInDisOrders() {
		domContainer.dcOrderIdApply.click();
	}

	public static void clickOnReleaseBtn() throws Throwable {
		Thread.sleep(5000);
		domContainer.doReleaseBtn.click();
	}

	public static String getOrderStatus() throws Throwable {
//		BrowserDriver.waitForPageToBestable();
//		BrowserDriver.waitForSec(5);
		Thread.sleep(1000);
		WebElement statusElement = domContainer.orderStatus.get(0);
		String statusTxt = statusElement.getText();
		return statusTxt;
	}
	public static String getstoreOrderStatus() throws Throwable {
		Thread.sleep(1000);
		WebElement storestatusElement = domContainer.storeorderStatus.get(0);
		String storestatusTxt = storestatusElement.getText();
		return storestatusTxt;
	}
	
	public static void releaseOrders(String orderNumberUsed) throws Throwable {
		
	
		if (!DomPOJO.getLdcDos().isEmpty()) {
			for (String doId : DomPOJO.getLdcDos().keySet()) {
				clickOnDisOrdersMenu();
				domContainer.dcOrderId.sendKeys(doId);
				BrowserDriver.waitForSec(3);
				
				clickOnApplyInDisOrders(); 
				BrowserDriver.waitForSec(2);
				
				doubleClickOnDoOrder();
				BrowserDriver.waitForSec(2);;
				
			    clickOnReleaseBtn();
			    BrowserDriver.waitForSec(2);
				
				selectMenu();
				BrowserDriver.waitForSec(2);;
				
				selectordertype();
				
				enterOrderNumber(orderNumberUsed); 
				BrowserDriver.waitForSec(2);
				DomView.clickOnApply();
				BrowserDriver.waitForSec(2);
						       
			}
		}
		if (!DomPOJO.getStoreDos().isEmpty()) {
			for (String doID : DomPOJO.getStoreDos().keySet()) {
				String fFacility = DomPOJO.getStoreDos().get(doID);
				
				try {
					domContainer.logout.click();
					BrowserDriver.waitForSec(2);
					domContainer.logoutOk.click();
					BrowserDriver.waitForSec(4);
					
					if(domContainer.ErrorPageContinue.getText().equalsIgnoreCase("Continue"))
					{
					domContainer.ErrorPageContinue.click();
					}
					else{
						System.out.println("No error page while user signing out of DOM");
					}
								
					
				} catch (Exception e) {
				}
				if (fFacility.startsWith("0")) {
					fFacility = fFacility.substring(1, fFacility.length());
				}
				
				getEnvUrl(); 
				BrowserDriver.getCurrentDriver().get(domUrl);
				
//				BrowserDriver.waitForSec(2);
				
				loginToStore("jcrew" + fFacility, "store" + fFacility);	
								
			    BrowserDriver.waitForSec(2); 
				
				domContainer.orderIdInStoreLogin.sendKeys(doID);
				domContainer.doPageApply.click();
				
				
				BrowserDriver.waitForSec(2); 
				
				clickOnCheckboxForEachDo();
				
				BrowserDriver.waitForSec(2); 
			//	BrowserDriver.waitForElementToEnabled(domContainer.acceptAndPickListBtn, 500);
				String parentWindow = BrowserDriver.getCurrentDriver().getWindowHandle();
			    
				domContainer.acceptAndPickListBtn.click();
				BrowserDriver.waitForSec(4);
				Set<String> allWindows = BrowserDriver.getCurrentDriver().getWindowHandles();
				allWindows.remove(parentWindow);
				if (allWindows.size() > 0) {
					for (String curWindow : allWindows) {
						BrowserDriver.getCurrentDriver().switchTo().window(curWindow);
						BrowserDriver.getCurrentDriver().close();
						BrowserDriver.waitForSec(2);
					}
					BrowserDriver.getCurrentDriver().switchTo().window(parentWindow);
				}
				// waitAllDoToBecomeToStatus("Accepted");
				// BrowserDriver.waitForElementToEnabled(domContainer.packListBtn, 100);
				BrowserDriver.waitForSec(5);
				domContainer.packListBtn.click();
				String itemId = DomPOJO.getItemsInOrder().get(doID);
				System.out.println(itemId);
				
				if (items.size() > 1) {
					for (int i = 0; i < items.size(); i++) {
						domContainer.upc.sendKeys(items.get(i));
						BrowserDriver.waitForSec(3);
						domContainer.enterUpc.click();
						BrowserDriver.waitForSec(4);
//						domContainer.upc.clear();
//						BrowserDriver.waitForSec(2);
//						try {
//							BrowserDriver.waitForElementToEnabled(domContainer.selectItemPopUp, 100);
							if (domContainer.selectItemPopUp.isDisplayed()) {
								domContainer.clickRadioButton.click();
								BrowserDriver.waitForSec(2);
								domContainer.selectButton.click();
								BrowserDriver.waitForSec(2);
							}
							else{
								domContainer.upc.clear();
								BrowserDriver.waitForSec(2);
							}
					//	} catch (Exception e) {
				//		}
					}
				} else {
					domContainer.upc.sendKeys(itemId);
					BrowserDriver.waitForSec(2);
					domContainer.enterUpc.click();
					BrowserDriver.waitForSec(2);
				}
				BrowserDriver.waitForElementToEnabled(domContainer.finishPacking, 100);
				domContainer.finishPacking.click();
				BrowserDriver.waitForSec(5);
				init();
				
//				BrowserDriver.waitForElementToBeClickable(domContainer.shipItem, 100);
				
				String shipParentWindow = BrowserDriver.getCurrentDriver().getWindowHandle();
				domContainer.shipItem.click();
												
				Set<String> shipWindows = BrowserDriver.getCurrentDriver().getWindowHandles();
			
				shipWindows.remove(shipParentWindow);
				if (allWindows.size() > 0) {
					for (String curWindow : shipWindows) {
				        				
						BrowserDriver.getCurrentDriver().switchTo().window(curWindow);
						
					Robot rob1 =new Robot();
					rob1.keyPress(KeyEvent.VK_ESCAPE);
					rob1.keyRelease(KeyEvent.VK_ESCAPE);
					BrowserDriver.getCurrentDriver().close(); // Getting exceptions
						
				}
					BrowserDriver.getCurrentDriver().switchTo().window(shipParentWindow);
				}
	
				// waitAllDoToBecomeToStatus("Manifested");
				BrowserDriver.getCurrentDriver().get(devToolsUrl);
				domContainer.devToolsPwd.sendKeys(devToolsPwd);
				domContainer.devToolsSubmit.click();
				domContainer.ErrorPageContinue.click();
				 
				try {
					if (domContainer.devToolsShipmentId.isDisplayed()) {
						domContainer.devToolsShipmentId.sendKeys(DatabaseReader.getShippingId(doID));
					} else {
						BrowserDriver.getCurrentDriver().get(devToolsUrl);
						init();
						domContainer.devToolsShipmentId.sendKeys(DatabaseReader.getShippingId(doID));
					}

				} catch (Exception e) {
					BrowserDriver.getCurrentDriver().get(devToolsUrl);
					init();
					domContainer.devToolsShipmentId.sendKeys(DatabaseReader.getShippingId(doID));
				}
				domContainer.devToolsUpdateShipmentId.click();
				BrowserDriver.waitForSec(5);
				Assert.assertTrue(domContainer.shipmentUpdated.isDisplayed());
				BrowserDriver.getCurrentDriver().get(domUrl);
				domContainer.ErrorPageContinue.click();
				BrowserDriver.waitForSec(5); 
			//	waitAllDoToBecomeToStatus("Shipped");
				domContainer.logout.click();
				domContainer.logoutOk.click();
			
																	
			}
			
		}
		BrowserDriver.waitForSec(2);
		getEnvUrl(); 
		BrowserDriver.getCurrentDriver().get(domUrl);
		BrowserDriver.waitForSec(4);
        domContainer.ErrorPageContinue.click();
		BrowserDriver.waitForSec(2);
		domContainer.logout.click();
		domContainer.logoutOk.click();
		BrowserDriver.waitForSec(5);
		domContainer.username.sendKeys("esdomqa1");
		BrowserDriver.waitForSec(2);
		domContainer.password.sendKeys("esdomqa1");
		domContainer.login.click();
		BrowserDriver.waitForSec(3);
		selectMenu();
		BrowserDriver.waitForSec(4);
		domContainer.SelectorderTypeFilter.click();
 	    domContainer.SelectorderType.click();
 	    domContainer.OKbutton.click();
 	    BrowserDriver.waitForSec(2);
 	    enterOrderNumber(orderNumberUsed);
 	    BrowserDriver.waitForSec(2);
		clickOnApply();
		BrowserDriver.waitForSec(2);
		String STHsamestatus ="Completed";
		String STHsamestatustxt = domContainer.orderStatus.get(0).getText();
		BrowserDriver.waitForSec(2);
		Assert.assertEquals(STHsamestatustxt, STHsamestatus);
	}

	public static void clickOnCheckboxForEachDo() {
		/*
		 * for (WebElement chk: domContainer.doStoreCheckbox()) { chk.click(); }
		 */
		domContainer.allCheckBox.click();
	}

	public static void waitAllDoToBecomeToStatus(String status) throws FileNotFoundException, IOException {
		BrowserDriver.waitForElement(domContainer.doStoreStatus().get(0), 100);
		for (WebElement orderStatus : domContainer.doStoreStatus()) {
			System.out.println("od status:: " + orderStatus.getText());
			WebDriverWait wait = new WebDriverWait(BrowserDriver.getCurrentDriver(), 100);
			wait.until(ExpectedConditions.textToBePresentInElement(orderStatus, status));
		}
	}

	public static ArrayList<String> getItemsList() {
		items = new ArrayList<String>();
		String itemName = null;
		for (int i = 0; i < domContainer.itemsList.size(); i++) {
			itemName = domContainer.itemsList.get(i).getText();
			items.add(itemName);
		}
		return items;
	}

	public static void loginToStore(String username, String password) throws IOException, Throwable {
		loginUser(username, password);
	}

	public static void init() throws FileNotFoundException, IOException {
		domContainer = PageFactory.initElements(BrowserDriver.getCurrentDriver(), DomContainer.class);
	}

	public static void fullfilStsOrder_shipFromDifferentStore(String orderNumberUsed) throws Throwable {
//		getEnvUrl();
		if (!DomPOJO.getLdcDos().isEmpty()) {
			for (String doId : DomPOJO.getLdcDos().keySet()) {
				clickOnDisOrdersMenu();
				domContainer.dcOrderId.sendKeys(doId);
				clickOnApplyInDisOrders();
				doubleClickOnDoOrder();
				clickOnReleaseBtn();
				selectMenu();
				enterOrderNumber(orderNumberUsed);
				BrowserDriver.waitForSec(2);
		//		orderStatus = getOrderStatus();
			}
		}
		if (!DomPOJO.getStoreDos().isEmpty()) {
			for (String doID : DomPOJO.getStoreDos().keySet()) {
				String fFacility = DomPOJO.getStoreDos().get(doID);
	//			BrowserDriver.getCurrentDriver().get(domUrl);
				
				try {
					domContainer.logout.click();
					domContainer.logoutOk.click();
					String Errortxt =domContainer.ErrorPageContinue.getText();
					if(Errortxt.equalsIgnoreCase("Continue")){
						domContainer.ErrorPageContinue.click();
					}
					
					else{
						System.out.println("No Error page Found");
					}
					
				} catch (Exception e) {
				}
				   if (fFacility.startsWith("0")) {
					fFacility = fFacility.substring(1, fFacility.length());
				}
				
				getEnvUrl(); 
				BrowserDriver.getCurrentDriver().get(domUrl);
//				BrowserDriver.waitForSec(2);
				loginToStore("jcrew" + fFacility, "store" + fFacility);
				BrowserDriver.waitForSec(2); 
				
//				BrowserDriver.waitForElement(domContainer.orderIdInStoreLogin, 100);
				
				domContainer.orderIdInStoreLogin.sendKeys(doID);
				domContainer.doPageApply.click();
				
				BrowserDriver.waitForSec(2); 
				clickOnCheckboxForEachDo();
				
				BrowserDriver.waitForElementToEnabled(domContainer.acceptAndPickListBtn, 100);
				String parentWindow = BrowserDriver.getCurrentDriver().getWindowHandle();
				
				domContainer.acceptAndPickListBtn.click();
				BrowserDriver.waitForSec(5);
				Set<String> allWindows = BrowserDriver.getCurrentDriver().getWindowHandles();
				allWindows.remove(parentWindow);
				if (allWindows.size() > 0) {
					for (String curWindow : allWindows) {
						BrowserDriver.getCurrentDriver().switchTo().window(curWindow);
						BrowserDriver.getCurrentDriver().close();
						BrowserDriver.waitForSec(2);
					}
					BrowserDriver.getCurrentDriver().switchTo().window(parentWindow);
				}
				// waitAllDoToBecomeToStatus("Accepted");
				// BrowserDriver.waitForElementToEnabled(domContainer.packListBtn, 100);
				BrowserDriver.waitForSec(2);
				domContainer.packListBtn.click();
				BrowserDriver.waitForSec(4);
				String itemId = DomPOJO.getItemsInOrder().get(doID);
				System.out.println(itemId);
				if (items.size() > 1) {
					for (int i = 0; i < items.size(); i++) {
	
						domContainer.upc.sendKeys(items.get(i));
						BrowserDriver.waitForSec(3);
						domContainer.enterUpc.click();
						BrowserDriver.waitForSec(2);

//						try {
//							BrowserDriver.waitForElementToEnabled(domContainer.selectItemPopUp, 100);
							if (domContainer.selectItemPopUp.isDisplayed()) {
								BrowserDriver.waitForSec(2);
								domContainer.clickRadioButton.click();
								BrowserDriver.waitForSec(2);
								domContainer.selectButton.click();
								BrowserDriver.waitForSec(2);
							}
							else{
							}
						} 
					//catch (Exception e) {
			 		}
					
				 else {
					domContainer.upc.sendKeys(itemId);
					BrowserDriver.waitForSec(4);
					domContainer.enterUpc.click();
					BrowserDriver.waitForSec(2);
				}
//				BrowserDriver.waitForElementToEnabled(domContainer.finishPacking, 100);
				domContainer.finishPacking.click();
				BrowserDriver.waitForSec(2);
				init();
				
//				BrowserDriver.waitForElementToBeClickable(domContainer.shipItem, 100);
				String shipParentWindow = BrowserDriver.getCurrentDriver().getWindowHandle();
				domContainer.shipItem.click();
				BrowserDriver.waitForSec(5);
				Set<String> shipWindows = BrowserDriver.getCurrentDriver().getWindowHandles();
				shipWindows.remove(shipParentWindow);
				if (allWindows.size() > 0) {
					for (String curWindow : shipWindows) {
						BrowserDriver.getCurrentDriver().switchTo().window(curWindow);
						Robot rob2 =new Robot();
						rob2.keyPress(KeyEvent.VK_ESCAPE);
						rob2.keyRelease(KeyEvent.VK_ESCAPE);
						BrowserDriver.getCurrentDriver().close();
						BrowserDriver.waitForSec(2);
					}
		 		BrowserDriver.getCurrentDriver().switchTo().window(shipParentWindow);
				}
				// waitAllDoToBecomeToStatus("Manifested"); 
				BrowserDriver.getCurrentDriver().get(devToolsUrl);
				BrowserDriver.waitForSec(3);
				domContainer.devToolsPwd.sendKeys(devToolsPwd);
				domContainer.devToolsSubmit.click();
				BrowserDriver.waitForSec(2);
				String Errortxt =domContainer.ErrorPageContinue.getText();
				
				if(Errortxt.equalsIgnoreCase("Continue")){
				   BrowserDriver.getCurrentDriver().get(devToolsUrl);
				}
				else{
				BrowserDriver.waitForSec(2);
				}
				try {
					if (domContainer.devToolsShipmentId.isDisplayed()) {
						domContainer.devToolsShipmentId.sendKeys(DatabaseReader.getShippingId(doID));
					} else {
						BrowserDriver.getCurrentDriver().get(devToolsUrl);
						init();
						domContainer.devToolsShipmentId.sendKeys(DatabaseReader.getShippingId(doID));
					}

				} catch (Exception e) {
					BrowserDriver.getCurrentDriver().get(devToolsUrl);
					init();
					domContainer.devToolsShipmentId.sendKeys(DatabaseReader.getShippingId(doID));
					BrowserDriver.waitForSec(2);
				}
				domContainer.devToolsUpdateShipmentId.click();
				BrowserDriver.waitForSec(5);
				Assert.assertTrue(domContainer.shipmentUpdated.isDisplayed());
				BrowserDriver.getCurrentDriver().get(domUrl);
				domContainer.ErrorPageContinue.click();
				BrowserDriver.waitForSec(2);
			//	waitAllDoToBecomeToStatus("Shipped");
			}
			getNewDoNumber(orderNumberUsed);
			configPutty_diffStore_BL(orderNumberUsed);
		}
	}


	public static void fullfilStsOrder_shipFromSameStore(String orderNumberUsed) throws Throwable {
		
	//	getEnvUrl();
		if (!DomPOJO.getLdcDos().isEmpty()) {
			for (String doId : DomPOJO.getLdcDos().keySet()) {
				clickOnDisOrdersMenu();
				domContainer.dcOrderId.sendKeys(doId);
				clickOnApplyInDisOrders();
				doubleClickOnDoOrder();
				clickOnReleaseBtn();
				selectMenu();
				enterOrderNumber(orderNumberUsed);
	//			orderStatus = getOrderStatus();
			}
		}
		if (!DomPOJO.getStoreDos().isEmpty()) {
			for (String doID : DomPOJO.getStoreDos().keySet()) {
				String fFacility = DomPOJO.getStoreDos().get(doID);
				
				try {
					domContainer.logout.click();
					domContainer.logoutOk.click();
					BrowserDriver.waitForSec(4);
					if(domContainer.ErrorPageContinue.isDisplayed()){
					domContainer.ErrorPageContinue.click();
					}
				} catch (Exception e) {
				}
				if (fFacility.startsWith("0")) {
					fFacility = fFacility.substring(1, fFacility.length());
				}
				getEnvUrl();
				BrowserDriver.getCurrentDriver().get(domUrl);
				BrowserDriver.waitForSec(1);
				loginToStore("jcrew" + fFacility, "store" + fFacility);
				BrowserDriver.waitForSec(2);
//				BrowserDriver.waitForElement(domContainer.orderIdInStoreLogin, 100); 
				domContainer.orderIdInStoreLogin.sendKeys(doID);
				
				domContainer.doPageApply.click();
				
				clickOnCheckboxForEachDo();
				BrowserDriver.waitForSec(2);
//				BrowserDriver.waitForElementToEnabled(domContainer.acceptAndPickListBtn, 100);
				String parentWindow = BrowserDriver.getCurrentDriver().getWindowHandle();
				domContainer.acceptAndPickListBtn.click();
				BrowserDriver.waitForSec(5);
				Set<String> allWindows = BrowserDriver.getCurrentDriver().getWindowHandles();
				allWindows.remove(parentWindow);
				if (allWindows.size() > 0) {
					for (String curWindow : allWindows) {
						BrowserDriver.getCurrentDriver().switchTo().window(curWindow);
						BrowserDriver.getCurrentDriver().close();
						BrowserDriver.waitForSec(2);
					}
					BrowserDriver.getCurrentDriver().switchTo().window(parentWindow);
				}
				// waitAllDoToBecomeToStatus("Accepted");
				// BrowserDriver.waitForElementToEnabled(domContainer.packListBtn, 100);
				BrowserDriver.waitForSec(2);
				domContainer.packListBtn.click();
				BrowserDriver.waitForSec(2);
				String itemId = DomPOJO.getItemsInOrder().get(doID);
				System.out.println(itemId);
				if (items.size() > 1) {
					for (int i = 0; i < items.size(); i++) {
						domContainer.upc.sendKeys(items.get(i));
						BrowserDriver.waitForSec(2);
						domContainer.enterUpc.click();
						BrowserDriver.waitForSec(2);
//						try {
//							BrowserDriver.waitForElementToEnabled(domContainer.selectItemPopUp, 100);
							if (domContainer.selectItemPopUp.isDisplayed()) {
								domContainer.clickRadioButton.click();
								BrowserDriver.waitForSec(2);
								domContainer.selectButton.click();
								BrowserDriver.waitForSec(4);
							}
						 else{
							 domContainer.upc.clear();
							 BrowserDriver.waitForSec(2);
					//catch (Exception e) {
						}
					}
				} else {
					domContainer.upc.sendKeys(itemId);
					domContainer.enterUpc.click();
					BrowserDriver.waitForSec(2);
				}
//				BrowserDriver.waitForElementToEnabled(domContainer.finishPacking, 100);
				domContainer.finishPacking.click();
				BrowserDriver.waitForSec(5);
				init();
//				BrowserDriver.waitForElementToBeClickable(domContainer.shipItem, 100);
				String shipParentWindow = BrowserDriver.getCurrentDriver().getWindowHandle();
				domContainer.shipItem.click();
				Set<String> shipWindows = BrowserDriver.getCurrentDriver().getWindowHandles();
				shipWindows.remove(shipParentWindow);
				if (allWindows.size() > 0) {
					for (String curWindow : shipWindows) {
						BrowserDriver.getCurrentDriver().switchTo().window(curWindow);
						Robot rob = new Robot();
						rob.keyPress(KeyEvent.VK_ESCAPE);
						rob.keyRelease(KeyEvent.VK_ESCAPE);
						BrowserDriver.getCurrentDriver().close();
						BrowserDriver.waitForSec(2);
					}
					BrowserDriver.getCurrentDriver().switchTo().window(shipParentWindow);
				}
				//waitAllDoToBecomeToStatus("Pending pick up");
				DatabaseReader.loadShipOrderProc();
				//String trackStatus = DatabaseReader.trackShipmentOrder(orderNum);
				//Reporter.log("tracking shipment order: " + trackStatus);s
			//	System.out.println("==================="+trackStatus);
			}
			
			configPutty_sameStore_RP(orderNumberUsed); // Changes the order status to RP
			configPutty_sameStore_CP(orderNumberUsed); // Changes the order status to CP
			BrowserDriver.waitForSec(2);
			getEnvUrl(); 
			BrowserDriver.getCurrentDriver().get(domUrl);
			BrowserDriver.waitForSec(4);
            domContainer.ErrorPageContinue.click();
			BrowserDriver.waitForSec(2);
			domContainer.logout.click();
			domContainer.logoutOk.click();
			BrowserDriver.waitForSec(5);
			domContainer.username.sendKeys("esdomqa1");
			BrowserDriver.waitForSec(2);
			domContainer.password.sendKeys("esdomqa1");
			domContainer.login.click();
			BrowserDriver.waitForSec(3);
			selectMenu();
			BrowserDriver.waitForSec(4);
			domContainer.SelectorderTypeFilter.click();
	 	    domContainer.SelectorderType.click();
	 	    domContainer.OKbutton.click();
	 	    BrowserDriver.waitForSec(2);
	 	    enterOrderNumber(orderNumberUsed);
	 	    BrowserDriver.waitForSec(2);
			clickOnApply();
			BrowserDriver.waitForSec(2);
			String STSsamestatus ="Completed";
			String STSsamestatustxt = domContainer.orderStatus.get(0).getText();
			BrowserDriver.waitForSec(2);
			Assert.assertEquals(STSsamestatustxt, STSsamestatus);
		}
	
	}
	@SuppressWarnings("unused")
	public static void getNewDoNumber(String orderNumberUsed) throws Throwable {
		try {
			domContainer.logout.click();
			domContainer.logoutOk.click();
			BrowserDriver.waitForSec(5);
		} catch (Exception e) {
		}

		domContainer.username.sendKeys("esdomqa1");
		BrowserDriver.waitForSec(2);
		domContainer.password.sendKeys("esdomqa1");
		domContainer.login.click();
		BrowserDriver.waitForSec(3);
		selectMenu();

		BrowserDriver.waitForSec(4);
		domContainer.SelectorderTypeFilter.click();
 	    domContainer.SelectorderType.click();
 	    domContainer.OKbutton.click();
 	    BrowserDriver.waitForSec(2);
 	    enterOrderNumber(orderNumberUsed);
 	    BrowserDriver.waitForSec(2);
		clickOnApply();
		BrowserDriver.waitForSec(2);
		String expNewOrdersts ="DO Created";
		String NewOrderSts = domContainer.orderStatus.get(0).getText();
		BrowserDriver.waitForSec(2);
		Assert.assertEquals(NewOrderSts, expNewOrdersts);
		
		doubleClickOnOrder();
		BrowserDriver.waitForSec(2);
		selectOption("distributionOrderDetails");
		BrowserDriver.waitForSec(2);
		for (int i = 1; i <= domContainer.doDetails.size(); i++) {
			String doId = BrowserDriver.getCurrentDriver().findElement(By.xpath(
					"//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']["
							+ i + "]/td[1]/span[1]"))
					.getText().trim();
			String doStatus = BrowserDriver.getCurrentDriver().findElement(By.xpath(
					"//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']["
							+ i + "]/td[4]/span"))
					.getText().trim();
			String destinationFacility = BrowserDriver.getCurrentDriver().findElement(By.xpath(
					"//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']["
							+ i + "]/td[8]/a"))
					.getText().trim();
			 
			if (doStatus.equalsIgnoreCase("Draft")) {
				DomPOJO.getNewDo().put(doStatus, doId);
				DomPOJO.getDestinationFacilities().put(doStatus, destinationFacility);
			}
		}
		for (String doStatus : DomPOJO.getDestinationFacilities().keySet()) {
			String dFacility = DomPOJO.getDestinationFacilities().get(doStatus);
			if (dFacility.startsWith("0")) {
				dFacility = dFacility.substring(1, dFacility.length());
			}
		}
		for (String doStatus : DomPOJO.getNewDo().keySet()) {
			String newDoNum = DomPOJO.getNewDo().get(doStatus);
		}
		// DatabaseReader.loadToCustomPeople();
		DatabaseReader.loadShipOrderProc(); // This was absent
		BrowserDriver.waitForSec(2);
		String trackStatus = DatabaseReader.trackShipmentOrder(orderNumberUsed);
		BrowserDriver.waitForSec(2);
		Reporter.addStepLog("tracking shipment order: " + trackStatus);
		BrowserDriver.waitForSec(2);
		Assert.assertEquals(trackStatus, null);
	}

	static String getStatusAsBL = "/ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.sh /ES_DOM_SHARE/documents/scripts/JC_STS_OLS /ES_DOM_SHARE/documents/scripts/SetEnv_Q4.env >> /ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.log 2>/ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.err";
	public static void configPutty_diffStore_BL(String orderNumberUsed) throws Throwable {

		Session session = new JSch().getSession("esadmq1", "jue-esdom-q12.jcrew.com", 22);
		session.setPassword("changeme");
		java.util.Properties config = new java.util.Properties();
		config.put("StrictHostKeyChecking", "no");
		session.setConfig(config);
		session.connect();
		BrowserDriver.waitForSec(2);
		Channel channel = session.openChannel("exec");
		((ChannelExec) channel).setCommand(getStatusAsBL);
		BrowserDriver.waitForSec(2);
        channel.setInputStream(System.in);
		((ChannelExec) channel).setErrStream(System.err);
        channel.connect(); 
        System.out.println(" **** Putty Job execution is in progress for status: BL **** ");
        BrowserDriver.waitForSec(120);//add 10 secs
        System.out.println(" **** Putty Job execution completed for status: BL **** ");
//		String result = IOUtils.toString(channel.getInputStream());
		String trackStatus = DatabaseReader.trackShipmentOrder(orderNumberUsed);
		BrowserDriver.waitForSec(2);
		Reporter.addStepLog("tracking shipment order: " + trackStatus);
		Assert.assertTrue(trackStatus.equalsIgnoreCase("BL") || trackStatus.equalsIgnoreCase("BP")
				|| trackStatus.equalsIgnoreCase("BB"));
		BrowserDriver.waitForSec(2);
		BrowserDriver.getCurrentDriver().get(ManualRcvingURL);
		BrowserDriver.waitForSec(2);
//		BrowserDriver.waitForElementToVisible(DomContainer.manualTrack, 30);

		for (String doID : DomPOJO.getDestinationFacilities().keySet()) {
			
			String dFacility = DomPOJO.getDestinationFacilities().get(doID);
			BrowserDriver.waitForSec(2);
			
			String storedata =DomContainer.enterStoreId.getText();
			
			if(storedata.isEmpty()){
				
			
			DomContainer.enterStoreId.sendKeys(dFacility);
			BrowserDriver.waitForSec(2);
			DomContainer.enterUserId.sendKeys("123");
			BrowserDriver.waitForSec(2);
			DomContainer.enterOrderNum.sendKeys(orderNumberUsed);
			BrowserDriver.waitForSec(2);
			DomContainer.sendButton.click();
		
			BrowserDriver.waitForSec(2);
			Select trackList = new Select(DomContainer.trackNumList);
			trackList.selectByIndex(0);
			BrowserDriver.waitForSec(2);
			DomContainer.submitButton.click();
			BrowserDriver.waitForSec(2);
			String Successmsg =domContainer.ManualSuccessmsg.getText();
			String Successtxt ="Submission Successful. Customer will not receive notification until last package has been received. Receiving will be complete in 30 minutes!";
//			Assert.assertTrue(DomContainer.submitionSuccess.isDisplayed());
			Assert.assertTrue(Successmsg.equalsIgnoreCase(Successtxt));
			channel.disconnect();
			session.disconnect();
			configPutty_diffStore_MRcving(orderNumberUsed);
			configPutty_diffStore_RP(orderNumberUsed);
			configPutty_diffStore_CP(orderNumberUsed);
			getEnvUrl(); 
			BrowserDriver.getCurrentDriver().get(domUrl);
			BrowserDriver.waitForSec(2);
//			domContainer.username.sendKeys("esdomqa1");
//			BrowserDriver.waitForSec(2);
//			domContainer.password.sendKeys("esdomqa1");
//			domContainer.login.click();
			domContainer.ErrorPageContinue.click();
			BrowserDriver.waitForSec(2);
			selectMenu();
			BrowserDriver.waitForSec(2);
	 	    enterOrderNumber(orderNumberUsed);
	 	    BrowserDriver.waitForSec(1);
			clickOnApply();
			String Finalsts =domContainer.orderStatus.get(0).getText();
			BrowserDriver.waitForSec(2);
			Assert.assertTrue(Finalsts.equalsIgnoreCase("Completed"));
			
              }
		
		else{
            	System.out.println("Manual Receiving data already entered");  
		}break;
	}
}
	
	static String status_OLS_Load = "/apps/script/JC_MAO_SHIP_LOAD_TRK_LD/JC_MAO_SHIP_LOAD_TRK_LD.sh /apps/script/JC_MAO_SHIP_LOAD_TRK_LD /apps/script/SetEnv.env >>/apps/script/JC_MAO_SHIP_LOAD_TRK_LD/JC_MAO_SHIP_LOAD_TRK_LD.log 2>/apps/script/JC_MAO_SHIP_LOAD_TRK_LD/JC_MAO_SHIP_LOAD_TRK_LD.err";
	public static void configPutty_MAOsameStore_Load() throws Exception {
		
		 
		JSch jsch=new JSch();
		Session session = null;
		String privatekey ="putty\\mifapp_putty_ssh";
		String username="mifadmin";
		String host="10.201.68.147";
		int port = 22;
		try{
		jsch.addIdentity(privatekey);
		session = jsch.getSession(username, host, port);
		session.setConfig("PreferredAuthentications", "publickey");
		java.util.Properties config = new java.util.Properties();
		config.put("StrictHostKeyChecking", "no");
		 session.setConfig(config);
	    } catch (JSchException e) {
	        throw new RuntimeException("Failed to create Jsch Session object.", e);
	    }
		
		 try {
		        session.connect();
		        com.jcraft.jsch.Channel channel = session.openChannel("exec");
		        ((ChannelExec) channel).setCommand(status_OLS_Load);
		        ((ChannelExec) channel).setPty(false);
		        channel.connect();
		        BrowserDriver.waitForSec(5);
		        channel.disconnect();
		        session.disconnect();
		    } catch (JSchException e) {
		        throw new RuntimeException("Error durring SSH command execution. Command: " + status_OLS_Load);
		    }

	}
	
	static String status_OLS_RP = "/apps/script/JC_STS_OLS/JC_STS_OLS.sh /apps/script/JC_STS_OLS /apps/script/SetEnv.env >>/apps/script/JC_STS_OLS/JC_STS_OLS.log 2>/apps/script/JC_STS_OLS/JC_STS_OLS.err";
	public static void configPutty_MAOsameStore_RP(String orderNumberUsed) throws Exception {
		
		JSch jsch=new JSch();
		Session session = null;
		String privatekey ="putty\\mifapp_putty_ssh";
		String username="mifadmin";
		String host="10.201.68.147";
		int port = 22;
		try{
		jsch.addIdentity(privatekey);
		session = jsch.getSession(username, host, port);
		session.setConfig("PreferredAuthentications", "publickey");
		java.util.Properties config = new java.util.Properties();
		config.put("StrictHostKeyChecking", "no");
		 session.setConfig(config);
	    } catch (JSchException e) {
	        throw new RuntimeException("Failed to create Jsch Session object.", e);
	    }
		
		 try {
		        session.connect();
		        BrowserDriver.waitForSec(5);
		        Channel channel = session.openChannel("exec");
		        ((ChannelExec) channel).setCommand(status_OLS_RP);
		        ((ChannelExec) channel).setPty(false);
		        channel.connect();
		        BrowserDriver.waitForSec(5);
        System.out.println("#### Commands for status RP executed successfully ####");
        BrowserDriver.waitForSec(60);

		String trackStatus_RP = DatabaseReader.trackShipmentSTSsamestoreMAOOrder(orderNumberUsed);
		System.out.println("tracking shipment order: " + trackStatus_RP);
		Reporter.addStepLog("tracking shipment order: " + trackStatus_RP);
		Assert.assertTrue(trackStatus_RP.equalsIgnoreCase("RP"));
		BrowserDriver.waitForSec(5);
	    channel.disconnect();
		session.disconnect();
		 }catch (JSchException e) {
		        throw new RuntimeException("Error durring SSH command execution. Command: " + status_OLS_RP);
		    }

	}
			
	  
	static String diffstorestatus_OLS_RP = "/apps/script/JC_STS_OLS/JC_STS_OLS.sh /apps/script/JC_STS_OLS /apps/script/SetEnv.env >>/apps/script/JC_STS_OLS/JC_STS_OLS.log 2>/apps/script/JC_STS_OLS/JC_STS_OLS.err";
	public static void configPutty_MAOdiffStore_RP(String orderNumberUsed) throws Exception {
		
		JSch jsch=new JSch();
		Session session = null;
		String privatekey ="putty\\mifapp_putty_ssh";
		String username="mifadmin";
		String host="10.201.68.147";
		int port = 22;
		try{
		jsch.addIdentity(privatekey);
		session = jsch.getSession(username, host, port);
		session.setConfig("PreferredAuthentications", "publickey");
		java.util.Properties config = new java.util.Properties();
		config.put("StrictHostKeyChecking", "no");
		 session.setConfig(config);
	    } catch (JSchException e) {
	        throw new RuntimeException("Failed to create Jsch Session object.", e);
	    }
		
		 try {
		        session.connect();
		        Channel channel = session.openChannel("exec");
		        ((ChannelExec) channel).setCommand(diffstorestatus_OLS_RP);
		        ((ChannelExec) channel).setPty(false);
		        channel.connect();
		        BrowserDriver.waitForSec(5);
        System.out.println("#### Commands for status RP executed successfully ####");
        BrowserDriver.waitForSec(10);

		ArrayList<String> trackStatus_RP = DatabaseReader.trackShipmentSTSMAOOrder(orderNumberUsed);
		int trackStatus_RPcount = trackStatus_RP.size();
		for(int status=0; status<trackStatus_RPcount; status++){
//			Assert.assertTrue(trackStatus_RP.get(status).equalsIgnoreCase("RP"));
			System.out.println("tracking shipment order: " + trackStatus_RP.get(status) + "  for the Row in database -" +(status+1));
			Reporter.addStepLog("tracking shipment order: " + trackStatus_RP.get(status) + "  for the Row in database -" +(status+1));
		}
		
		
        channel.disconnect();
		session.disconnect();
		 }catch (JSchException e) {
		        throw new RuntimeException("Error durring SSH command execution. Command: " + status_OLS_RP);
		    }

	}
	
	static String status_OLS_BL = "/apps/script/JC_STS_OLS/JC_STS_OLS.sh /apps/script/JC_STS_OLS /apps/script/SetEnv.env >>/apps/script/JC_STS_OLS/JC_STS_OLS.log 2>/apps/script/JC_STS_OLS/JC_STS_OLS.err";
	public static boolean configPutty_MAOdiffStore_BL(String orderNumberUsed) throws Throwable {
		
		JSch jsch=new JSch();
		Session session = null;
		String privatekey ="putty\\mifapp_putty_ssh";
		String username="mifadmin";
		String host="10.201.68.147";
		int port = 22;
		try{
		jsch.addIdentity(privatekey);
		session = jsch.getSession(username, host, port);
		session.setConfig("PreferredAuthentications", "publickey");
		java.util.Properties config = new java.util.Properties();
		config.put("StrictHostKeyChecking", "no");
		 session.setConfig(config);
	    } catch (JSchException e) {
	        throw new RuntimeException("Failed to create Jsch Session object.", e);
	    }
		
		 try {
		        session.connect();
		        Channel channel = session.openChannel("exec");
		        ((ChannelExec) channel).setCommand(status_OLS_BL);
		        ((ChannelExec) channel).setPty(false);
		        channel.connect();
		        BrowserDriver.waitForSec(5);
        System.out.println("#### Commands for status BL executed successfully ####");
        BrowserDriver.waitForSec(60);
		 

		ArrayList<String> trackStatus_BL_RP = DatabaseReader.trackShipmentSTSMAOOrder(orderNumberUsed);
		int trackStatus_BL_RPcount = trackStatus_BL_RP.size();
		for(int stscount=0; stscount < trackStatus_BL_RPcount; stscount++){
		System.out.println("Billing status for shipment order: " + trackStatus_BL_RP.get(stscount) + " for the row in database "+ (stscount+1));
		Reporter.addStepLog("Billing status for shipment order: " + trackStatus_BL_RP.get(stscount) + " for the row in database "+ (stscount+1));
//		Assert.assertTrue(trackStatus_BL_RP.get(stscount).equalsIgnoreCase("BL"));
		}
		BrowserDriver.waitForSec(5);
		
		DatabaseReader.GetTrackingNumberSTSMAOOrder(orderNumberUsed);
		BrowserDriver.waitForSec(5);
		DatabaseReader.MAOupdateTrackingNum();
		BrowserDriver.waitForSec(5);
		
		ArrayList<String> trackSHIP_TO_STR_DLVR_sts = new ArrayList<String>(); 
		int record =0;
		for(int poll=0; poll<7; poll++) {
			trackSHIP_TO_STR_DLVR_sts =DatabaseReader.trackSTSMAOOrderPickedsts(orderNumberUsed);
//			BrowserDriver.waitForSec(2);
			int trackdlvrcountval =trackSHIP_TO_STR_DLVR_sts.size();
			for(int trackdlvrcount =0; trackdlvrcount<trackdlvrcountval; trackdlvrcount++){
				String trackvalue = trackSHIP_TO_STR_DLVR_sts.get(trackdlvrcount);
				if(trackvalue==null){
					System.out.println(" STR_DLVR_STS update has not been updated ");
					
				}else if(trackvalue.equalsIgnoreCase("Y")) {
					System.out.println(" STR_DLVR_STS has been updated to Y ");
					record=record+1;
				}
			}
				if(!(record==trackdlvrcountval)) {
					BrowserDriver.waitForSec(120);
					
				}else {
					break;
				}
			
			trackSHIP_TO_STR_DLVR_sts.clear();
			trackdlvrcountval=0;
	  }
//		Assert.assertTrue(trackSHIP_TO_STR_DLVR_sts.contains("Y"));
//		BrowserDriver.waitForSec(5);
		
		if(!(record>0)) {
			System.out.println(" The Store Delivery Status has not been updated to Y for the order -"+ orderNumberUsed +"... Tracking number needs to be changed ");
			Reporter.addStepLog(" The Store Delivery Status has not been updated to Y ... Tracking number needs to be changed ");
			return false;
		}
        channel.disconnect();
		session.disconnect();
		 }catch (JSchException e) {
		        throw new RuntimeException("Error durring SSH command execution. Command: " + status_OLS_BL);
		    }
		return true;

	}
			
			
	  static String manualReceving = "/ES_DOM_SHARE/documents/scripts/JC_STS_MANUAL_RECV/JC_STS_MANUAL_RECV.sh /ES_DOM_SHARE/documents/scripts/JC_STS_MANUAL_RECV /ES_DOM_SHARE/documents/scripts/SetEnv.env>> /ES_DOM_SHARE/documents/scripts/JC_STS_MANUAL_RECV/JC_STS_MANUAL_RECV.log 2>/ES_DOM_SHARE/documents/scripts/JC_STS_MANUAL_RECV/JC_STS_MANUAL_RECV.err";	
	  public static void configPutty_diffStore_MRcving(String orderNumberUsed) throws Exception {
		
		    Session session = new JSch().getSession("esadmq1", "jue-esdom-q12.jcrew.com", 22);
			session.setPassword("changeme");
			java.util.Properties config = new java.util.Properties();
			config.put("StrictHostKeyChecking", "no");
			session.setConfig(config);
			session.connect();
			BrowserDriver.waitForSec(2);
			Channel channel = session.openChannel("exec");
			((ChannelExec) channel).setCommand(manualReceving);
			BrowserDriver.waitForSec(2);
	        channel.setInputStream(System.in);
			((ChannelExec) channel).setErrStream(System.err);
	        channel.connect();  
	        BrowserDriver.waitForSec(10);
	        channel.disconnect();
			session.disconnect();

		}
	  static String getStatusRP = "/ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.sh /ES_DOM_SHARE/documents/scripts/JC_STS_OLS /ES_DOM_SHARE/documents/scripts/SetEnv_Q4.env >> /ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.log 2>/ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.err";      
	  public static void configPutty_diffStore_RP(String orderNumberUsed) throws Exception {
			
		    Session session = new JSch().getSession("esadmq1", "jue-esdom-q12.jcrew.com", 22);
			session.setPassword("changeme");
			java.util.Properties config = new java.util.Properties();
			config.put("StrictHostKeyChecking", "no");
			session.setConfig(config);
			session.connect();
			BrowserDriver.waitForSec(2);
			Channel channel = session.openChannel("exec");
			((ChannelExec) channel).setCommand(getStatusRP);
			System.out.println(" **** Putty Job execution is in progress for status: RP **** ");
			BrowserDriver.waitForSec(100);
	        channel.setInputStream(System.in);
			((ChannelExec) channel).setErrStream(System.err);
	        channel.connect();
	        BrowserDriver.waitForSec(140);
	        System.out.println(" **** Putty Job execution completed for status: RP **** ");
//	        BrowserDriver.waitForSec(90);
	        String trackStatus_RP = DatabaseReader.trackShipmentOrder(orderNumberUsed);
			BrowserDriver.waitForSec(2);
			Reporter.addStepLog("tracking shipment order: " + trackStatus_RP);
			BrowserDriver.waitForSec(2);
	        Assert.assertTrue(trackStatus_RP.equalsIgnoreCase("RP"));
	        BrowserDriver.getCurrentDriver().get(signatuteURL);
			BrowserDriver.waitForSec(4);
			DomContainer.enterOrderNum_sign.sendKeys(orderNumberUsed);
			BrowserDriver.waitForSec(2);
			DomContainer.submit_sign.click();
			BrowserDriver driver = new BrowserDriver();
			Actions builder = new Actions(BrowserDriver.getCurrentDriver());
			Action drawAction = builder.moveToElement(DomContainer.signature, 300, 100).clickAndHold()
					.moveByOffset(330, 130).moveByOffset(340, 140).release().build();
			drawAction.perform();
			DomContainer.doneSigning.click();
			BrowserDriver.waitForSec(3);
			Robot r = new Robot();
			r.keyPress(KeyEvent.VK_ESCAPE);
			r.keyRelease(KeyEvent.VK_ESCAPE);
			BrowserDriver.waitForSec(3);
			String PickupTxt = domContainer.pickedUp.getText();
			Assert.assertTrue(PickupTxt.equalsIgnoreCase("ORDER PICKED UP"));
			BrowserDriver.waitForSec(2);
			String trackStatus_PK = DatabaseReader.trackShipmentOrder(orderNumberUsed);
			BrowserDriver.waitForSec(2);
			Reporter.addStepLog("tracking shipment order: " + trackStatus_PK);
			BrowserDriver.waitForSec(2);
			Assert.assertTrue(trackStatus_PK.equalsIgnoreCase("PK"));
			BrowserDriver.waitForSec(2);
			System.out.println("The Order has been Picked Up By Customer Successfully");
			
//			Assert.assertTrue(DomContainer.pickedUp.isDisplayed());
	        channel.disconnect();
			session.disconnect();

		}
	  static String getConfirmPickUp = "/ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS/JC_STS_PickupConfirm_OLS.sh /ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS /ES_DOM_SHARE/documents/scripts/SetEnv_Q4.env >> /ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS/JC_STS_PickupConfirm_OLS.log 2>/ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS/JC_STS_PickupConfirm_OLS.err";  
	  public static void configPutty_diffStore_CP(String orderNumberUsed) throws Exception {
	 
		    Session session = new JSch().getSession("esadmq1", "jue-esdom-q12.jcrew.com", 22);
			session.setPassword("changeme");
			java.util.Properties config = new java.util.Properties();
			config.put("StrictHostKeyChecking", "no");
			session.setConfig(config);
			session.connect();
			BrowserDriver.waitForSec(2);
			Channel channel = session.openChannel("exec");
			((ChannelExec) channel).setCommand(getConfirmPickUp);
			BrowserDriver.waitForSec(2);
	        channel.setInputStream(System.in);
			((ChannelExec) channel).setErrStream(System.err);
	        channel.connect();  
	        System.out.println(" **** Putty Job execution is in progress for status: CP **** ");
	        BrowserDriver.waitForSec(20);
	        System.out.println(" **** Putty Job execution is completed for status: CP **** ");
	        String trackStatus_CP = DatabaseReader.trackShipmentOrder(orderNumberUsed);
			BrowserDriver.waitForSec(2);
			Reporter.addStepLog("tracking shipment order: " + trackStatus_CP);
	        Assert.assertTrue(trackStatus_CP.equalsIgnoreCase("CP"));
		    channel.disconnect();
		    session.disconnect();
}

	static String status_RP = "/ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.sh /ES_DOM_SHARE/documents/scripts/JC_STS_OLS /ES_DOM_SHARE/documents/scripts/SetEnv_Q4.env >> /ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.log 2>/ES_DOM_SHARE/documents/scripts/JC_STS_OLS/JC_STS_OLS.err";
	public static void configPutty_sameStore_RP(String orderNumberUsed) throws Exception {
		
		String host="jue-esdom-q12.jcrew.com";
	    String user="esadmq1";
	    String password="changeme";
//	    String signatuteURL = "http://jue-esmsf-q11/saving-signature-SPU_5/index_jcrew.php?";
	    
	    java.util.Properties config = new java.util.Properties();
		config.put("StrictHostKeyChecking", "no");
		
//   #### Putty connection for command RP or BP ####
		
		Session session = new JSch().getSession(user, host, 22);
		session.setPassword(password);
		session.setConfig(config);
		session.connect(); // #### Session is connected ####
		System.out.println("#######  Putty Connected for BP followed by RP status command ######");
		Channel channel = session.openChannel("exec");
		((ChannelExec) channel).setCommand(status_RP);
		BrowserDriver.waitForSec(2);
        channel.setInputStream(System.in);
		((ChannelExec) channel).setErrStream(System.err);
        channel.connect();  
        BrowserDriver.waitForSec(120);
        System.out.println("#### Commands for status RP executed successfully ####");
        BrowserDriver.waitForSec(80);

		String trackStatus_BPRP = DatabaseReader.trackShipmentOrder(orderNumberUsed);
		Reporter.addStepLog("tracking shipment order: " + trackStatus_BPRP);
//		Assert.assertTrue(trackStatus_BPRP.equalsIgnoreCase("RP") || trackStatus_BPRP.equalsIgnoreCase("BP"));
		if(trackStatus_BPRP.equalsIgnoreCase("RP")){
		BrowserDriver.getCurrentDriver().get(signatuteURL);
		BrowserDriver.waitForSec(2);
		DomContainer.enterOrderNum_sign.sendKeys(orderNumberUsed);
		DomContainer.submit_sign.click();
		}
		else{
			BrowserDriver.waitForSec(60);
			DomContainer.enterOrderNum_sign.sendKeys(orderNumberUsed);
			DomContainer.submit_sign.click();
		}
        Assert.assertTrue(DomContainer.readyforpickeUp.isDisplayed());
		
		Actions builder = new Actions(BrowserDriver.getCurrentDriver());
		Action drawAction = builder.moveToElement(DomContainer.signature, 300, 100).clickAndHold()
				.moveByOffset(330, 130).moveByOffset(340, 140).release().build();
		drawAction.perform();
		BrowserDriver.waitForSec(2);
		DomContainer.doneSigning.click();
		BrowserDriver.waitForSec(4);
	    Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ESCAPE);
		r.keyRelease(KeyEvent.VK_ESCAPE);
		BrowserDriver.waitForSec(3);
		
		Assert.assertTrue(DomContainer.pickedUp.isDisplayed());

        channel.disconnect();
		session.disconnect();
	}
	static String status_CP = "/ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS/JC_STS_PickupConfirm_OLS.sh /ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS /ES_DOM_SHARE/documents/scripts/SetEnv_Q4.env >> /ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS/JC_STS_PickupConfirm_OLS.log 2>/ES_DOM_SHARE/documents/scripts/JC_STS_PickupConfirm_OLS/JC_STS_PickupConfirm_OLS.err";
    public static void configPutty_sameStore_CP(String orderNumberUsed) throws Exception {
		
		String host="jue-esdom-q12.jcrew.com";
	    String user="esadmq1";
	    String password="changeme";
	    
	    java.util.Properties config = new java.util.Properties();
		config.put("StrictHostKeyChecking", "no");
		
//   #### Putty connection for command CP ####
		
		Session session = new JSch().getSession(user, host, 22);
		session.setPassword(password);
		session.setConfig(config);
		session.connect(); 
		System.out.println("#######  Putty Connected for CP status command ######");
		Channel channel = session.openChannel("exec");
		((ChannelExec) channel).setCommand(status_CP);
		BrowserDriver.waitForSec(120);

        channel.setInputStream(System.in);
		((ChannelExec) channel).setErrStream(System.err);

        channel.connect();  
        BrowserDriver.waitForSec(5);
        System.out.println("#### Commands for status CP executed successfully ####");

		String trackStatus_CP = DatabaseReader.trackShipmentOrder(orderNumberUsed);
		Reporter.addStepLog("tracking shipment order: " + trackStatus_CP);
		Assert.assertTrue(trackStatus_CP.equalsIgnoreCase("CP"));
		
		channel.disconnect();
		session.disconnect();
	}
	public static String getorderNumber(String orderNumberUsed) {
		orderNum = orderNumberUsed;
		return orderNum;
	}

}
