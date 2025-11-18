package reusableFunctions;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseFiles.ReportConfiguration;
import stepDefinitions.baseClass;

public class ReusableFunctions extends baseClass{
	
	static ReportConfiguration ReportConfig;
//	public ReusableFunctions(WebElement element) {
//		uiElement =element;
//	}
	
	private WebDriver driver;
	
	
	public ReusableFunctions(){
		ReportConfig = new ReportConfiguration();
	}
	
	public ReusableFunctions(WebDriver driver){
		this.driver=driver;
	}
	
	
	
	public static void fn_enterValue(WebElement uiElement, String data) throws Exception{	
		//driver.manage().timeouts().implicitlyWait(500,TimeUnit.MILLISECONDS);
		try	{
			//waitForElementToBeClickable(uiElement);
			if (waitForvisibilityOf(uiElement)){
				uiElement.clear();
				uiElement.sendKeys(data);
				ReportConfig.logStep("Entered the value '"+data+"' in the Edit field box");
//			   Reports.stepInfo.put("details", "Entered the value ["+data+"] in the Edit field box");
			}
		}
		catch(Exception  e) {
			ReportConfig.logError("Step failed on webElement - "+uiElement.toString(), e);
            throw e; // rethrow to mark scenario as failed
//			String msg = "Unable to identify the object '"+stepInfo.get("ObjectRef")+"' to enter the value in editbox.";	
//			Reports.updateExceptionInfo(msg, e);		
		}
		
		finally {
//		    Reports.updateResults(Reports.stepInfo);			
		}
		
	} 
	
	
	
	
	
	public static void fn_click(WebElement uiElement) throws Exception{	
		//driver.manage().timeouts().implicitlyWait(500,TimeUnit.MILLISECONDS);
		try	{
			//waitForElementToBeClickable(uiElement);
			if (waitForvisibilityOf(uiElement)){
				uiElement.click();
				ReportConfig.logStep("Performed click operation on webElement - "+uiElement.toString());
//			   Reports.stepInfo.put("details", "Entered the value ["+data+"] in the Edit field box");
			}
		}
		catch(Exception  e) {
//			String msg = "Unable to identify the object '"+stepInfo.get("ObjectRef")+"' to enter the value in editbox.";	
//			Reports.updateExceptionInfo(msg, e);
			
			ReportConfig.logError("Step failed on webElement - "+uiElement.toString(), e);
            throw e; // rethrow to mark scenario as failed
            
		}
		
		finally {
//		    Reports.updateResults(Reports.stepInfo);			
		}
		
	} 	
	
	public static boolean fn_displayed(WebElement uiElement) throws Exception{
		boolean flag = false;
		try {	
			
			if (waitForvisibilityOf(uiElement)){	
				//Reports.stepInfo.put("details", "Element with object name '"+stepInfo.get("ObjectRef")+"' is displayed.");
				flag=true;
				ReportConfig.logStep("Element with object name '"+uiElement.toString()+"' is displayed.");
			}
		}
		catch(Exception e) {
			String msg = "Element with TestObject name is not displayed in the application.";
			ReportConfig.logError("Step failed on webElement - "+uiElement.toString(), e);
            throw e; // rethrow to mark scenario as failed
            
			//Reports.updateExceptionInfo(msg, e);
		}
		finally {
		  //  Reports.updateResults(Reports.stepInfo);	
			
		}
		return flag;
		
		
	}
	
	
	public static void fn_selectItem(WebElement uiElement,String strOption) throws Exception{
	try {

		if (waitForvisibilityOf(uiElement)){		
			new Select(uiElement).selectByValue(strOption);
			//stepInfo.put("details", "Selected item:"+strOption);	
			ReportConfig.logStep("List box value '"+strOption+"' is selected for webElement'"+uiElement.toString()+"'.");
			
		}
	}
	catch(Exception  e) {
		ReportConfig.logError("Step failed on webElement - "+uiElement.toString(), e);
        throw e; // rethrow to mark scenario as failed
		//String msg = "Unable to Select value "+strOption+" for the object '"+stepInfo.get("ObjectRef")+"'";	
		//Reports.updateExceptionInfo(msg, e);		
	}
	
	finally {
	    //Reports.updateResults(Reports.stepInfo);			
	}
	
	}
	
	public static boolean waitForvisibilityOf(WebElement uiElement)
	{ 
		try {
	        // WebDriverWait (inherits from FluentWait) customized
	        WebDriverWait wait = new WebDriverWait(GlobalVariables.driver, Duration.ofSeconds(20));
	        wait.pollingEvery(Duration.ofSeconds(2));  // FluentWait style polling
	        wait.ignoring(NoSuchElementException.class); // FluentWait style exception handlin
	        wait.until(ExpectedConditions.visibilityOf(uiElement));
	        return true;
		}  
		catch (Exception e) {
            System.out.println("Element not visible in time: " + e.getMessage());
            return false;
        }
	}
	
	public static void cleanConsole() {
		//Suppress Logging (for clean console)
		System.setProperty("webdriver.chrome.silentOutput", "true");
		java.util.logging.Logger.getLogger("org.openqa.selenium.remote").setLevel(Level.OFF);
		
	}
	

}//Class
