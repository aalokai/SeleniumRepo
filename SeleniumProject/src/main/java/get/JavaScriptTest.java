package get;

import java.awt.Desktop.Action;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptTest {
	public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();

        driver.get("http://the-internet.herokuapp.com/javascript_alerts");
        Thread.sleep(2000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
        Thread.sleep(2000);
        
        
        driver.switchTo().alert().sendKeys("Hello Prompt,,,,,,"); 
        
        Thread.sleep(1000);
        
        driver.switchTo().alert().accept();
        
        Thread.sleep(2000);
        
      
        
        
        Thread.sleep(2000);

        driver.quit();
	}
}
