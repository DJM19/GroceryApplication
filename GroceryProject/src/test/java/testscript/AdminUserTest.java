package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.AdminUserPage;
import Pages.LoginPage;
import automationcore.Base;
import utilities.Excelutiility;
import utilities.RandomDataUtitlities;

public class AdminUserTest extends Base{
	@Test
	
	public void verifyUserIsAbletoAddNewuser() throws IOException
	{
		
		String usernamevalue=Excelutiility.getStringData(0,0,"LoginPage");
		String passwordvalue=Excelutiility.getStringData(0,1,"LoginPage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsernameField(usernamevalue);	
		loginpage.enterPasswordKeys(passwordvalue);
		loginpage.loginButtonPage();
		AdminUserPage adminuserpage=new AdminUserPage(driver);
		adminuserpage.adminuser();
		adminuserpage.adduser();
		RandomDataUtitlities randomdatautitlities=new RandomDataUtitlities();
		String newusernamevalue=randomdatautitlities.randomUserNmae();
		String newpasswordvalue=randomdatautitlities.randomPassword();
		String newpusertype=Excelutiility.getStringData(2,2,"newUser");
		adminuserpage.enterUserdetails(newusernamevalue,newpasswordvalue,newpusertype);
		adminuserpage.save();
		String expectedresult="Alert!";
		String actualresult=adminuserpage.isSuccessfullyadded();
		Assert.assertEquals(actualresult,expectedresult,"Unable to add the user");
		

}
@Test
	
	public void verifyUserIsAbletoSearchUsers() throws IOException
	{
	String usernamevalue=Excelutiility.getStringData(0,0,"LoginPage");
	String passwordvalue=Excelutiility.getStringData(0,1,"LoginPage");
	LoginPage loginpage=new LoginPage(driver);
	loginpage.enterUsernameField(usernamevalue);	
	loginpage.enterPasswordKeys(passwordvalue);
	loginpage.loginButtonPage();
	AdminUserPage adminuserpage=new AdminUserPage(driver);
	adminuserpage.adminuser();
	adminuserpage.searchUser();
	Boolean searchUser=adminuserpage.isSearching();
	Assert.assertTrue(searchUser,"User is unable to searchUsers");
	String usernameSearch=Excelutiility.getStringData(0,0,"UserSearch");
	String usertypeSearch=Excelutiility.getStringData(0,1,"UserSearch");
	adminuserpage.enterSearchdetails(usernameSearch,usertypeSearch);
	adminuserpage.searchUserdetails();
	
	}
@Test

public void verifyUserIsAbletoRefresh() throws IOException
{
String usernamevalue=Excelutiility.getStringData(0,0,"LoginPage");
String passwordvalue=Excelutiility.getStringData(0,1,"LoginPage");
LoginPage loginpage=new LoginPage(driver);
loginpage.enterUsernameField(usernamevalue);	
loginpage.enterPasswordKeys(passwordvalue);
loginpage.loginButtonPage();
AdminUserPage adminuserpage=new AdminUserPage(driver);
adminuserpage.adminuser();
String expected="Admin Users";
String actual=adminuserpage.isAdminpageDisplayed();
Assert.assertEquals(actual,expected,"User unaleable to click on more info from admin");
adminuserpage.refreshUserlist();
}
}




