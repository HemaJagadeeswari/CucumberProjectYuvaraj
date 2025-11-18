package stepDefinitions;

import baseFiles.ConfigLoader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import reusableFunctions.Test;
import pages.TestPage;

public class TestDef {
	Test tsetFile;
	TestPage testPage;
	
	public TestDef(){
		testPage = new TestPage();
	}

	
	

	@Given("launch the web browser")
	public void launch_the_web_browser() {
//		  tsetFile = new Test();
//		  System.out.println("Testing cucumber");
//		  tsetFile.test1();
		
	}
	
	
	@Given("launch google Website")
	public void launch_google_website() {
	  testPage.launchTutorialPage();
	}

	@Given("enter and search the values")
	public void enter_and_search_the_values() throws Exception {
		 System.out.println("2nd Testing cucumber");
		 testPage.searchValues();		
	  
	}

	@Then("validate the results")
	public void validate_the_results() throws Exception {		
		 testPage.validateResults();
	}	
	
	
//ParaSoft Page	
	
	@Given("launch Para Website")
	public void launch_para_website() {
		  testPage.launchPage();
	}

	@Given("navigate to contact form")
	public void navigate_to_contact_form() throws Exception {
		testPage.navigate_to_contact();
	}

	@Then("enter the details {string}")
	public void enter_the_details(String ID) throws Exception {
		
		testPage.contactFormDetails(ID);

	}	
	
	@Given("navigate to section Featured")
	public void navigate_to_section_featured() throws Exception {
		testPage.NavigateToFeatureSec();
	}

	@Given("select Automated Testing options")
	public void select_automated_testing_options() throws Exception {
		testPage.NavigateToSubSection();

	}

	@When("Parasoft products section is selected")
	public void parasoft_products_section_is_selected() {

	}

	@When("filter the products {string}")
	public void filter_the_products(String string) {

	}

	@Then("select the product")
	public void select_the_product() {

	}
	
	

}
