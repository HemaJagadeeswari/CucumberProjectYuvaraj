package objects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TestObjects {

	
	private WebDriver driver;
	
	public TestObjects(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);		
	}
	
//Google Page	
	@FindBy(id = "addr_validation_override_input_info")
	public static List<WebElement> AC_OverRideReason_Screen;
	
    @FindBy(xpath = "(//input[@name='keyword'])[2]")
	public WebElement searchTextField;
    
    @FindBy(xpath = "(//input[@name='keyword'])[2]//following-sibling::icon")
    public WebElement searchBtn;
    
    @FindBy(xpath = "(//a[text()='About'])[1]")
    public WebElement verifyHomeText;
    
    
  //Featured section  
    @FindBy(xpath = "//strong[text()='Featured']")
    public WebElement featuredSection;
    
    @FindBy(xpath = "//a[contains(@href,'solutions/automated-testing')]//following::span[text()='Agile development with end-to-end testing']")
    public WebElement elementAutTesting;
    
    @FindBy(xpath = "//nav[@class='primary']//a[text()='Try Parasoft']")
    public WebElement btn_tryParasoft;
      
  //Contact us
    @FindBy(xpath = "//nav[@class='primary']//a[text()='Contact Us']")
    public WebElement btn_ContactUs;
    
    @FindBy(xpath = "//input[@name='email']")
    public WebElement emailField;
    
    @FindBy(name = "firstname")
    public WebElement firstNameFd;
    
    @FindBy(name = "lastname")
    public WebElement lastNameFd;
    
    @FindBy(name = "company")
    public WebElement companyFd;
    
    @FindBy(name = "jobtitle")
    public WebElement jobtitleFd;
    
    @FindBy(xpath = "//select[@name='country']")
    public WebElement countryfd;
    
  
	
}
