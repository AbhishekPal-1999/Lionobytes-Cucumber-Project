Feature: Lead Management
  As a user of Liono360
  I want to manage leads
  So that I can track and update potential customers
  
  
@Create_Lead
  Scenario: Create a new Lead
    Given User is on the Lead Module
    When User Click on New button
    And User fill the lead form and clicks on Save button
    Then Validated Lead should be created successfully
    
    
 
@Edit_Lead
  Scenario: User able to edit lead record 
  Given User is on Lead Module to Edit
  When User open any created lead record
  And User update all the required fields and click in Save button
  Then Validate Lead is edited successfully
 
 
@View_Lead
Scenario: User views an existing lead records
    Given User is on Lead Module to View
    When User open any created lead to view
    Then the lead details should be displayed
    And Click on Cancel button and popup should close successfully

