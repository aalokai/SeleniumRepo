package get;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameTest {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("http://demo.guru99.com/selenium/deprecated.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement frame= driver.findElement(By.xpath("/html/frameset/frameset/frame[1]"));
		
		driver.switchTo().frame(frame);
		
		WebElement link= driver.findElement(By.xpath("/html/body/div[2]/ul/li[1]/a"));
		link.click();
		
		
		Thread.sleep(3000);
		
		driver.switchTo().defaultContent();
		
		
		
	}

}
