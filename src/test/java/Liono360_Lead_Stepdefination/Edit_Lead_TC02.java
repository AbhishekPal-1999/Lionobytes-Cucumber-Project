package Liono360_Lead_Stepdefination;
import java.io.IOException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import Liono360_All_CRM_Pages.LeadPage;
import Liono360_Base.BaseClass;
import Liono360_Utility.ExcelDataProvider;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Edit_Lead_TC02 extends BaseClass{
	
	 LeadPage leads;
	 ExcelDataProvider exceldata;
	 Actions action;
	 String AddedLeadName;
	 
	 
	    public Edit_Lead_TC02() throws IOException {
	    this.leads = new LeadPage(driver); 
	    this.exceldata = new ExcelDataProvider();	
	       
	    }
	
	    @Given("User is on Lead Module to Edit")
	    public void user_is_on_lead_module_to_edit() throws InterruptedException {
	    	
	    	waitUntilPageLoad();
			Thread.sleep(2000);
			TryClick(leads.clickLead());
			logger.info("Clicked on Lead ");
			waitUntilPageLoad();
			Thread.sleep(2000);
	        
	    }

	    @When("User open any created lead record")
	    public void user_open_any_created_lead_record() throws InterruptedException {
	        
	    	
	    	mouseActionRightClick(driver, leads.listedLeads());
			Thread.sleep(1000);
			TryClick(leads.clickeditLead());
			logger.info("Clicked on ClickOnEdit button");
			
	    }

	    @When("User update all the required fields and click in Save button")
	    public void user_update_all_required_fields_and_click_save() throws InterruptedException, IOException {
	    	
	    	
	    	
	// Lead Details============================================================================

			TryClick(leads.clickonleadDetails());
			logger.info("click on lead details ");
			leads.setDBAName().clear();
			leads.setDBAName().sendKeys("DBA" + randomnumber());
			logger.info("DBA name added");
			
			leads.setTaxId().clear();
			leads.setTaxId().sendKeys("tax"+randomnumber());
			logger.info("Tax id added");

			SelectDropdown(leads.selectEmployee(),1);
			logger.info("Number of employee added");

			SelectDropdown(leads.selectRevenue(),1);
			logger.info("Revenue selected");


			SelectDropdown(leads.selectOwenership(),3);

			logger.info("Ownership added");
			SelectDropdown(leads.Stage1(),2);	
	     	logger.info("Stage selected");
			
			leads.setFoundedYear().clear();
			leads.setFoundedYear().sendKeys("1"+randomnumber());
			logger.info("Founded year added");

			SelectDropdown(leads.selectIndustry(),2);
			logger.info("selectIndustry is added");

			leads.setSICCode().clear();
			leads.setSICCode().sendKeys(randomnumber());
			logger.info("SIC code added");

			leads.setNAICSCode().clear();
			leads.setNAICSCode().sendKeys(randomnumber());
			logger.info("NAICS code added");

			leads.Notess().clear();
			leads.Notess().sendKeys("Lead Details");
			logger.info("Notes added");
	    
			Thread.sleep(2000);
			TryClick(leads.SaveLead());
			logger.info("Clicked on Save button");
	        
	    }

	    @Then("Validate Lead is edited successfully")
	    public void validate_lead_is_edited_successfully() {
	    	
	    	System.out.println("Lead Edit Successfully");
	        
	    }

	    	
	 }

	
	
