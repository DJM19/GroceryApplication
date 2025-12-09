package testscript;
import automationcore.Base;
import constants.Constants;
import retry.Retry;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Pages.HomePage;
import Pages.LoginPage;

import utilities.Excelutiility;

public class LoginTest extends Base
{
	HomePage home;
	
	@Test (priority=1,description="verifing User is able to Login WithValidCredentials",groups= {"smoke"})
		
	public void verifyUserLoginWithValidCredentials() throws IOException
	{
		
		String usernamevalue=Excelutiility.getStringData(0,0,"LoginPage");
		String passwordvalue=Excelutiility.getStringData(0,1,"LoginPage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsernameField(usernamevalue).enterPasswordKeys(passwordvalue);
		home=loginpage.loginButtonPage();
		Boolean adminDisplayed=loginpage.isadminloggedin();
		Assert.assertTrue(adminDisplayed,Constants.VALIDCREDENTIALERROR);
	}
	
	@Test (priority=2,description="verifing User is able to Login With inValid username")
	public void verifyUserLoginWithInValidUsername() throws IOException
	{
		String usernamevalue=Excelutiility.getStringData(1, 0,"LoginPage");
		String passwordvalue=Excelutiility.getStringData(1, 1, "LoginPage") ;
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsernameField(usernamevalue).enterPasswordKeys(passwordvalue).loginButtonPage();
		String expected="7rmart supermarket";
		String actual=loginpage.isSiteDisplayed();
		Assert.assertEquals(actual,expected,Constants.INVALIDCREDENTIALS);
		
		
	}
	@Test (priority=3,retryAnalyzer=retry.Retry.class,description="verifing User is able to Login With inValid password")
	public void verifyUserLoginWithInValidPassword() throws IOException
	{
		String usernamevalue = Excelutiility.getStringData(20, 0, "LoginPage");
		String passwordvalue = Excelutiility.getStringData(2, 1, "LoginPage") ;
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsernameField(usernamevalue).enterPasswordKeys(passwordvalue).loginButtonPage();
		String expected="7rmart supermarket";
		String actual=loginpage.isSiteDisplayed();
		Assert.assertEquals(actual,expected,Constants.INVALIDCREDENTIALS);
		
		
		
		
		
	}
	@Test (priority=4,description="verifing User is able to Login With inValid Credentials",groups= {"smoke"},dataProvider="loginProvider")
	public void verifyUserLoginWithInValidUsernamePassword(String usernamevalue,String passwordvalue ) throws IOException
	{
		//String usernamevalue=Excelutiility.getStringData(3, 0, "LoginPage");
		//String passwordvalue=Excelutiility.getStringData(3, 1, "LoginPage") ;
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsernameField(usernamevalue).enterPasswordKeys(passwordvalue).loginButtonPage();
		String expected="7rmart supermarket";
		String actual=loginpage.isSiteDisplayed();
		Assert.assertEquals(actual,expected,Constants.INVALIDCREDENTIALS);
		
		
		
		
	}
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

	return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
	// new Object[] {ExcelUtility.getStringData(3,
	// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
	};
	}
	
}
	