package stepDefinitions;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.Map.Entry;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import baseFiles.ConfigLoader;
import baseFiles.ReportConfiguration;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import reusableFunctions.GlobalVariables;
import reusableFunctions.ReusableFunctions;

public class baseClass extends GlobalVariables{

	
	@BeforeAll
	public static void setDriver() throws Exception {

		 //Properties file
		ConfigLoader.loadConfig();
			
		//Reports
		ReportConfiguration.extentReportSetUp();

		//TestData
		String strTestDataPath = System.getProperty("user.dir") +"\\src\\test\\resources\\testData\\TestDataFile.xlsx";
		data(strTestDataPath,"Sheet1");
						
		//Driver
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Suppress Logging (for clean console)
		ReusableFunctions.cleanConsole();
		
	}
	
	
	@Before
	public void scenarioSetUp(Scenario scenario) throws Exception {
		
		//To initiate Reports for each scenario
		 extTestLog = extReport.createTest(scenario.getName());
		 scenThreadExtent.set(extTestLog);
	        
	        
		//To clear global hash map (scenario Test data) before each scenario
		scoTDMap.clear();
		gScenarioName="";
		
		//Scenario Name
		 System.out.println(scenario.getName());
		 gScenarioName = scenario.getName().toString();
		 
		//Feature Name 
		 System.out.println(scenario.getUri().toString());	 
		 String[] arrayFeatureNames = scenario.getUri().toString().split("/");
		 String strFeatureName = arrayFeatureNames[arrayFeatureNames.length-1];
		 strFeatureName = strFeatureName.replaceAll(".feature", "");
		 System.out.println(strFeatureName);
 
		 //To retrieve specific values based on scenario name & store it in Hashmap
		 scoTDMap = testDataFormat(gScenarioName);
		 
		 System.out.println(scoTDMap.get("IterationID"));
		 System.out.println(scoTDMap.get("FirstName"));
	}
	
	

	  
    @After
    public void afterScenario(Scenario scenarioData) {
        if (scenarioData.isFailed()) {
        	scenThreadExtent.get().fail("Scenario failed: " + scenarioData.getName());
        	
            // Optional: Add screenshot
        	TakesScreenshot ts = (TakesScreenshot)driver;
            String screenshot = ts.getScreenshotAs(OutputType.BASE64);//((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            ReportConfiguration.logErrorScreenshot("Scenario failed: " + scenarioData.getName(),screenshot);	            
        			 
        } else {
        	scenThreadExtent.get().pass(scenarioData.getName()+" -- Scenario passed");
        }
    }
    
    
	@AfterAll
	public static void afterAll() {
        if (extReport != null) {
        	extReport.flush();
        }
		
		driver.close();
		driver.quit();
	}
	
	
	
    //To get individual Scenario TestData
	public static HashMap<String, String> testDataFormat(String keyVal) throws Exception {
		      
		HashMap<String, String> combinedMap = new HashMap<>();

				
		//Option 1 --> Get entry set
		if (testDataHMap.containsKey(keyVal)){
		  for (Entry<String, String> entry : testDataHMap.get(keyVal)) {         
		    String key = entry.getKey();
		    String value = entry.getValue();
			if(!combinedMap.containsKey(key)) {
				combinedMap.put(key,value);
			}       
		  }
		}else {
			throw new Exception("Scenario '"+keyVal+"' is not available for TestData.");
		}
		  System.out.println(combinedMap);
        
//	  	//Option 2 --> Get entry set Split into entries
//			HashMap<String, String> comStringMap = new HashMap<>();
//	      String stringEntries = testDataHMap_string.get(val);    
//	      String[] entries = stringEntries.split(", ");
//	
//	      for (String entry : entries) {
//	          String[] keyValue = entry.split("=");
//	          String key = keyValue[0];
//	          String value = keyValue[1];
//	
//	  		if(!comStringMap.containsKey(key)) {
//	  			comStringMap.put(key,value);
//	  		}    		
//	          System.out.println("Key: " + key + ", Value: " + value);
//	      }System.out.println(comStringMap);      
                  
      return combinedMap;
	}
	

	//To Store TestData for all scenarios
	public static HashMap<String, Set<Entry<String, String>>> data(String filepath,String sheetName)
		{
			DataFormatter df = new DataFormatter();		
	
			try
			{
				FileInputStream fs = new FileInputStream(filepath);
				XSSFWorkbook workbook = new XSSFWorkbook(fs);
				XSSFSheet sheet = workbook.getSheet(sheetName);
				Row HeaderRow = sheet.getRow(0);
				String strHeaderKey = "";
				
				//currentRow.getPhysicalNumberOfCells() gives total no of columns without empty column cells
				
				for(int i=1;i<=sheet.getPhysicalNumberOfRows()-1;i++)
				{
					HashMap<String,String> currentHash = new HashMap<String,String>();
					Row currentRow = sheet.getRow(i);					
					for(int j=0;j<=HeaderRow.getPhysicalNumberOfCells()-1;j++)
					{	
						//Outer Hashmap Key
						strHeaderKey = currentRow.getCell(0)+"_"+currentRow.getCell(1);
						
						//Header Row value
						String strHeaderRow = HeaderRow.getCell(j).getStringCellValue();
												
						//Row values
						Cell currentCell = currentRow.getCell(j);										
						String Stringvalue = df.formatCellValue(currentCell);
						
						if(!Stringvalue.equals("")) {
							if(!currentHash .containsKey(strHeaderRow)) {	                	  
								currentHash.put(strHeaderRow, Stringvalue); }  
		               	 }           
	  			  	}
					
					//For Scenario which does not have any iteration ID, remove the null value at End.
					if(strHeaderKey.endsWith("_null")) {			
						String[] arrayKey1 = strHeaderKey.split("_null");
						strHeaderKey = arrayKey1[0];
					}					
					
					//Option 1 --> Store Set of entries 
					if(!testDataHMap .containsKey(strHeaderKey)) {														
						testDataHMap.put(strHeaderKey,currentHash.entrySet());
					}
					
					//Option 2 --> Getting the Set of entries in form of string
					System.out.println(currentHash.entrySet().toString());
					String valuesMap =currentHash.entrySet().toString();
					testDataHMap_string.put(strHeaderKey,valuesMap);										
				}
				fs.close();				
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
			return testDataHMap;
		}
	
	
	
}//Class
