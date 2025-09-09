package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BaseCode {
    public static WebDriver driver;
	@BeforeTest
	public void setup(){    
		
	    System.setProperty("webdriver.gecko.driver","C:\\Selenium\\geckodriver-v0.32.0-win64 (1)\\geckodriver.exe");
	    driver=new FirefoxDriver();
	    driver.get("http://localhost/orangehrm/orangehrm-5.7/orangehrm-5.7/web/index.php/auth/login");//opening up orangehrm site
	    driver.manage().window().maximize();
	    
	}
	
	   @AfterTest
	    public void closeBrowser() {
				driver.close();
			}
}
