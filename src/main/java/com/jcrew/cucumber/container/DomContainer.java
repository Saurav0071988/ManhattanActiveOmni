package com.jcrew.cucumber.container;

import com.jcrew.helper.BrowserDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

public class DomContainer {
	
	int i = 0;
	@FindBy(how = How.ID, using = "j_username")
    public WebElement username;
	
	@FindBy(how = How.ID, using = "j_password")
    public WebElement password;
	
	 @FindBy(how = How.NAME, using = "btnEnter")
	    public WebElement login;
	    
	
	
    @FindBy(how = How.ID, using = "login-username")
    public WebElement MAOusername;

    @FindBy(how = How.ID, using = "login-password")
    public WebElement MAOpassword;

 //   @FindBy(how = How.ID, using = "login-submit")
 //   public WebElement MAOlogin;
    
    @FindBy(how = How.XPATH, using = "//input[@id='login-submit']") 
    public WebElement MAOlogin;
    
    @FindBy(how = How.XPATH, using = "//input[@id='discover-user-submit']")
    public WebElement MAOuserlogin;
    
    @FindBy(how = How.XPATH, using = "//button[@class='left']/span/md-icon/*[@viewBox='0 0 25 22']") 
    public WebElement MenuOption;
    
    @FindBy(how = How.XPATH, using = "//i[contains(text(),'keyboard_arrow_down')]") 
    public WebElement KeyboardArrow;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),' Alternate Order ID ')]") 
    public WebElement BMOrder;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'APPLY')]") //*[@id="btnApply"]
    public WebElement Applybtn_prev;
    
    @FindBy(how = How.XPATH, using = "//*[@id='btnApply']")
    public WebElement Applybtn;
    
    @FindBy(how = How.XPATH, using = "/html/body/my-app/md-sidenav-layout/div[2]/order/div/order-list/div/md-sidenav-layout/div[2]/ma-extensible-filter/filter/div/div[2]/div[1]/form/ul/li[9]/span/div/span/input") 
    public WebElement BMOrderNum;
    
    
    @FindBy(how = How.XPATH, using = "//ma-navbar[@id='settings-page-ma-navbar']/div/ion-toolbar/ion-buttons/icon-badge/div/button/span[@class='button-inner']") 
    public WebElement StoreMenuOption;
    
    @FindBy(how = How.XPATH, using = "//button[@id='setting-save-btn']/span[contains(text(),'SAVE')]") 
    public WebElement StoreSAVEbutton;
    
    
    @FindBy(how = How.XPATH, using = "//tree-node-content[@ng-reflect-index='1']") 
    public WebElement OrderOptionold;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Orders')]") 
    public WebElement OrderOption;
    
    @FindBy(how = How.XPATH, using = "//tree-node-content[@ng-reflect-index='3']") 
    public WebElement InvSupplyOption;
    
    @FindBy(how = How.XPATH, using = "//tree-node-content[@ng-reflect-index='2']/a[@class='menu-href-link']") 
    public WebElement storeOption;
    
    @FindBy(how = How.XPATH, using = "//button[@id='settings-page-ma-navbar-btn-menu']/span") 
    public WebElement storeHome;
    
    @FindBy(how = How.XPATH, using = "//button[@id='menu-btn-home-page']/div/div") 
    public WebElement storeHomeicon;
    
    
    @FindBy(how = How.XPATH, using = "//input[@class='searchbar-input']") 
    public WebElement storesearchOption;
    
    @FindBy(how = How.XPATH, using = "//*[@id='storeSearchBar']") 
    public WebElement storesearchOptionalt;
    
    @FindBy(how = How.XPATH, using = "//*[@id='storeReceive-ui-inventory-home-l3']/div/div") 
    public WebElement InvRcvHomeicon;
    
    
    @FindBy(how = How.XPATH, using = "//ion-tab[@id='tabpanel-t0-1']/page-fulfillment-settings/ion-content/div[2]/div/div/button") 
    public WebElement settingsSAVEOption;
    
    @FindBy(how = How.XPATH, using = "//button[@class='positive-button btn-block button button-ios button-default button-default-ios button-block button-block-ios']/span") 
    public WebElement settingsSecondSAVEOption;
    
    @FindBy(how = How.XPATH, using = "//*[@id='menu-btn-home-page']/div/div") 
    public WebElement settingsHOMEOption;
    
    @FindBy(how = How.XPATH, using = "//*[@id='storeReceive-ui-inventory-home-l3']/div/div") 
    public WebElement ReceiveInvetoryOption;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'GO')]") 
    public WebElement ReceiveInvetoryGo;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'CANCEL')]") 
    public WebElement ReceiveInvetoryPkgErr;
    
    @FindBy(how = How.XPATH, using = "//input[@type='text']") 
    public WebElement ReceiveInvetoryBarcode;
    
    @FindBy(how = How.XPATH, using = "//*[@class='ma-popover-header-title title title-ios']/div") 
    public WebElement ReceiveInvetoryPkgSubmittitle;
    
    @FindBy(how = How.XPATH, using = "//*[@class='received-quantity-summary']") 
    public WebElement ReceiveQtySummary;
    
    @FindBy(how = How.XPATH, using = "//button[contains(text(),'SUBMIT')]") 
    public WebElement ReceiveQtyBtn;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Home')]") 
    public WebElement ReceiveHome;
    
    @FindBy(how = How.XPATH, using = "//*[@id='confirmPickups-ui-fulfillment-hamburger-l2']/div/div") 
    public WebElement RcvConfirmPkup;
    
    @FindBy(how = How.XPATH, using = "//button[@id='confirmPickups-ui-fulfillment-home-l3']/div/div") 
    public WebElement RcvConfirmPkupHome;
    
    
    @FindBy(how = How.XPATH, using = "//*[@id='navbar-title-1']") 
    public WebElement settingsTitleOption;
    
    
    @FindBy(how = How.XPATH, using = "//div[@id='store-location-name-0']") 
    public WebElement storeselectOption;
    
    @FindBy(how = How.XPATH, using = "//*[@id='pick-interstitial-ma-navbar-btn-menu']/span") 
    public WebElement PickMargin;
    
    @FindBy(how = How.XPATH, using = "//*[@id='confirmPickups-ui-fulfillment-home-l3']/div/div") 
    public WebElement ConfirmPickup;
    
    @FindBy(how = How.XPATH, using = "//*[@id='scan-order-id']/input") 
    public WebElement PickupSearch;
    
    @FindBy(how = How.XPATH, using = "//button[@id='scan-order-id-btn-search']") 
    public WebElement PickupGo;
    
    @FindBy(how = How.XPATH, using = "//div[@class='status-description sub-title-label']") 
    public List<WebElement> PickupSts;
    
    @FindBy(how = How.XPATH, using = "//*[@id ='confirmPickups-ui-fulfillment-home-l3']/div/div") 
    public WebElement CnfmPickup;
    
    
    @FindBy(how = How.XPATH, using = "//ion-grid[@class='status-indicator-container grid positive']") 
    public WebElement PickupselectOrder;
    
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'CONFIRM PICKUP')]/../div[@class='btn-click-area']") 
    public WebElement ConfirmPkup;
    
    @FindBy(how = How.XPATH, using = "//*[@id='OK']") 
    public WebElement PackErrorpage;
    
    @FindBy(how = How.XPATH, using = "//button[@id='prepareShipments-ui-fulfillment-home-l3']/div/div") 
    public WebElement PrepareShipments;
    
    @FindBy(how = How.XPATH, using = "//button[@id='work-fulfillment-list-btn-filter']/span[@class='button-inner']") 
    public WebElement OrderFilter;
    
    @FindBy(how = How.XPATH, using = "//input[@type='text']") 
       public WebElement SearchArea;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pick-fulfillment-list-filter-popup-btn-apply']") 
    public WebElement PickApplybtn;
    
    @FindBy(how = How.XPATH, using = "//span[@class='button-inner']/span[contains(text(),'START')]/../div[@class='btn-click-area']") 
    public WebElement StartPickingbtn;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Home')]") 
    public WebElement HomePostPickingbtn;
    
    @FindBy(how = How.XPATH, using = "(//*[@name='barcode'])[2]") 
    public WebElement enterBarcode;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pick-interstitial-btn-pack']/span") 
    public WebElement PackOrderbutton;
    
    @FindBy(how = How.XPATH, using = "//button[@id='packShipments-ui-fulfillment-home-l3']/div/div") 
    public WebElement PackOrderinHomePagebutton;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pick-item-dtls-btngo']") 
    public WebElement GObtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pick-list-btn-goback']") 
    public WebElement BackToList;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pack-taskgroup-summary-barcode-btngo']") 
    public WebElement PackGobtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pack-item-dtls-btngo']") 
    public WebElement PackaddGobtn;
    
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'PICK LIST')]") 
    public WebElement Picktitle;
    
    @FindBy(how = How.XPATH, using = "//*[@id='pick-item-dtls-barcode-error']") 
    public WebElement Invalidbarcode;
    
    @FindBy(how = How.XPATH, using = "//*[@id='item-details-footer-action-btns-1']/span/div") 
    public WebElement PickNextbtn;
    
    @FindBy(how = How.XPATH, using = "//*[@id='list-footer-action-btns-1']/span/div") 
    public WebElement PickFinishbtnx;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pick-list-btn-submit']") 
    public WebElement PickSubmitbtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='pick-interstitial-btn-pack']/span") 
    public WebElement PackOrderbtn;
    
    @FindBy(how = How.XPATH, using = "//*[@id='order-details-tablet-btn-finish-package']/ion-header/ma-header/ion-list-header/div/div/ion-label/ion-row/ion-col") 
    public WebElement PackageNumber;
    
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'PACK')]") 
    public WebElement Packscreentitle;
    
    @FindBy(how = How.XPATH, using = "//ion-input[@id='pack-taskgroup-summary-barcode']/input") 
    public WebElement Packsbarcode;
    
    @FindBy(how = How.XPATH, using = "//ion-input[@id='finish-pack-barcode']/input[@name='barcode']") 
    public WebElement Packsaddbarcode;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'CANCEL')]") 
    public WebElement ErrorCancelbtn;
    
    @FindBy(how = How.XPATH, using = "//*[@id='preparePickups-ui-fulfillment-home-l3']/div/div") 
    public WebElement PreparePickups;
    
    @FindBy(how = How.XPATH, using = "//div[@class='popover-main-message']") 
    public WebElement Packerrortxt;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'ERROR')]") 
    public WebElement Errorpage;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'REJECT ITEM')]/../div") 
    public WebElement RejectItem;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'REJECT REMAINING')]") 
    public WebElement RejectRemainingTxt;
    
    @FindBy(how = How.XPATH, using = "//*[@id='pick-popup-confirm-btn-ok']") 
    public WebElement RejectOK;
    
    @FindBy(how = How.XPATH, using = "//*[@id='pick-popup-confirm-reasoncode']/button/span") 
    public WebElement RejectReasonbtn;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'Damaged')]") 
    public WebElement RejectReasonDamaged;
    
    @FindBy(how = How.XPATH, using = "//*[@id='pick-popup-confirm-reasoncode']") 
    public WebElement RejectReasonSelect;
    
    @FindBy(how = How.XPATH, using = "//*[@id='alert-input-2-1']/span/div[2]") 
    public WebElement RejectReasonDontHave;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'OK')]") 
    public WebElement RejectReasonOK;
    
    @FindBy(how = How.XPATH, using = "//*[@id='pick-interstitial-btn-home']/span") 
    public WebElement RejectHome;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'RETRY')]") 
    public WebElement ErrorpageRetry;
    
    @FindBy(how = How.XPATH, using = "//button[@id='OK']") 
    public WebElement PackerrorOK;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'PREPARE PICKUPS')]") 
    public WebElement Preparetxttitle;
        
    @FindBy(how = How.XPATH, using = "//span[@class='item-title sub-title-label']") 
    public WebElement Packageaddedtxt;
    
    @FindBy(how = How.XPATH, using = "//button[@id='item-added-popup-btn-ok']") 
    public WebElement PackageaddedOK;
    
    @FindBy(how = How.XPATH, using = "//*[@class='item-cover item-cover-ios item-cover-default item-cover-default-ios']/span") 
    public WebElement shippingBox;
    
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Small Shipping Box')]") 
    public WebElement PackageType;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'OK')]") 
    public WebElement PackageOK;
    
    @FindBy(how = How.XPATH, using = "//div[@id='finish-pack-text-total-pkgs']") 
    public WebElement Packagesqty;
    
    @FindBy(how = How.XPATH, using = "//div[@id='finish-pack-text-total-units']") 
    public WebElement Packedqty;
    
    @FindBy(how = How.XPATH, using = "//*[@id='finish-pack-text-remaining-pkgs']") 
    public WebElement Remainingqty;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'UPC')]") 
    public WebElement PendingUPC;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'SUBMIT & PRINT')]/../div") 
    public WebElement PackSubmitPrint;
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'CLOSE PACKAGE & ADD NEW')]") 
    public WebElement ClosePackage;
    
    @FindBy(how = How.XPATH, using = "//button[@id='package-confirm-btn-ok']") 
    public WebElement PackAndPrintOK;
    
    @FindBy(how = How.XPATH, using = "//ma-footer[@id='finish-order-footer-tablet']/div/div/button[2]/span/div") 
    public WebElement PackingFinishbtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='settings-page-ma-navbar-btn-menu']/span") 
    public WebElement SettingsHomebtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='taskgroup-summary-pack-ma-navbar-btn-menu']/span") 
    public WebElement PackHomebtn;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'Resume Paused Activity')]") 
    public WebElement ResumeActivity;
    
    @FindBy(how = How.XPATH, using = "//*[@id='work-resume-list-footer-action-btns-0']/span/div") 
    public WebElement ResumeActivitybtn;
    
    @FindBy(how = How.XPATH, using = "//span[@class='accordionQtyValue']") 
    public WebElement Pickunits;
    
    @FindBy(how = How.XPATH, using = "//input[@ng-reflect-name='itemId']") 
    public WebElement itemtxt;
    
    @FindBy(how = How.XPATH, using = "//a[@ng-reflect-router-link='orders']/div") 
    public WebElement OrderList;
    
    @FindBy(how = How.XPATH, using = "//a[contains(text(),'APPLY')]") 
    public WebElement applyFilterMAO;
    
    @FindBy(how = How.XPATH, using = "//button[@id='home-page-ma-navbar-btn-menu']/span") 
    public WebElement StoreHomebtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='work-default-item-ma-navbar-btn-menu']/span") 
    public WebElement PickUpHomebtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='menu-footer-btn-logout']/span") 
    public WebElement StoreLogoutbtn;
    
    @FindBy(how = How.XPATH, using = "//button[@id='menu-footer-btn-settings']") 
    public WebElement StoreSettingsbtn;
    
    @FindBy(how = How.XPATH, using = "//a[@id='tab-t1-1']/span") 
    public WebElement Storemenubutton;
    
    @FindBy(how = How.XPATH, using = "//div[@id='pick-no-fulfillment-found-h3-id']") 
    public WebElement NoOrderFoundtxt;
    
    @FindBy(how = How.XPATH, using = "//span[@class='tab-button-text'][contains(text(),'Store')]") 
    public WebElement StoreSettingmenu;
    
    @FindBy(how = How.XPATH, using = "//datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row") 
    public List<WebElement> InvLocationRows;
    
    @FindBy(how = How.XPATH, using = "//datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row/div[2]/datatable-body-cell[4]") 
    public List<WebElement> MAOAvalQty;
    
    @FindBy(how = How.XPATH, using = "//datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row/div[2]/datatable-body-cell[1]") 
    public List<WebElement> MAOFC;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'Continue')]") 
    public WebElement ErrorPageContinue;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:coLineViewAdditionalListTable:pager:last']") 
    public WebElement Nextbtn;

    @FindBy(how = How.ID, using = "phMenu")
    public WebElement menu;

    @FindBy(how = How.XPATH, using = "//a[text()='Order Lifecycle']")
    public WebElement orderLifeCycle;

    @FindBy(how = How.XPATH, using = "//a[text()='Sales Orders']")
    public WebElement salesOrders;

    @FindBy(how = How.XPATH, using = "//*[@id='MIDP205']/a")
    public WebElement dcOrdersMenu;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'VIEW ORDER DETAILS')]")
    public WebElement orderstsbtn;

    @FindBy(how = How.ID, using = "dataForm:SOList_entityListView:SOList_filterId2:field6value1")
    public WebElement orderNumber;

    @FindBy(how = How.XPATH, using = "//input[@ng-reflect-name='orderId']")
    public WebElement MAOOrderNumber;
    
    @FindBy(how = How.XPATH, using = "//datatable-body-cell[7]")
    public List<WebElement> MAOOrderstatus;
    
    @FindBy(how = How.XPATH, using = "//*[@class='datatable-body']/datatable-selection/datatable-scroller/datatable-row-wrapper[@class='datatable-row-wrapper']/datatable-body-row/div/datatable-body-cell[7]")
    public List<WebElement> BMMAOOrderstatus;
    
    @FindBy(how = How.XPATH, using = "//*[@class='datatable-body']/datatable-selection/datatable-scroller/datatable-row-wrapper[@class='datatable-row-wrapper']/datatable-body-row/div[@class='datatable-row-center datatable-row-group']/datatable-body-cell[1]")
    public List<WebElement> BMMAOOrdernum;
    
    @FindBy(how = How.XPATH, using = "//*[@class='datatable-body']/datatable-selection/datatable-scroller/datatable-row-wrapper[@class='datatable-row-wrapper']/datatable-body-row")
    public List<WebElement> RowCountOrder;
    
    @FindBy(how = How.XPATH, using = "//*[@class='datatable-body']/datatable-selection/datatable-scroller/datatable-row-wrapper[@class='datatable-row-wrapper']/datatable-body-row/div/datatable-body-cell/div/label")
    public List<WebElement> OrderLinecheckbox;
    
    @FindBy(how = How.XPATH, using = "//i[contains(text(),'clear')]")
    public WebElement OrderLineclear;
    
    @FindBy(how = How.XPATH, using = "//md-icon[@svgicon='user']/..")
    public WebElement User;
    
    @FindBy(how = How.XPATH, using = "//button[@type='submit']/div/div")
    public WebElement LogoutBtn;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'You signed out of your account.')]")
    public WebElement LogoutMsg;
    
    @FindBy(how = How.XPATH, using = "//datatable-body-cell[1]")
    public WebElement MAOOrderselect;
    
    @FindBy(how = How.XPATH, using = "//a[contains(text(),'CANCEL')]")
    public WebElement MAOUIcancelbtn;
    
    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Cancel Order')]")
    public WebElement Cancelboxheader;
    
    @FindBy(how = How.XPATH, using = "//select[@id='reasonId']")
    public WebElement CancelSelectDropdownmenu;
    
    @FindBy(how = How.XPATH, using = "//div[@class='reason-input-field-div']/textarea[@id='cancelDescription']")
    public WebElement CancelDescription;
    
    @FindBy(how = How.XPATH, using = "//button[contains(text(),'DONE')]")
    public WebElement CancelDonebutton;
    
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Error')]")
    public WebElement CancelErrorSignal;
    
    @FindBy(how = How.XPATH, using = "//div[@class='md-button-ripple']/div")
    public WebElement CancelErrorSignalOK;
    
    @FindBy(how = How.ID, using = "dataForm:DOList_entityListView:DistributionOrderlist1:field5value1")
    public WebElement dcOrderId;

    @FindBy(how = How.ID, using = "dataForm:DOList_entityListView:DistributionOrderlist1:DistributionOrderlist1apply")
    public WebElement dcOrderIdApply;

    @FindBy(how = How.CLASS_NAME, using = "fltrHidden")
    public WebElement showFilterOptions;

    @FindBy(how = How.XPATH, using = "//div[@id='ListView_SOList_entityListView']/div/table/tbody/tr[1]/td[3]//table[1]//div[@class='fltr_rightBdr']//table")
    public WebElement selectFilterOptions;

    @FindBy(how = How.XPATH, using = "//body/div[4]//tr[1]//ol[1]/li[1]")
    public WebElement selectFilterOptionsAll;

    @FindBy(how = How.XPATH, using = "//body/div[4]//tr[2]//button[1]")
    public WebElement selectFilterButtonOk;

    @FindBy(how = How.XPATH, using = "//div[@id='ListView_SOList_entityListView']/div/table//tr[1]/td[4]/div[1]/span/table")
    public WebElement applyFilter;
    
    @FindBy(how = How.XPATH, using = "//span[@id='ms_stspan2']")
    public WebElement SelectorderTypeFilter;
    
    @FindBy(how = How.XPATH, using = "//li[@id='ms_popall2']")
    public WebElement SelectorderType;
    
    @FindBy(how = How.XPATH, using = "//button[@id='ms_popok2']")
    public WebElement OKbutton;
    
    @FindBy(how = How.ID, using = "dataForm:SOList_entityListView:salesOrderData_bodyDiv")
    public List<WebElement> searchResults;

    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:SOList_entityListView:salesOrderData_bodyDiv']//table/tbody/tr/td[5]/div/span")
    public List<WebElement> orderStatus;

    @FindBy(how = How.XPATH, using = "//div[@ng-reflect-class-name='datatable-row-center']/datatable-header-cell[7]")
    public List<WebElement> MAOorderStatus;
    
    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:SOList_entityListView:salesOrderData_bodyDiv']//table/tbody/tr/td[5]/div/span")
    public List<WebElement> storeorderStatus;
   
    @FindBy(how = How.ID, using = "dataForm:drop_down_page_ids_som")
    public WebElement selectOptions;
    
    @FindBy(how = How.XPATH, using = "//select[@name='select-details']")
    public WebElement OrderselectOptions;
    
    @FindBy(how = How.XPATH, using = "//datatable-header[@style='height: 48px; width: 1279px;']/div/div/datatable-header-cell/div/label")
    public WebElement OrderDetailsCheckbox;
    
