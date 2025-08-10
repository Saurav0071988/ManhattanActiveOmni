@Initialize
@OrderMAOcancellation
Feature: DOM AUTOMATION FLOW

  Scenario Outline: Test DOM CANCELLATION FLOW
    When Start with serial "<Rows>"
    When I am on the DOM MAO application login page
   Given I login DOM application as "omniautotest" and "Password#1"
#    Given I login DOM application as "aramidi" and "Pasidi@224"
    Then I select Order list from Menu
    And I enter order number "JC_E2E_WebTest_Testdata_Sheet.xls"
    And I click on apply button in the application
    Then verify the order status to cancel the order
    And I successfully LogOut of the system
    
    Examples:
      |Rows| 
      |1|
 
