package Browser;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertClass {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static Actions action;
	public static Select select;
	
	@Test
	public static void alert() throws Exception{
		
		   driver.findElement(By.name("proceed")).click();
	       Alert alert1 = driver.switchTo().alert();
	       String alertText1 = alert1.getText();
	       alert1.accept();
	
	       Assert.assertEquals(
	               alertText1,
	               "Please enter a valid user name"
	       );
	       Thread.sleep(2000);
	
	       driver.findElement(By.linkText("Forgot password?")).click();
	
	       
	       driver.findElement(By.name("next")).click();
	
	       Alert alert2 = driver.switchTo().alert();
	       String alertText2 = alert2.getText();
	       alert2.accept();
	
	       Assert.assertEquals(
	               alertText2,
	               "Please enter your login name"
	       );
		
		
	}
}
