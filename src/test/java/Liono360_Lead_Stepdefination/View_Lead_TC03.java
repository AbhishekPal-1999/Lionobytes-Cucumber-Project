package Liono360_Lead_Stepdefination;
import java.io.IOException;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import Liono360_All_CRM_Pages.LeadPage;
import Liono360_Base.BaseClass;
import Liono360_Utility.ExcelDataProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class View_Lead_TC03 extends BaseClass{
	
	 LeadPage leads;
	 ExcelDataProvider exceldata;
	 Actions action;
	 String AddedLeadName;
	 
	 
	    public View_Lead_TC03() throws IOException {
	    this.leads = new LeadPage(driver); 
	    this.exceldata = new ExcelDataProvider();	
	       
	    }
	
	    @Given("User is on Lead Module to View")
	    public void user_is_on_lead_module_to_view() throws InterruptedException {
	    	
	    	waitUntilPageLoad();
			Thread.sleep(2000);
			
			TryClick(leads.clickLead());
			logger.info("Clicked on Lead ");

			waitUntilPageLoad();
			Thread.sleep(2000);
	        
	    }

	    @When("User open any created lead to view")
	    public void user_open_any_created_lead_to_view() throws InterruptedException {
	    	
	    	mouseActionRightClick(driver, leads.listedLeads());
			Thread.sleep(1000);
			
	    }

	    @Then("the lead details should be displayed")
	    public void the_lead_details_should_be_displayed() throws InterruptedException {
	    	
	    	TryClick(leads.clickViewLead());
			logger.info("clicked on view option");
		    waitUntilPageLoad();
	        
	        
	    }

	    @And("Click on Cancel button and popup should close successfully")
	    public void click_on_cancel_button_and_popup_should_close_successfully() throws IOException, InterruptedException {
	    	
	    	if(leads.ViewLeadHeader().isDisplayed())
	 		{ 

	 			Assert.assertTrue(true);
	 			logger.info("View lead test passed");
	 		}
	 		else
	 		{
	 			Assert.assertTrue(false);
	 			captureScreen(driver, "View Account test ");
	 			logger.info("view lead test failed");
	 		}
	 		TryClick(leads.clickCancel());
	 		logger.info("clicked on cancel");
	        
	    }

	    	
	 }

	
	
