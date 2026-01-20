package Pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Browser.browser;

public class Page1 extends browser{
	
	static Locators.Page1Objects page1obj;
	public static String title() {
		return driver.getTitle();
	}
	
	public static void click(String text) {
		Locators.Page1Objects page1obj=PageFactory.initElements(driver, Locators.Page1Objects.class);
		
		try {
			wait.until(ExpectedConditions.visibilityOf(page1obj.logo));
			List<WebElement> element=page1obj.link;
			for(int i=0;i<=element.size();i++) {
				if(element.get(i).getText().equalsIgnoreCase(text)) {
					element.get(i).click();
					break;
				}
			}
			
		}
		catch(Exception e){
			System.out.println("Error: "+e);
		}
	}
	
}
