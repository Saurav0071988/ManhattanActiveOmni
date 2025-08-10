package com.jcrew.helper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cucumber.listener.Reporter;
import com.jcrew.cucumber.container.DomContainer;
import com.jcrew.cucumber.util.E2EPropertyReader;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

public class DatabaseReader{
	static ArrayList<String> trackNum = null;
	private static final Logger logger = LoggerFactory.getLogger(DatabaseReader.class);
	protected static E2EPropertyReader e2ePropertyReader = E2EPropertyReader.getPropertyReader();

	private static Connection getConnectionToDatabase() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			return null;
		}

		/*
		 * String url = "jdbc:oracle:thin:@" +
		 * dbReader.getProperty(dbEnvironment + ".server.name") + ":" +
		 * dbReader.getProperty(dbEnvironment + ".server.port") + "/" +
		 * dbReader.getProperty(dbEnvironment + ".server.servicename");
		 */
		String url = "jdbc:oracle:thin:@jxr3-scan.jcrew.com:1521/entsq_app";
		Properties props = new Properties();
		if (e2ePropertyReader.getProperty("env").equalsIgnoreCase("Steel")) {
			props.setProperty("user", "ESDOMQ5");
			props.setProperty("password", "ESDOMQ4");
			props.setProperty("ssl", "true");
		} else if (e2ePropertyReader.getProperty("env").equalsIgnoreCase("Platinum")) {
			props.setProperty("user", "ESDOMQ5");
			props.setProperty("password", "ESDOMQ4");
			props.setProperty("ssl", "true");
		}
		return createConnection(url, props);
	}

	private static Connection getConnectionToMAODatabase() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			return null;
		}

		String url = "jdbc:oracle:thin:@mao-ifee2.c3vwxamwvqwh.us-west-2.rds.amazonaws.com:1521/ORCL";
		Properties props = new Properties();
		
			props.setProperty("user", "mifdev");
			props.setProperty("password", "mifdev");
			props.setProperty("ssl", "true");
		
		return createConnection(url, props);
	}

	public static Connection createConnection(String url, Properties props) {
		Connection conn = null;

		try {
			System.out.println("************************ DB URL:::::::" + url);

			conn = DriverManager.getConnection(url, props);
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return conn;
	}

	public static Statement createTheStatement(Connection conn) {
		try {
			return conn.createStatement();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static ResultSet executeQuery(Statement statement, String strQuery) {
		try {
			ResultSet rs = statement.executeQuery(strQuery);
			return rs;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void closeConnection(Connection conn) {
		try {
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String getShippingId(String orderId) {
		String shipId = null;
		try {
			// Establish DB connection
			Connection conn = getConnectionToDatabase();
			if (conn != null) {
				logger.info("DB connection is successful...");
				Statement stmt = createTheStatement(conn);

				// Retrieve Min and Max Days
				ResultSet resultSet = executeQuery(stmt,
						"select TC_ORDER_ID, TC_SHIPMENT_ID from LPN where TC_ORDER_ID ='" + orderId + "'");
				resultSet.next();
				shipId = resultSet.getString("TC_SHIPMENT_ID");
				closeConnection(conn);
				return shipId;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void loadShipOrderProc() throws Throwable {
		// String shipId= null;
		// try {
		// Establish DB connection
		Connection conn = getConnectionToDatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			// Statement stmt = createTheStatement(conn);
			// Retrieve Min and Max Days
			// ResultSet resultSet = executeQuery(stmt, "exec
			// JC_ATP_STS_LOAD_SHIP_ORDER");
			//
			String procName = "{call JC_ATP_STS_LOAD_SHIP_ORDER()}";
			CallableStatement cs = conn.prepareCall(procName);
			cs.executeQuery();

			closeConnection(conn);
		}
		// return shipId;

		/*
		 * } catch (Exception e) { e.printStackTrace(); } return null; }
		 */

	}

	public static String trackShipmentOrder(String orderId) throws Exception {
		String trackStatus = null;
		// try {
		// Establish DB connection
		Connection conn = getConnectionToDatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);

			// Retrieve Min and Max Days
			ResultSet resultSet = executeQuery(stmt,
					"select SHIP_TO_STR_DLVR_READ,EXT_PURCHASE_ORDERS_ID from JC_SHIPPED_ORDER_TRACKING where ext_purchase_orders_id = '"
							+ orderId + "'");
			resultSet.next();
			trackStatus = resultSet.getString("SHIP_TO_STR_DLVR_READ");
			closeConnection(conn);
		}
		return trackStatus;
		/*
		 * }
		 * 
		 * } catch (Exception e) { e.printStackTrace();
		 */
		// }
		// return null;
	}

	public static ArrayList<String> trackShipmentSTSMAOOrder(String orderId) throws Exception {
		String trackStatus = null;
		ArrayList<String>ShipToStoreSts = new ArrayList<String>();
		try{
		Connection conn = getConnectionToMAODatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);

			
			ResultSet resultSet = executeQuery(stmt,
					"select SHIP_TO_STR_DLVR_READ from JC_SHIPPED_ORDER_TRACKING where ALTERNATE_ORDER_ID = '"
							+ orderId + "'");
		
			while(resultSet.next()){
			trackStatus = resultSet.getString("SHIP_TO_STR_DLVR_READ");
			ShipToStoreSts.add(trackStatus);
			}
		}
		 closeConnection(conn); 	
		}catch(Throwable e){
			System.out.println(" Unable to fetch SHIP_TO_DLVR_READ status due to database issues ");
			Reporter.addStepLog(" Unable to fetch SHIP_TO_DLVR_READ status due to database issues ");
		}
		return ShipToStoreSts;
		
	}
	
	public static String trackShipmentSTSsamestoreMAOOrder(String orderId) throws Exception {
		String trackStatus = null;
		
		
		Connection conn = getConnectionToMAODatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);

			
			ResultSet resultSet = executeQuery(stmt,
					"select SHIP_TO_STR_DLVR_READ from JC_SHIPPED_ORDER_TRACKING where ALTERNATE_ORDER_ID = '"
							+ orderId + "'");
			
			resultSet.next();
			trackStatus = resultSet.getString("SHIP_TO_STR_DLVR_READ");
			closeConnection(conn); 
			}
		 	
		return trackStatus;
	}
	
	
	public static ArrayList<String> trackSTSMAOOrderPickedsts(String orderId) throws Exception {
		String DLVRStatusresult = null;
		ArrayList<String>DLVRStatus = new ArrayList<String>();
		
		Connection conn = getConnectionToMAODatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);

			
			ResultSet resultSet = executeQuery(stmt,
					"select SHIP_TO_STR_DLVR_READ, SHIP_TO_STR_DLVR_STATUS  from JC_SHIPPED_ORDER_TRACKING where ALTERNATE_ORDER_ID = '"
							+ orderId + "'");
							
			while(resultSet.next()){
			DLVRStatusresult = resultSet.getString("SHIP_TO_STR_DLVR_STATUS");
			DLVRStatus.add(DLVRStatusresult);
			}
		
			closeConnection(conn);
		}
		return DLVRStatus;
		
	}
	
	public static void LDCTrackFlags(String Itemtxt) throws Exception {

		String trackrejflag = null;
		String trackavailalloc = null;
		String itemid = null;
		String LDCFacility =null;

		Connection conn = getConnectionToDatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);

			ResultSet resultSet = executeQuery(stmt,
					"select inv.inventory_id,inv.sku_id, inv.lot, inv.country_of_origin, icbo.PRODUCT_CLASS_ID, icbo.item_name,icbo.item_bar_code,inv.inv_sub_type, inv.facility_alias_id,inv.quantity, inv.quantity - inv.ALLOCATED_QTY - inv.un_allocatable_qty AS AvailableQTY, inv.reject_flag,inv.un_allocatable_qty, inv.allocateable_locked_qty, inv.is_avl_alloc, inv.template_id, inv.allocated_qty,inv.excess_weeks, inv.last_updated_dttm, inv.unavailablereasoncode, inv.available_quantity, inv.inventory_object_type from esdomq5.inventory inv, esdomq5.item_cbo icbo where inv.sku_id =  icbo.item_id and "
					+ "icbo.item_name ='"+Itemtxt+"'and inv.inventory_object_type = '4' and inv.FACILITY_ALIAS_ID ='LDC'");
			resultSet.next();
			trackrejflag = resultSet.getString("REJECT_FLAG");
			trackavailalloc = resultSet.getString("IS_AVL_ALLOC");
			itemid = resultSet.getString("INVENTORY_ID");
			LDCFacility = resultSet.getString("FACILITY_ALIAS_ID");
			closeConnection(conn);
			
			if((LDCFacility.equalsIgnoreCase("LDC"))){
				System.out.println("**** Item should be allocated for LDC stores ****");
			
			}
			else{
				System.out.println("**** Item should be allocated for Retail stores ****");
			}
			
			if((trackrejflag.equals(0))&&(trackavailalloc.equals(1)))
		    {
		    	System.out.println("**** Database flags are setup for allocation ****");
		    	
		    }
			
			else{
			  LDCsetFlags(itemid);
				
				}
			
			
			}
