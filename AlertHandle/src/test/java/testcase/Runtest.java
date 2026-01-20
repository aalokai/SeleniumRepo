package testcase;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import page.Forget;
import page.Signin;

public class Runtest {

    public WebDriver driver;

    @BeforeMethod
    public void startBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    @Test(priority = 1)
    public void testingLogin() {
        Signin page = new Signin(driver);
        page.clickSigin();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        Assert.assertTrue(alert.getText().contains("user name"));
        alert.accept();
    }

    @Test(priority = 2)
    public void testingForget() {
        Signin page = new Signin(driver);
        Forget fp = new Forget(driver);

        page.clickForgot();
        fp.clickNext();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        Assert.assertTrue(alert.getText().contains("enter your email ID"));
        alert.accept();
    }
}