//    @FindBy(how = How.XPATH, using = "//datatable-body[@ng-reflect-inner-width='1297']/datatable-selection/datatable-scroller/datatable-row-wrapper")
//    public List<WebElement> Orderdetailsheader;
    
    @FindBy(how = How.XPATH, using = "//order-detail-additional-detail-tab/div/order-detail-release-info/div/div/div/div/ngx-datatable/div/datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper")
    public List<WebElement> Orderdetailsheader;
    
    @FindBy(how = How.XPATH, using = "//datatable-body[@style='width: 1297px; height: auto;']/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row/div[2]/datatable-body-cell[13]")
    public List<WebElement> DeliveryMethodtype;
    
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'0002')]")
    public WebElement StoreContainer;
    
    @FindBy(how = How.XPATH, using = "//order-detail-additional-detail-tab/div/order-detail-release-info/div/div/div/div/ngx-datatable/div/datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row/div[2]/datatable-body-cell[5]")
    public List<WebElement> MAOItems;
    @FindBy(how = How.XPATH, using = "//order-detail-additional-detail-tab/div/order-detail-release-info/div/div/div/div/ngx-datatable/div/datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row/div[2]/datatable-body-cell[10]/div/span")
    public List<WebElement> Shipfromloc;
    
    @FindBy(how = How.XPATH, using = "//order-detail-additional-detail-tab/div/order-detail-release-info/div/div/div/div/ngx-datatable/div/datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row/div[2]/datatable-body-cell[10]")
    public List<WebElement> Shipfromtype;
    
    @FindBy(how = How.XPATH, using = "//order-detail-additional-detail-tab/div/order-detail-release-info/div/div/div/div/ngx-datatable/div/datatable-body/datatable-selection/datatable-scroller/datatable-row-wrapper/datatable-body-row/div[2]/datatable-body-cell[12]")
    public List<WebElement> DestActiontype;
    
    @FindBy(how = How.XPATH, using = "//*[@id='receiving-interstitial-receive-more-btn']")
    public WebElement RcvInventorybtn;
    
    @FindBy(how = How.XPATH, using = "//*[@id='recv-list-navbar-btn-menu']")
    public WebElement RcvInventoryHome;
    
    @FindBy(how = How.XPATH, using = "//*[@id='home-page-ma-navbar-btn-menu']")
    public WebElement RCVHome;
    
    
    @FindBy(how = How.ID, using = "customerOrderLineAdditionalDetailTab_lnk")
    public WebElement lineAdditionalDetails;

    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:coLineViewAdditionalListTable_body']/tbody/tr/td[1][contains(@class,'tbl_checkBox advtbl_col advtbl_body_col')]")
    public List<WebElement> lineIds;
    
    @FindBy(how = How.XPATH, using = "//option[contains(text(),'Release Details')]")
    public WebElement MAOreleaseDetails;
    
    @FindBy(how = How.XPATH, using = "//ion-col[@class='col'][2]/div/span[2]")
    public WebElement Units;
    
    @FindBy(how = How.XPATH, using = "//datatable-body//datatable-row-wrapper")
    public List<WebElement> MAOOrderlineIds;
    
    @FindBy(how = How.XPATH, using = "//div[@role='tablist']")
    public WebElement MAOOrderLineHeader;

    @FindBy(how = How.ID, using = "dataForm:coLViewAI_createDOButton")
    public WebElement createDo;

    @FindBy(how = How.ID, using = "dataForm:dolinelistview_id:DOLineList_MainListTable:0:DO_Lines_List_DOId_param_Out")
    public WebElement doNum;

    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:DOList_entityListView:DOList_MainListTable_body']/tbody/tr[1]/td[7]/div")
    public WebElement doOderStatus;

    @FindBy(how = How.ID, using = "dataForm:DODetailsMain_DORelease_button")
    public WebElement doReleaseBtn;

    @FindBy(how = How.ID, using = "dataForm:header_1")
    public WebElement orderPageHeader;

    @FindBy(how = How.ID, using = "dataForm:op_txt_postorder_view_createCO_status")
    public WebElement doStatus;

    @FindBy(how = How.ID, using = "dataForm:DODetailsMainHeader_Out_FulfillmentStatus")
    public WebElement doFulfillStatus;

    public WebElement doStatusText(String doStatus) throws FileNotFoundException, IOException {
        return BrowserDriver.getCurrentDriver().findElement(By.xpath("//table[@id='dataForm:postorder_view_createCO_header_GL']//span[text()='"+doStatus+"']"));
    }

    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@class='advtbl_row']")
    public List<WebElement> doDetails;

    @FindBy(how = How.XPATH, using = "//*[@id='pghdr']/tbody/tr[1]/td[1]/table/tbody/tr/td[10]/a")
    public WebElement logout;
    
    @FindBy(how = How.XPATH, using = "//i[contains(text(),'clear')]")
    public WebElement Closebtn;

    @FindBy(how = How.ID, using = "SignoutOK")
    public WebElement logoutOk;

    @FindBy(how = How.CSS, using = "input[id='dataForm:filter_order:field2value1']")
    public WebElement blueMartiniDoId;

    @FindBy(how = How.ID, using = "dataForm:filter_order:field1value1")
    public WebElement orderIdInStoreLogin;

    @FindBy(how = How.XPATH, using = "//div[@id='dataForm:filter_order:filter_order_quickFilterGroupButton_mainButton']")
    public WebElement doPageApply;

    @FindBy(how = How.XPATH, using = "//md-tab-header/div[@class='md-tab-label-container']")
    public WebElement MAOorderDetailstitle;
    
    public List<WebElement> doStoreCheckbox() throws FileNotFoundException, IOException{
        return BrowserDriver.getCurrentDriver().findElements(By.xpath("//table[@id='dataForm:detailsTable_body']//tr[@class='advtbl_row']/td[1]/input[1]"));
    }

    public List<WebElement> doStoreStatus() throws FileNotFoundException, IOException{
        return BrowserDriver.getCurrentDriver().findElements(By.xpath("//*[@id='dataForm:OrderListPage_entityListView:releaseDataTable_body']/tbody/tr/td[5]/span[1]"));
    }

    @FindBy(how = How.CSS, using = "input[id='dataForm:printPickListBtn']")
    public WebElement acceptAndPickListBtn;

    @FindBy(how = How.CSS, using = "input[id='dataForm:packItemsBtn']")
    public WebElement packListBtn;

    @FindBy(how = How.XPATH, using = ".//*[@id='dataForm:OrderListPage_entityListView:releaseDataTable']/thead/tr/td[1]/input")
    public WebElement allCheckBox;
    
    @FindBy(how = How.XPATH, using ="input[@name ='dataForm:OrderListPage_entityListView:releaseDataTable_checkAll']")
    public WebElement ordercheck;

    @FindBy(how = How.XPATH, using = "//a[@id='dataForm:coROILTable:0:coROILCOLineItemIdLink']")
    public WebElement itemId;

    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:inputTextUPC1']")
    public WebElement upc;
  
    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:ScanPackScanBtn']")
    public WebElement enterUpc;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:ScanPack_LPN_LPNWeight_Mask']")
    public WebElement actualWeight;

    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:SaveAndExitBtn']")
    public WebElement finishPacking;

    @FindBy(how = How.ID, using = "dataForm:d_ShipLPN_cust")
    public WebElement shipItem;

    @FindBy(how = How.XPATH, using = "//*[@id='container']/table[2]/tbody/tr[2]/td/input")
    public WebElement devToolsPwd;

    @FindBy(how = How.XPATH, using = "//*[@id='container']/table[3]/tbody/tr/td/a/img")
    public WebElement devToolsSubmit;

    @FindBy(how = How.XPATH, using = "//*[@id='maincon']/form/table/tbody/tr/td[2]/input")
    public WebElement devToolsShipmentId;

    @FindBy(how = How.XPATH, using = "//*[@id='maincon']/form/table/tbody/tr/td[3]/input")
    public WebElement devToolsUpdateShipmentId;
    @FindBy(how = How.XPATH, using = "//div/table/tbody/tr/td[@class='textsmhead']")
    public WebElement shipmentUpdated;
    @FindBy(how = How.XPATH, using = "//*[@id='dataForm:SOList_entityListView:salesOrderData:0:domordTyp']")
    public WebElement orderType;
    @FindBy(how = How.XPATH, using = "//span[@id='dataForm:scanWorkspaceDataTable:headDescription']")
    public WebElement itemDesc;
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Same UPC/Item exists in Mutliple Order Lines')]")
    public WebElement selectItemPopUp;
    @FindBy(how = How.XPATH, using = "//input[@id='checkAll_c_dataForm:ScanOrderLineList_dataTable']")
    public WebElement clickRadioButton;
    @FindBy(how = How.XPATH, using = "//div[@id='multGTIN_RActionPanel_Buttons']/input[@value='Select']")
    public WebElement selectButton;
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr/td[9]/a")
    public List<WebElement> itemsList;
    @FindBy(how = How.XPATH, using = "//h2[contains(text(),'Tracking & Receiving')]")
    public static WebElement manualTrack;
    
    @FindBy(how = How.XPATH, using = "//input[@name='store']")
    public static WebElement enterStoreId;
    @FindBy(how = How.XPATH, using = "//input[@name='userid']")
    public static WebElement enterUserId;
    @FindBy(how = How.XPATH, using = "//input[@name='order']")
    public static WebElement enterOrderNum;
    @FindBy(how = How.XPATH, using = "//input[@name='Send']")
    public static WebElement sendButton;
    @FindBy(how = How.XPATH, using = "//select[@name='updTR']")
    public static WebElement trackNumList;
    @FindBy(how = How.XPATH, using = "//input[@name='UpdateTR']")
    public static WebElement submitButton;
    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Submission Successful.)]")
    public static WebElement submitionSuccess;
    @FindBy(how = How.XPATH, using = "//div[@class='alert alert-success']")
    public static WebElement ManualSuccessmsg;
    @FindBy(how = How.ID, using = "order")
    public static WebElement enterOrderNum_sign;
    @FindBy(how = How.NAME, using = "Details")
    public static WebElement submit_sign;
    @FindBy(how = How.CLASS_NAME, using = "pad")
    public static WebElement signature;
    @FindBy(how = How.NAME, using = "Done")
    public static WebElement doneSigning;
    @FindBy(how = How.XPATH, using = "//span[text()='ORDER PICKED UP']")
    public static WebElement pickedUp;
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr[@width='100%']")
    public static List<WebElement> storeallocrows;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:dolinelistview_id:DOLineList_MainListTable_body']/tbody/tr/td[4]")
    public static WebElement storests;
    
    @FindBy(how = How.XPATH, using = "//*[@id='signature']/canvas")
    public static WebElement PickupSign;
    
    
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'DONE')]/../div")
    public static WebElement PickupSignDone;
    
    
    
    @FindBy(how = How.XPATH, using = "//span[text()='ORDER READY FOR PICKUP']")
    public static WebElement readyforpickeUp;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:coLineViewAdditionalListTable_body']/tbody/tr[contains(@width,'100%')]")
    public List<WebElement> AdditionalDetailsRow;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:AFTListview:AFTListTable_body']/tbody/tr[contains(@style,'background-color')]")
    public List<WebElement> OrderDetailsRow;
    
    @FindBy(how = How.XPATH, using = "//span[@id='dataForm:AFTListview:AFTListTable:aft_column2']")
    public static List<WebElement> OrderLineNo;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:AFTListview:AFTListTable_body']/tbody/tr/td[5]")
    public List<WebElement> Linestatus;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:coLineViewAdditionalListTable_body']/tbody/tr/td[4]")
    public List<WebElement> AdditionalItemLinestatus;
  
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:coLineViewAdditionalListTable_body']/tbody/tr/td[5]")
    public List<WebElement> AllocateItemLinestatus;
    
    @FindBy(how = How.XPATH, using = "//tr[@id='dataForm:supplyBalanceResultsTbl:nodataRow']/td")
    public List<WebElement> SupplybalNodata;
  
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:AFTListview:AFTListTable_body']/tbody/tr/td[3]")
    public List<WebElement> LineItem;
    
    @FindBy(how = How.XPATH, using = "//img[@src='/lcom/common/image/deleted.gif']")
    public List<WebElement> NoInventory;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:AFTDetailsTable_body']/tbody/tr/td[3]")
    public List<WebElement> NoInventoryFC;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:AFTDetailsTable:pager:next']")
    public WebElement NextFC;
  
    @FindBy(how = How.XPATH, using = "//div[@id='MIDP220']/a")
    public WebElement SupplyBalance;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:addItemButton']")
    public WebElement AddSupplyBalance;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:selectionTbl:newRow_1:skuIDKey']")
    public WebElement ItemSupplyBalance;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:selectionTbl:newRow_1:brandKey']")
    public WebElement InventoryType;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:selectionTbl:newRow_1:brandKey']/option[1]")
    public WebElement InventoryTypeAll;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:selectionTbl:newRow_1:supplyTypeKey']")
    public WebElement SupplyType;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:selectionTbl:newRow_1:supplyTypeKey']/option[3]")
    public WebElement SupplyTypeAll;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:getSupplyBalanceBtn']")
    public WebElement SupplyBalancebtn;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:supplyBalanceResultsTbl_body']/tbody/tr/td[4]")
    public WebElement SupplyBalanceInv;
    
    @FindBy(how = How.XPATH, using = "//div[@id='MIDP221']/a")
    public WebElement AddInv;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:Add_Inventory_Facility_InText']")
    public WebElement FacilityTxtBox;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:Add_Inventory_Facility_button']")
    public WebElement Searchbtn;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:FacilityLookup_SelectButton']")
    public WebElement Selectbtn;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:FacilityLookup_SearchResult']/option")
    public WebElement FacilityOption;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:AddStep1']")
    public WebElement FacilityAddbtn;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:itemID']")
    public WebElement ItemField;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:storeLocationQuantityTableWithLocation:0:onHandQuantityMask']")
    public WebElement quantities;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:AddInventory_AddAnotherbutton']")
    public WebElement AddAnotherbtn;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:inventoryBrand']")
    public WebElement Inventorytypefield;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:inventoryBrand']/option[2]")
    public WebElement Inventorytypeval;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:inventoryBrand']/option[7]")
    public WebElement storetypeval;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:drop_down_page_ids_som']")
    public WebElement Moreoption;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:drop_down_page_ids_som']/option[contains(@value,'viewAllocationTrace')]")
    public WebElement AllocTraceoption;
    
    @FindBy(how = How.XPATH, using = "//select[@id='dataForm:drop_down_page_ids_som']/option[2]")
    public WebElement AdditionalDetails;
    
    @FindBy(how = How.XPATH, using = "//table[@id='dataForm:coLineViewAdditionalListTable_body']/tbody/tr/td[1]")
    public List<WebElement> checkbox;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:coLViewAI_sourceButton']")
    public WebElement Sourcebtn;
    
    @FindBy(how = How.XPATH, using = "//input[@id='dataForm:coLViewAI_allocateButton']")
    public WebElement Allocatebtn;
    
    
    @FindBy(how = How.XPATH, using = "//*[@id='navbar-title-store']")
    public WebElement StoreHometitle;
    
    @FindBy(how = How.XPATH, using = "//*[@id='home-page-ma-navbar-btn-menu']/span")
    public WebElement StoreHomebutton;
    
    @FindBy(how = How.XPATH, using = "//*[@id='menu-footer-btn-settings']")
    public WebElement StoreHomesettingbutton;
    
    @FindBy(how = How.XPATH, using = "//*[text()='Store']/..")
    public WebElement StoreHomeStoreselbutton;
}
