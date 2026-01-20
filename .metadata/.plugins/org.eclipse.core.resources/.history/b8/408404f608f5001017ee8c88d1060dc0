package TestCase;

import Browser.browser;
import Pages.Page1;

import Pages.Page2;
import Screenshot.capture;

public class BrowserTest {
	public static void main(String[] args) throws Exception {

		browser.openBrowser();
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");	
		capture.screenShot("Home Page");
		if(Page1.title().contains("Rediff.com"))
			 System.out.println("Title verification Pass"); 
		 else 
		     System.out.println("Title verification Fail");
		
		Page1.click("Create Account");
//		if(Page2.url().endsWith("FormName=user_details"))
//			 System.out.println("URL verification Pass"); 
//		 else 
//		     System.out.println("URL verification Fail");
		
		Page2.fullName("AalokTiwari");
		Page2.mailId("aalokisagoodboy");
		Page2.checkAvailability();
		if(Page2.message().equals("Yippie! The ID you've chosen is available."))
			 System.out.println("Id available Pass"); 
		 else 
		     System.out.println("Id available Fail");
		capture.screenShot("Message");
//		browser.closeBrowser();
		
		
	}

}
