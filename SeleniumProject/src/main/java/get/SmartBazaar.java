package get;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SmartBazaar {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		
		driver.navigate().to("http://smartbazaar.co.uk");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement closePopUp= driver.findElement(By.xpath("//*[@id=\"brave_popup_40336__step__0\"]/div[1]/div[1]/div/div/div[1]/div/div"));
		closePopUp.click();
		
		
		
		
		
	}
}