//		return LDCFacility;
		}

	public static String StoreTrackFlags(String Itemtxt) throws Exception {
		String Invsubtype = null;
		String Storeavailflag = null;
		String Availableqty = null;
		String Storeitemid = null;
		String StoreFC = null;
		String Storerejflag =null;

		Connection conn = getConnectionToDatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);

/*			ResultSet resultSet = executeQuery(stmt,
					"select inv.inventory_id,inv.sku_id, inv.lot, inv.country_of_origin, icbo.PRODUCT_CLASS_ID, icbo.item_name,icbo.item_bar_code,inv.inv_sub_type, inv.facility_alias_id,inv.quantity, inv.quantity - inv.ALLOCATED_QTY - inv.un_allocatable_qty AS AvailableQTY, inv.reject_flag,inv.un_allocatable_qty, inv.allocateable_locked_qty, inv.is_avl_alloc, inv.template_id, inv.allocated_qty,inv.excess_weeks, inv.last_updated_dttm, inv.unavailablereasoncode, inv.available_quantity, inv.inventory_object_type from esdomq5.inventory inv, esdomq5.item_cbo icbo where inv.sku_id =  icbo.item_id and "
					+ "icbo.item_name ='"+Itemtxt+"'and inv.is_avl_alloc =1 and inv.reject_flag !='1' and inv.inventory_object_type = '4'");
			*/
			ResultSet resultSet = executeQuery(stmt,
					"select inv.inventory_id,inv.sku_id, inv.lot, inv.country_of_origin, icbo.PRODUCT_CLASS_ID, icbo.item_name,icbo.item_bar_code,inv.inv_sub_type, inv.facility_alias_id,inv.quantity, inv.quantity - inv.ALLOCATED_QTY - inv.un_allocatable_qty AS AvailableQTY, inv.reject_flag,inv.un_allocatable_qty, inv.allocateable_locked_qty, inv.is_avl_alloc, inv.template_id, inv.allocated_qty,inv.excess_weeks, inv.last_updated_dttm, inv.unavailablereasoncode, inv.available_quantity, inv.inventory_object_type from esdomq5.inventory inv, esdomq5.item_cbo icbo where inv.sku_id =  icbo.item_id and "
					+ "icbo.item_name ='"+Itemtxt+"'and inv.inventory_object_type = '4'");
				
			
			while(resultSet.next()){
				Invsubtype =resultSet.getString("INV_SUB_TYPE");
				
			Storeavailflag = resultSet.getString("IS_AVL_ALLOC");
			Availableqty = resultSet.getString("AVAILABLEQTY");
			StoreFC = resultSet.getString("FACILITY_ALIAS_ID");
			Storeitemid = resultSet.getString("INVENTORY_ID");
			Storerejflag =resultSet.getString("REJECT_FLAG");
						
			List<String> FClist = new ArrayList<String>();
			FClist = Arrays.asList(StoreFC);
			
			for(String FC : FClist ){
				
				System.out.println("Available Allocation Flag:" +Storeavailflag+  "for FC:" +FC+  "available quantity as:" +Availableqty);
				
				
		//	}
	//		closeConnection(conn);
			
			
			if(Invsubtype.equalsIgnoreCase("R"))
		    {
				if(Storerejflag.equalsIgnoreCase("1")&& Storeavailflag.equalsIgnoreCase("0")){
					
				if(Availableqty== null)
		    	          {
					
					        System.out.println("Store not suitable for allocation :"+StoreFC);	
		    	          }
				
			 else{
				 StoresetFlags(Storeitemid);
				 System.out.println("Store has been made suitable for allocation :"+StoreFC);
				
				}
		    } 
		  }
				else{
					 System.out.println("Not a Retail Fulfillment center :"+StoreFC);
				}
					}
				
			}
		
	
		closeConnection(conn);
		}
		return StoreFC;
	}
      public static void StoresetFlags(String Storeitemid) throws Exception {

		

		Connection conn = getConnectionToDatabase();
//		if (conn != null) {
//			logger.info("DB connection is successful...");
//			Statement stmt = createTheStatement(conn);
			String updatequery = "update inventory set reject_flag = 0,IS_AVL_ALLOC = 1 where inventory_id = '"+Storeitemid+"'";
			PreparedStatement preparedStmt = conn.prepareStatement(updatequery);
			preparedStmt.executeUpdate();
			BrowserDriver.waitForSec(5);
			conn.commit();
		}

	public static void LDCsetFlags(String itemid) throws Exception {

		

		Connection conn = getConnectionToDatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);
		
			executeQuery(stmt,
					"update inventory set reject_flag = 0 where inventory_id = '"+itemid+"'");
			//resultSet.next();
			executeQuery(stmt, "commit");
			closeConnection(conn);
			
			System.out.println("**** Database update is completed ****");
		}

	}
	
	public static ArrayList<String> GetTrackingNumberSTSMAOOrder(String orderId) throws Exception {
		trackNum = new ArrayList<String>();
		String trackNumval = null;
		try{
		Connection conn = getConnectionToMAODatabase();
		if (conn != null) {
			
			logger.info("DB connection is successful...");
			Statement stmt = createTheStatement(conn);

			
			ResultSet resultSet = executeQuery(stmt,
					"select SHIP_TO_STR_DLVR_READ,TRACKING_NUMBER from JC_SHIPPED_ORDER_TRACKING where ALTERNATE_ORDER_ID = '"
							+ orderId + "'");
							
			while(resultSet.next()){
			trackNumval = resultSet.getString("TRACKING_NUMBER");
			trackNum.add(trackNumval);
			}
		}
			closeConnection(conn);
		}catch(Throwable e){
			System.out.println(" Error occured in database to fetch the Tracking Number ");
			Reporter.addStepLog(" Error occured in database to fetch the Tracking Number ");
		}
		return trackNum;
		
	}
	
public static void MAOupdateTrackingNum() throws Exception {

		try{
		Connection conn = getConnectionToMAODatabase();
		if (conn != null) {
			logger.info("DB connection is successful...");
		
			int tracknumval =trackNum.size();
			for(int updatecount=0; updatecount<tracknumval; updatecount++){
			String updatequery = "update JC_SHIPPED_ORDER_TRACKING set TRACKING_NUMBER ='1Z0X89Y80337947818' where TRACKING_NUMBER ='" + trackNum.get(updatecount) + "'";
			PreparedStatement preparedStmt = conn.prepareStatement(updatequery);
			preparedStmt.executeUpdate();
			BrowserDriver.waitForSec(5);
			}
			conn.commit();
			
			closeConnection(conn);
			
			System.out.println("**** Database update is completed ****");
		}

	}catch(Throwable e){
		System.out.println(" Error occured in database to update the Tracking Number ");
		Reporter.addStepLog(" Error occured in database to update the Tracking Number ");
	}
  }

}