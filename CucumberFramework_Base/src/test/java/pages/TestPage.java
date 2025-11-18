package pages;


import baseFiles.ConfigLoader;
import objects.TestObjects;
import reusableFunctions.ReusableFunctions;
import stepDefinitions.baseClass;
 

public class TestPage extends baseClass{
	
	TestObjects testObj;
	ReusableFunctions reFunctions;
	//baseClass baseclassObj;
	
	
	public TestPage(){
		
		//baseclassObj=new baseClass();		
		testObj = new TestObjects(driver);
		reFunctions = new ReusableFunctions(driver);
	}
	
	
	public void launchTutorialPage() {
		
		String baseUrl = scoTDMap.get("baseURL");
		driver.get(baseUrl);
	}
	
	public void launchPage() {
		
		String baseUrl = ConfigLoader.getProperty("baseUrl");
		driver.get(baseUrl);
	}

	
	public void searchValues() throws Exception {		
		String strVal = scoTDMap.get("searchVal");
		ReusableFunctions.fn_enterValue(testObj.searchTextField,strVal);	
		ReusableFunctions.fn_click(testObj.searchBtn);
		//testObj.searchTextField.sendKeys("India");
	}
	
	
	public void validateResults() throws Exception {
		ReusableFunctions.fn_displayed(testObj.verifyHomeText);
		//testObj.verifyHomeText.click();
	}
	
	public void navigate_to_contact() throws Exception {
		
		ReusableFunctions.fn_click(testObj.btn_ContactUs);

	}
	
	
	public void contactFormDetails(String ID) throws Exception {
		String strEmail = scoTDMap.get("EmailID");
		String strFirstName = scoTDMap.get("FirstName");
		String strLastName = scoTDMap.get("LastName");
		String strComapny = scoTDMap.get("Company");
		String strJobTitle = scoTDMap.get("JobTitle");
		String strCountry = scoTDMap.get("Country");
		
		
		 
		ReusableFunctions.fn_enterValue(testObj.emailField,strEmail);
		ReusableFunctions.fn_enterValue(testObj.firstNameFd,strFirstName);
		ReusableFunctions.fn_enterValue(testObj.lastNameFd,strLastName);
		ReusableFunctions.fn_enterValue(testObj.companyFd,strComapny);
		ReusableFunctions.fn_enterValue(testObj.jobtitleFd,strJobTitle);
		ReusableFunctions.fn_selectItem(testObj.countryfd,strCountry);
		

	}


	public void NavigateToFeatureSec() throws Exception {
		ReusableFunctions.fn_click(testObj.featuredSection);
		
	}	
	
	public void NavigateToSubSection() throws Exception {
		ReusableFunctions.fn_click(testObj.elementAutTesting);
		System.out.println(scoTDMap.get("TypeSearch"));
		
	}
	
	
}//Class
