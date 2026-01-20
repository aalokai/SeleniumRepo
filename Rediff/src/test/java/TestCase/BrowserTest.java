package TestCase;


import Browser.loginBrowser;
import Browser.AlertClass;
public class BrowserTest {
	public static void main(String[] args) throws Exception {
		loginBrowser.openBrowser();
		loginBrowser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		AlertClass.alert();
        loginBrowser.closeBrowser();
	}
}
	