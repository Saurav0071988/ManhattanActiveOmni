package cucumber.com.jcrew.stepdefs;

import com.cucumber.listener.Reporter;
import com.jcrew.cucumber.util.ExcelUtils;
import com.jcrew.cucumber.util.e2e.E2ECommon;
import com.jcrew.cucumber.view.DomView;
import com.jcrew.helper.BrowserDriver;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.junit.Assert;
import org.openqa.selenium.Dimension;

public class DomStepDef extends E2ECommon{
	int orderNum = 3;
	int execute=1;
	int Orderlines;
	int fulfillmentTypecol;
	String fulfillmentTypecolval;
	String setcolumn = "ExecutionUserMAO";
	String setdata = "Auto Tester";
	public static String orderNumberUsed;
	public String orderdata;
	
	
	
	@When("^I am on the DOM application login page$")
    public void I_m_on_the_Jira_login_page() throws Throwable {
        BrowserDriver.getCurrentDriver().manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
       // String url = PropertyLoader.getServerURL();
       if(e2ePropertyReader.getProperty("env").equalsIgnoreCase("Steel")) {
    	   BrowserDriver.loadPage(e2ePropertyReader.getProperty("q5URL"));
       }else if(e2ePropertyReader.getProperty("env").equalsIgnoreCase("Platinum")) {
    	   BrowserDriver.loadPage(e2ePropertyReader.getProperty("q3Url"));
       }
    }
	
	@When("^Start with serial \"(.*?)\"$")
	public void CountofORDERS(String Rows) throws Throwable {

		System.out.println("DOM MAO Execution Initiated...");
	}
	
	@When("^I am on the DOM MAO application login page$")
    public void I_m_on_the_MAO_login_page() throws Throwable {		
        BrowserDriver.getCurrentDriver().manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
       if(e2ePropertyReader.getProperty("Testenv").equalsIgnoreCase("Staging")) {
    	   BrowserDriver.loadPage(e2ePropertyReader.getProperty("MAOurl"));
    	   BrowserDriver.waitForSec(5);
 /*   	   Robot windowdim = new Robot();
	 	   
	 		   windowdim.keyPress(KeyEvent.VK_F11);
	 		   windowdim.keyRelease(KeyEvent.VK_F11); */
       }
       
//       else if(e2ePropertyReader.getProperty("env").equalsIgnoreCase("Platinum")) {
//    	   BrowserDriver.loadPage(e2ePropertyReader.getProperty("q3Url"));
//       }
    }
	
	@Then("^I launch DOM MAO Store application login page$")
    public void I_m_on_the_MAO_Storelogin_page() throws Throwable {
        BrowserDriver.getCurrentDriver().manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
       if(e2ePropertyReader.getProperty("Storeenv").equalsIgnoreCase("Staging")) {
    	   BrowserDriver.loadPage(e2ePropertyReader.getProperty("Storeurl"));
    	   BrowserDriver.waitForSec(120);
    	   
       }

    }

    @Given("^I login DOM application as \"(.*?)\" and \"(.*?)\"$")
    public void i_login_Jcrew_Jira_application_as_and(String username, String password) throws Throwable {
    	DomView.loginUser(username, password);
    	
    }

    

    @Then("^I select \"(.*?)\" from menu$")
    public void i_select_menu(String username) throws Throwable {
        DomView.selectMenu();
    }

    @Then("^I select Order list from Menu")
    public void I_select_Orders_from_Menu() throws AWTException{
        DomView.OrdersMenu();
    }
    
    @And("^I click on apply button$")
    public void clickOnApply() throws Throwable {
        DomView.clickOnApply();
    }
    @And("^I reenter order number")
    public void RernterOrder() throws Throwable {
        DomView.Reenter(orderNumberUsed);
    }
    
    @And("^I click on apply button in the application$")
    public void clickToApply() throws Throwable {
        DomView.Apply();
    }
    
    @Given("^I check for valid order number in \"([^\"]*)\"$")
      public void validOrderNum(String orderNumber) throws Throwable {
    	ExcelUtils testDataReader;
    	String isExecutionCompleted=null;
    	String isuser=null;
    	int ColumnExecstsvalue;
    	int ColumnExecutedBy;
		testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + orderNumber, "e2e", "");
		
