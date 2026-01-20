package get;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://m.rediff.com/");
        Thread.sleep(2000);
        driver.manage().window().maximize();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]")).click();
        Thread.sleep(2000);

        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("window.scrollBy(0,450)","");
        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div[2]/p/a[1]")).click();
        Thread.sleep(2000);
        String parenWindow = driver.getWindowHandle();
        Set<String> windows = driver.getWindowHandles();
        Thread.sleep(2000);
        Iterator<String> iterator = windows.iterator();
        while (iterator.hasNext()){
            String window = iterator.next();
            if (!parenWindow.equals(window)){
                driver.switchTo().window(window);
                driver.manage().window().maximize();
                driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/input")).click();
                break;
            }
        }
        Thread.sleep(2000);

        driver.quit();
    }
}
