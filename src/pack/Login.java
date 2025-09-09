package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login extends BaseCode{
	
	public static WebDriverWait wait;
    @Test
	public void login() {
    	System.out.println("hello");
		wait=new WebDriverWait(driver,10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='username']"))).sendKeys("joel20");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("Joel2025#*");
		wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//button[text()=' Login ']"))).click();
		 // Verify login was successful
        wait.until(ExpectedConditions.urlContains("dashboard"));
        
        //Title verification
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "OrangeHRM", "Title verification failed");

	}
}
