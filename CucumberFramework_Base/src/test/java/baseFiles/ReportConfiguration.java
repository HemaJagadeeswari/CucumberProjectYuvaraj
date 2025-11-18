package baseFiles;

import java.io.File;
import java.text.SimpleDateFormat;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import stepDefinitions.baseClass;

public class ReportConfiguration extends baseClass{

	
	
	public static void extentReportSetUp()throws Exception
	{
		try
		{			    
			long millis  = System.currentTimeMillis();
			String timeStamp = new SimpleDateFormat("MM-dd-YYYY  HH.mm.ss").format(new java.util.Date(millis));
				
			// Create the Spark Reporter
			String strPath = System.getProperty("user.dir")+"\\src\\test\\resources\\Reports\\ExecutionReport.html";
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(strPath);
			
			// Set config using the config() method
			sparkReporter.config().setDocumentTitle("Automation Report");
			sparkReporter.config().setReportName("Regression Suite");
			sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
	        
			// Get ExtentReports instance
			extReport = new ExtentReports();
			extReport.attachReporter(sparkReporter);

		}
		catch(Exception e)
		{
			System.out.println("Exception");
			e.printStackTrace();
		}
	}
	
	
	// Logging message
    public static void logStep(String message) {
    	scenThreadExtent.get().info(message);
    }

    //Logging errors
    public static void logError(String message, Throwable t) {
    	scenThreadExtent.get().fail(message).fail(t);
    }
    
    //Logging errors with screenshots
    public static void logErrorScreenshot(String message, String base64Screenshot) {
    	scenThreadExtent.get().fail(message, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
    }	
	
	
	
	
	
}//Class
