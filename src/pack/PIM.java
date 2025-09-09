package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class PIM extends Login {
	
    @Test
	public void EmployeeDetail() {
    	
		
    	System.out.println("Entered into PIM");
		//click on PIM tab
		wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//span[text()='PIM']"))).click();
		
		//click add employee
		wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("/html/body/div/div[1]/div[1]/header/div[2]/nav/ul/li[3]"))).click();
		
		//enter first name

		 WebElement first=wait.until(ExpectedConditions.elementToBeClickable( By.
		  xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[1]/div[2]/input"))
           ); first.click(); first.sendKeys("Joel");
           
         //enter last name 
          WebElement last=wait.until(ExpectedConditions.elementToBeClickable( By.
        			  xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[3]/div[2]/input"))
        	           ); last.click(); last.sendKeys("Abraham");
 
         //enter employee id WebElement
          WebElement empid=wait.until(ExpectedConditions.elementToBeClickable(
           By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")));
           empid.click();
           empid.sendKeys("0001");
		 
		 //click add employee WebElement
		  WebElement addemp=wait.until(ExpectedConditions.elementToBeClickable(
		  By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]")));
		  addemp.click();
		 
		
	}
}
