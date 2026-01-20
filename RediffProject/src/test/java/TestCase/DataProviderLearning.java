package TestCase;


import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
public class DataProviderLearning {
	
	@DataProvider(name="login")
	public Object[][] loginData(){
		Object[][] login = {{"Apple","Apple123"},{"Banana","Banana123"},{"Cat","Cat123"}};
		return login;
	}
	
	@Test(dataProvider="login")
	public void Test(String userName,String password) {
		
		System.out.println("username : " + userName +"\n" + "password : " + password );
		
	}

}
