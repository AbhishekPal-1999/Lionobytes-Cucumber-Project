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

public class Create_Lead_TC01 extends BaseClass{
	
	 LeadPage leads;
	 ExcelDataProvider exceldata;
	 Actions action;
	 String AddedLeadName;
	 
	 
	    public Create_Lead_TC01() throws IOException {
	    this.leads = new LeadPage(driver); 
	    this.exceldata = new ExcelDataProvider();	
	    this.action = new Actions(driver);     
	    }
	
	
	    @Given("User is on the Lead Module")
	    public void user_is_on_the_lead_module() throws InterruptedException {
          
	    	waitUntilPageLoad();
			Thread.sleep(2000);
			TryClick(leads.clickLead());
			logger.info("Clicked on Lead");
			
			


	    }
	    @When("User Click on New button")
	    public void user_click_on_new_button() throws InterruptedException {
	    	
	    	waitUntilPageLoad();
			Thread.sleep(2000);
			action.moveToElement(leads.ActionButton()).build().perform();
			logger.info("Mousehover on Action button");
			TryClick(leads.NewLead());
			logger.info("Clicked on add new button");
	    }
	    @When("User fill the lead form and clicks on Save button")
	    public void user_fill_the_lead_form_and_clicks_on_save_button() throws InterruptedException, IOException {
	    	
	        SelectDropdown(leads.selectTitle(),2);
			logger.info("Title selected");

			explWaitToClick(leads.setFirstName());
			leads.setFirstName().sendKeys(exceldata.FirstName());
			logger.info("First Name Added");
			String Firstname= leads.setFirstName().getAttribute("value");

			explWaitToClick(leads.setMiddlename());
			leads.setMiddlename().sendKeys(exceldata.MiddleName());
			logger.info("Middle Name Added");

			explWaitToClick(leads.setLastname());
			leads.setLastname().sendKeys(exceldata.LastName());
			logger.info("Last Name Added");
			String LastName= leads.setLastname().getAttribute("value");
			


			explWaitToClick(leads.setEmailAddress());
			leads.setEmailAddress().sendKeys(Firstname+ randomnumber() + "@lionobytes.com");
			leads.homeemail().sendKeys(Firstname+"homemail"+randomnumber()+"@lionobytes.com");
			leads.emailce1().sendKeys(Firstname+"ce1email"+randomnumber()+"@lionobytes.com");
			leads.emailce2().sendKeys(Firstname+"ce2email"+randomnumber()+"@lionobytes.com");
			logger.info("Email for contact is added");


			
			SelectDropdown(leads.PhoneCountry1(), 1);
			Thread.sleep(500);
			leads.WorkPhone().click();
			leads.WorkPhone().sendKeys(randomnumber()+"1811"+randomnumber());
			SelectDropdown(leads.PhoneCountry2(), 1);

			leads.HomePhone().click();
			Thread.sleep(500);
			leads.HomePhone().sendKeys(randomnumber()+"2822"+randomnumber());
			SelectDropdown(leads.PhoneCountry3(), 2);
			
			leads.MobilePhone().click();
			Thread.sleep(500);
			leads.MobilePhone().sendKeys(randomnumber()+"3833"+randomnumber());
			SelectDropdown(leads.PhoneCountry4(), 1);
			
			leads.CP1().click();
			Thread.sleep(500);
			leads.CP1().sendKeys(randomnumber()+"4844"+randomnumber());
			SelectDropdown(leads.PhoneCountry5(),1);
			Thread.sleep(500);
			leads.CP2().click();
			leads.CP2().sendKeys(randomnumber()+"5855"+randomnumber());
			
			
			leads.setLeadName().sendKeys(exceldata.OrganizationName());
			logger.info("Lead name added");
			
			AddedLeadName= leads.setLeadName().getAttribute("value");
			System.out.println(AddedLeadName);


			SelectDropdown(leads.Designaion(),1);
			logger.info("selectJobFunction is added");

			TrySelectMultiDropdown(leads.selectLeadType(),1,2);
		
			logger.info("Lead types added");
			explWaitToClick(leads.setLeadNumber());
			leads.setLeadNumber().click();
			leads.setLeadNumber().sendKeys(randomnumber()+"327" + randomnumber());
			logger.info("Lead number is added");

			SelectDropdown(leads.selectTimeZone(),2);
			logger.info("click on selectTimeZone");

			SelectDropdown(leads.selectCurrency(),2);
			logger.info("Currency added");

	// Add tags and select==========================================================================		
			TryClick(leads.TagPlusbtn());
			logger.info("Click On plus sign to Add Tag");


			TryClick(leads.SelectTag());
			logger.info("Click On Select Tag");

			TryClick(leads.Assign());
			logger.info("tag assigned");


	// Lead Details============================================================================

			
			TryClick(leads.clickonleadDetails());
			logger.info("click on lead details ");

			leads.setDBAName().sendKeys("DBA" + randomnumber());
			logger.info("DBA name added");
			leads.setTaxId().sendKeys("tax"+randomnumber());
			logger.info("Tax id added");

			SelectDropdown(leads.selectEmployee(),2);
			logger.info("Number of employee added");

			SelectDropdown(leads.selectRevenue(),2);
			logger.info("Revenue selected");


			SelectDropdown(leads.selectOwenership(),2);
			logger.info("Ownership added");
			

			leads.setFoundedYear().sendKeys("1"+randomnumber());
			logger.info("Founded year added");

			SelectDropdown(leads.selectIndustry(),2);
			logger.info("selectIndustry is added");
			
			leads.LeadsEmail().sendKeys(LastName+randomnumber()+"@lionobytes.com");
			logger.info("Lead email added");
			

	        SelectDropdown(leads.leadphoneCountry(),1);
			
		
			Thread.sleep(500);
			leads.leadPhone().sendKeys(randomnumber()+"4844"+randomnumber());
			
			logger.info("lead phone number added");
			
			leads.twitter().sendKeys(exceldata.Twitter());
			logger.info("twitter added");
			
			leads.facebook().sendKeys(exceldata.Facebook());
			logger.info("Facebook added");
			
			leads.linkedin().sendKeys(exceldata.Linkedin());
			logger.info("Linkedin added");
			
			leads.instagram().sendKeys(exceldata.Instagram());
			logger.info("Instagram added");
			
			
			leads.Website().sendKeys(exceldata.Websites());
			logger.info("Website added");

			leads.setSICCode().sendKeys(randomnumber());
			logger.info("SIC code added");

			leads.setNAICSCode().sendKeys(randomnumber());
			logger.info("NAICS code added");
			SelectDropdown(leads.selectLeadSource(),2);
			logger.info("selectLeadSource is added");

			SelectDropdown(leads.selectRating(),2);
			logger.info("selectRating is added");

			SelectDropdown(leads.Status(),2);
			logger.info("Status is added");

			leads.Notess().sendKeys("Lead Details");
			logger.info("Notes added");

	//Address details=============================================================================		
			TryClick(leads.clickAddAddress());
			logger.info("Clicked on add address");

			TryClick(leads.IconAdressbtn());
			logger.info("Clicked on IconAdressbtn");

			TrySelectDropdown(leads.selectAddressType(),"Billing");
			logger.info("selectAddressType is added");

			TryClick(leads.AddressActiveToggle());
			
			
			logger.info("Address set as active");
			TryClick(leads.ShippingBillingCheckBox());
			
			logger.info("Shipping  billing check box clicked");
			
			SelectDropdown(leads.AdressClass(),2);
			logger.info("AdressClass is added");

			leads.setLocation().sendKeys(exceldata.StreetAddress());
			Thread.sleep(2000);
			waitUntilDisplay(leads.setLocation(),20);
			action.sendKeys(Keys.ARROW_DOWN).build().perform();
			action.sendKeys(Keys.ENTER).build().perform();

			waitUntilPageLoad();
			leads.StreetAdress2().sendKeys("b-block");
			logger.info("sendkeys on StreetAdress2");

			TryClick(leads.clickSaveAddress());
			logger.info("Click on Save button for Address");
			
			Thread.sleep(2000);
			TryClick(leads.SaveLead());
			logger.info("Clicked on save button to add lead");
			
	    }
	    @Then("Validated Lead should be created successfully")
	    public void validated_lead_should_be_created_successfully() throws InterruptedException {
	        
	    	waitUntilPageLoad();
			Thread.sleep(2000);
			leads.Refresh();
			waitUntilPageLoad();
			Thread.sleep(2000);
			String LeadNameAfterCreate=leads.listedLeads().getText();
			System.out.println("Provided Lead name to create: "+AddedLeadName);
			System.out.println("Listed Lead name after create: "+LeadNameAfterCreate);
			if (AddedLeadName.equalsIgnoreCase(LeadNameAfterCreate)) {
				Assert.assertTrue(true);
				logger.info("Create Lead test passed");
			} 

			else {
				Assert.assertTrue(false);
				logger.info("create Lead test failed");
			}
		 
		}
	    	
	 }

	
	
