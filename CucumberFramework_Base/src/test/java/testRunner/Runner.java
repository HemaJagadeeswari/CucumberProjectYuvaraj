package testRunner;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import reusableFunctions.GlobalVariables;
import stepDefinitions.baseClass;




@CucumberOptions(
		features="src\\test\\resources\\features",		
		glue="stepDefinitions",
		tags ="@SmokeTest",							
	    plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
	    monochrome = true
		
		)



public class Runner extends AbstractTestNGCucumberTests{
	

}
