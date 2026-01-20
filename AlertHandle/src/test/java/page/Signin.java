package page;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signin {
    public WebDriver driver;
    public Signin(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "login1")
    WebElement mail;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(name = "proceed")
    WebElement btn;

    @FindBy(linkText = "Forgot password?")
    WebElement forgot;

    public void clickForgot(){
        forgot.click();
    }
    public void clickSigin(){
        mail.clear();
        password.clear();
        btn.click();
    }
}
