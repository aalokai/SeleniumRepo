package Locators;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Browser.browser;

public class Page1Objects extends browser {
	
	
	@FindBy(xpath="/html/body/div[1]/div/div[2]")
	public WebElement logo;
	
	@FindBy(tagName="a")
	public List<WebElement> link;
	
	
	
}
