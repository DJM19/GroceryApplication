package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.HomePage;
import Pages.LoginPage;
//import Pages.LoginPage;
import automationcore.Base;
import constants.Constants;
import utilities.Excelutiility;

public class HomeTest extends Base {
	@Test
	public void verifyUserSuccessfully() throws IOException
	{
		
		String usernamevalue=Excelutiility.getStringData(0,0,"LoginPage");
		String passwordvalue=Excelutiility.getStringData(0,1,"LoginPage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsernameField(usernamevalue);	
		loginpage.enterPasswordKeys(passwordvalue);
		loginpage.loginButtonPage();
		HomePage homepage=new HomePage(driver);
		homepage.adminbutton();
		homepage.logout();
		String expected="7rmart supermarket";
		String actual=loginpage.isSiteDisplayed();
		Assert.assertEquals(actual,expected,Constants.UNABLETOLOGOUTERROR);
		
		
		
	}

}