    	int fRow = testDataReader.getSearchTextFirstRowNum();
    	int lRow = testDataReader.getSearchTextLastRowNum();
    	
    	String isExecute = null; 
    	for(int step=fRow;step<=lRow;step++) {
    		fulfillmentTypecol = testDataReader.getColumnNumberFromExcelwithpartialmatch(0, "Fulfilment");
    		fulfillmentTypecolval = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(step).getCell(fulfillmentTypecol)));
    		isExecute = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(step).getCell(execute)));
    		if(isExecute.equalsIgnoreCase("Yes")){
    		if((fulfillmentTypecolval.equalsIgnoreCase("MAO")) || (fulfillmentTypecolval.equalsIgnoreCase("BOTH"))) {
    		    ColumnExecstsvalue = testDataReader.getColumnNumberFromExcel(0, "ExecutionStatusMAO");
        		isExecutionCompleted = String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(step).getCell(ColumnExecstsvalue)));
    			if(isExecutionCompleted.isEmpty()) {
    				ColumnExecutedBy = testDataReader.getColumnNumberFromExcel(0, "ExecutionUserMAO");
    				isuser =String.valueOf(testDataReader.getCellValueFromExcel(testDataReader.getRowFromExcel(step).getCell(ColumnExecutedBy)));
    				if(isuser.isEmpty()) {
    					enterOrderNum(step);
    				  }
    				}
    			}
    	
    		 }
    	}
    } 
   
    public void enterOrderNum(int i) throws Throwable {
    	ExcelUtils testDataReader;
		testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + "e2eReport.xlsx", "e2e", "");
    		
    		Object OrdeNumdata = "";
           	Cell dataCellrecord = testDataReader.getRowFromExcel(i).getCell(orderNum);
            DataFormatter formatter = new DataFormatter();
            OrdeNumdata = formatter.formatCellValue(dataCellrecord);
  
           	String value = String.valueOf(OrdeNumdata);
           	orderNumberUsed =value; 
           	

    		testDataReader.setCellValueInExcel(i, setcolumn, setdata);
			testDataReader.writeAndSaveExcel();

    	
			BrowserDriver.getCurrentDriver().manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		       if(e2ePropertyReader.getProperty("Testenv").equalsIgnoreCase("Staging")) {
		    	   BrowserDriver.loadPage(e2ePropertyReader.getProperty("MAOurl"));
		    	   BrowserDriver.waitForSec(5);
		       }
		     
		       DomView.loginUser("omniautotest", "Password#1");	
		       DomView.OrdersMenu();
			   DomView.enterOrderNumber(orderNumberUsed);
			   DomView.Apply();
			   DomView.MAOOrderInitialDetails();
			   boolean searchresultvalue =DomView.verifyMAOOrderInSearchResults(orderNumberUsed);
			   if(!(searchresultvalue==false)) {
			  
			   boolean fulfillmentvalue =DomView.verifyOrderFulfillment(orderNumberUsed);
			   if(!(fulfillmentvalue==false)){
			   
			   		
			   BrowserDriver.getCurrentDriver().manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			     if(e2ePropertyReader.getProperty("Testenv").equalsIgnoreCase("Staging")) {
			    	   BrowserDriver.loadPage(e2ePropertyReader.getProperty("MAOurl"));
			    	   BrowserDriver.waitForSec(5);
			       }
			     
			     DomView.OrdersMenu(); 
			     DomView.Reenter(orderNumberUsed);
			     DomView.Apply();
			     DomView.verifyMAOOrderFinalStatus(orderNumberUsed);
			     DomView.updateMAOOrderFinalStatus();
			     DomView.PerformMAOLogout();
			   }else {
				   DomView.PerformMAOLogout(); 
				  
			   }
			   }else {
				   DomView.PerformMAOLogout(); 
				  
			   }
    	   }
    	
      
    	
    	
    
	
	@Then("^I enter the details in Report$")
    public void enterInitialReportdetails() throws Throwable {
        DomView.MAOOrderInitialDetails();
    }
	
    @Then("^I should see the requested order in search results page$")
    public void serachResultsVerify() throws Throwable {
        DomView.verifyOrderInSearchResults();
    }
    
    @Then("^I search results page and verify Released status$")
    public void serachResults() throws Throwable {
        DomView.verifyMAOOrderInSearchResults(orderNumberUsed);
    }
    
    @Then("^I search results page and verify Final MAOorder status$")
    public void serachFinalMAOResults() throws Throwable {
        DomView.verifyMAOOrderFinalStatus(orderNumberUsed);
    }
    
    @And("^I enter the updated details in Report$")
    public void updateFinalMAOResults() throws Throwable {
        DomView.updateMAOOrderFinalStatus();
    }
    
    @Then("^I successfully LogOut of the system$")
    public void MAOLogout() throws Throwable {
        DomView.PerformMAOLogout();
    }
    
    @Then("^view the order details and select Release Details option$")
    public void OrderDetails() throws Throwable {
        DomView.ViewOrderDetails();
    }

    @And("^the order should be in DO CREATED or PARTIALLY COMPLETED status in search results page$")
    public void verifyOrderStatusInSearchResulst() throws Throwable {
        DomView.verifyOrderStatus();
    }
    
    @And("^The order should be shipped$")
    public void verifyFulfilledOrderStatus() throws Throwable {
        DomView.verifyFulfillOrderStatus();
    }
    
    @Then("^verify the order status to cancel the order$")
    public void OrderStatusTocancelOrder() throws Throwable  {
        DomView.verifyMAOOrderstsTocancel(orderNumberUsed);
       }
    

    @When("^I double click on order$")
    public void doubleckOnOrder() throws Throwable {
        DomView.doubleClickOnOrder();
    }
    
    @Then("^I click on Order$")
    public void clickonfailedorder() throws Throwable {
        DomView.ClickOnAllocationFailedOrder();
    }

    @And("^I select \"(.*?)\" option$")
    public void DOselectOption(String option) throws Throwable {
        DomView.selectOption(option);
    }

    @Then("^I look for Unallocation details to allocate the items$")
    public void UnallocReasonDetails() throws Throwable {
        DomView.allocateunallocItemsDetails();
    }
    
    @When("^Order details page should display$")
    public void oderDetailsPageShouldDisplay() throws Throwable {
        DomView.verifyOrderDetailsPageShouldDisplay();
    }

    @When("^order status should change to \"(.*?)\"$")
    public void doStatusInAddpage(String doStatus) throws Throwable {
        DomView.verifyDoStatusFromAdditionDetailsPage(doStatus);
    }

    @When("^order status should change to \"(.*?)\" in Distribution orders page$")
    public void doStatusInDopage(String doStatusInDoPage) throws Throwable {
        DomView.verifyDoStatusFromDoPage(doStatusInDoPage);
    }
    
    

    @When("^I click on Line additional details$")
    public void i_click_on_Line_additional_details() {
        DomView.clickOnLineAddDetails();
    }

    
    @And("^verify the delivery method and get item details for Home$")
    public void verify_delivery_methodSTH() {
        DomView.verifydeliverymethodSTH(orderNumberUsed);
    }
    
    @And("^verify the delivery method in order to fulfill the order$")
    public void fulfillOrder() throws Throwable {
        DomView.verifyOrderFulfillment(orderNumberUsed);
    }
    
    @And("^verify the delivery method and get item details for Store$")
    public void verify_delivery_methodSTS() {
        DomView.verifydeliverymethodSTS();
    }
    
    @And("^verify the Pickup store$")
    public void verify_Pickup_store() {
        DomView.verifyPickupStore();
    }
    
    @Then("^Navigate to Supply Balance to find the item store numbers$")
    public void Item_Store_Allocation() throws Throwable {
        DomView.itemstoreallocation();
    }
    
    @And("^Then user Login to store to PACK the order$")
    public void Item_Ship_To_Home() throws Throwable {
        DomView.LoginToStoreToPack(orderNumberUsed);
    }
    
    @And("^verify Ship To Store type$")
    public void Item_Ship_To_Store() throws Throwable {
        DomView.verifyShipToStoreType();
    }
    
    @And("^Then user Login to Pick order from same store$")
    public void Ship_same_store() throws Throwable {
        DomView.sameStorePickup(orderNumberUsed);
    }
    
    @And("^I Pickup from Different Store$")
    public void different_Store_Pickup() throws Throwable {
        DomView.differentStorePickup(orderNumberUsed);
    }
    
    @And("^Then user Login to cancel the order$")
    public void cancelOrder() throws Throwable {
        DomView.cancelOrder(orderNumberUsed);
    }
    
    @When("^I select all line ids$")
    public void i_select_all_line_ids() throws Throwable {
        DomView.checkOnLines();
    }

    @When("^I click on create DO$")
    public void i_click_on_create_DO() throws Throwable {
        DomView.clickOnCreateDo();
    }

    @When("^I copy DO numbers$")
    public void copyDo() throws Throwable {
        //BrowserDriver.getCurrentDriver().get("http://bwi-esdom-q12.jcrew.com:30000/ucl/auth/jsp/home.jsp");
        DomView.copyDoNum();
    }

    @When("^I select distribution orders from menu$")
    public void selectDcOrdersFromMenu() {
        DomView.clickOnDisOrdersMenu();
    }

    @When("^I enter copied distribution id$")
    public void enterDcOrderId() {
        DomView.enterDcOrderId();
    }

    @When("^I click on apply button in distribution orders page$")
    public void clickOnApplyInDcOrders() {
        DomView.clickOnApplyInDisOrders();
    }

    @When("^I double click DO in distribution orders page$")
    public void doubbleClickOnDoOrder() throws Throwable {
        DomView.doubleClickOnDoOrder();
    }

    @When("^I click on release DO button$")
    public void clickOnRelaseBtn() throws Throwable {
        DomView.clickOnReleaseBtn();
    }

    @And("^I release DOs from either DC or store based on fulfillment facility$")
    public void iReleaseDOsFromEitherDCOrStoreBasedOnFulfillmentFacility() throws Throwable {
        DomView.releaseOrders(orderNumberUsed);
     
    }
    @And("^I fullfil ship to store order-ship from different store$")
    public void iFulfilShipToStoreOrder() throws Throwable {
    //    DomView.getorderNumber(orderNumberUsed);
    	//DomView.fullfilStsOrder_shipFromDifferentStore(orderNumber);
    	DomView.fullfilStsOrder_shipFromDifferentStore(orderNumberUsed);
    	//DomView.configPutty();
    }
    
    @And("^I fulfill ship to store order-ship from same store$")
    public void iFulfilShipToSameStoreOrder() throws Throwable {
//        DomView.getorderNumber(orderNumberUsed);
    	DomView.fullfilStsOrder_shipFromSameStore(orderNumberUsed);
    	//DomView.configPutty();
    }
    
    @Given("^Test data is read from excel file \"([^\"]*)\"$")
	public void read_test_data_from_excel(String excelFileName) throws Exception {
		ExcelUtils testDataReader;
		if (System.getProperty("os.name").toLowerCase().contains("windows")) {
			testDataReader = new ExcelUtils(e2ePropertyReader.getProperty("windows.e2e.testdata.dir") + File.separator + excelFileName, "Testdata", "");
		} else {
			testDataReader = new ExcelUtils(ftpPath + excelFileName, "Testdata", "");
		}
		Map<String, Object> testdataRowMap = null;
		for (int j = testDataReader.getSearchTextFirstRowNum(); j <= testDataReader.getSearchTextLastRowNum(); j++) {
			testdataRowMap = testDataReader.getDataFromExcel(j);
			if (((String) testdataRowMap.get("Execute")).equalsIgnoreCase("YES") && !((String) testdataRowMap.get("Execution Completed")).equalsIgnoreCase("YES")) {
				stateHolder.put("excelObject", testDataReader);
				stateHolder.put("excelrowno", j);
				stateHolder.put("testdataRowMap", testdataRowMap);
				break;
			}
		}
	}
}



