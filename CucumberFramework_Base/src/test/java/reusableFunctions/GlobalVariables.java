package reusableFunctions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;





public class GlobalVariables {
	
	
	public static WebDriver driver;
	public static WebElement uiElement;
	public static String gScenarioName;
	//public static HashMap<String, ArrayList<HashMap<String, String>>> testDataMap = new HashMap<>();
//	public static HashMap<String, ArrayList<String>> testDataMap = new HashMap<String, ArrayList<String>>();
	public static  HashMap<String, Set<Map.Entry<String, String>>> testDataHMap = new HashMap<>();
	public static  HashMap<String, String> testDataHMap_string = new HashMap<String, String>();
	
	public static HashMap<String, String> scoTDMap = new HashMap<>();
	

	//Report variables
	public static ExtentReports extReport;
	public static ExtentTest extTestLog;
	public static ThreadLocal<ExtentTest> scenThreadExtent = new ThreadLocal<>();
	
	

	
	
	
	
}
