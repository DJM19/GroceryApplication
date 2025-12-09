package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.ManageNewsPage;
import automationcore.Base;
import utilities.Excelutiility;

public class ManageNewsTest extends Base {
	
@Test
	
	public void verifyUserIsAbletoAddNews() throws IOException
	{
		
		String usernamevalue=Excelutiility.getStringData(0,0,"LoginPage");
		String passwordvalue=Excelutiility.getStringData(0,1,"LoginPage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsernameField(usernamevalue);	
		loginpage.enterPasswordKeys(passwordvalue);
		loginpage.loginButtonPage();
		ManageNewsPage managenewspage=new ManageNewsPage(driver);
		managenewspage.managenewsinfo();
		managenewspage.addnews();
		String news=Excelutiility.getStringData(3,0,"News");
		managenewspage.addNews(news);
		managenewspage.saveNews();
		String expectedresult="Alert!";
		String actualresult=managenewspage.isNewsSuccessfullyadded();
		System.out.println(actualresult);
		Assert.assertEquals(actualresult,expectedresult,"Unable to add the news");
		
	}
@Test

public void verifyUserIsAbletoSearchNews() throws IOException
{
	String usernamevalue=Excelutiility.getStringData(0,0,"LoginPage");
	String passwordvalue=Excelutiility.getStringData(0,1,"LoginPage");
	LoginPage loginpage=new LoginPage(driver);
	loginpage.enterUsernameField(usernamevalue);	
	loginpage.enterPasswordKeys(passwordvalue);
	loginpage.loginButtonPage();
	ManageNewsPage managenewspage=new ManageNewsPage(driver);
	managenewspage.managenewsinfo();
	managenewspage.searchNews();
	String expectedtext="Search Manage News";
	String actualtext=managenewspage.isSearchNewspageDisplayed();
	Assert.assertEquals(actualtext,expectedtext,"User unaleable to click searchnews");
	String searchkey=Excelutiility.getStringData(0,0,"SearchNews");
	managenewspage.searchnewsWithTitle(searchkey);
}
}

