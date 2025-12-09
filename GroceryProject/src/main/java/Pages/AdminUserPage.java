package Pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utilities.ExcelUtilities;
import utilities.pageUtility;
public class AdminUserPage {
	public WebDriver driver;
	pageUtility page = new pageUtility();
	public AdminUserPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this );
		
	}
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and text()='More info ']") WebElement adminuser;
	@FindBy(xpath="//h1[text()='Admin Users']") WebElement titleText;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger' ]") WebElement newuser;
	@FindBy(xpath="//input[@id='username' ]") WebElement newusername;
	@FindBy(xpath="//input[@id='password' ]") WebElement newpassword;
	@FindBy(xpath="//select[@id='user_type' ]") WebElement newusertype;
	@FindBy(xpath="//button[@name='Create']") WebElement savebutton;
	@FindBy(xpath="//h5[text()=' Alert!']") WebElement alerttext;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary' ]") WebElement search;
	@FindBy(xpath="//h4[text()='Search Admin Users']") WebElement searchingwindow;
	@FindBy(xpath="//input[@id='un' ]") WebElement usersearch;
	@FindBy(xpath="//select[@id='ut' ]") WebElement typesearch;
	@FindBy(xpath="//button[@name='Search']") WebElement searchbutton;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-warning' ]") WebElement refresh;
	public void adminuser()
	{
		
		adminuser.click();
	}
	public String isAdminpageDisplayed()
	{
		 return titleText.getText();
	}
	public void adduser()
	
	{
		newuser.click();
	}
	public void enterUserdetails(String usernamevalue,String password,String usertypevalue)
	{
		
		Select s1=new Select(newusertype);
		s1.selectByValue(usertypevalue);

    }
	public void save()
	{
		savebutton.click();
	}
	public String isSuccessfullyadded()
	{
		return alerttext.getText();
	}
	public void searchUser()
	{
		search.click();
		
	}
	public boolean isSearching()
	{
		return searchingwindow.isDisplayed();
	}
	public void enterSearchdetails(String usr,String usrtype)
	{
		usersearch.sendKeys(usr);
		Select s1=new Select(typesearch);
		s1.selectByValue(usrtype);
	}
	public void searchUserdetails()
	{
		searchbutton.click();
		
	}
	public void refreshUserlist()
	{
		refresh.click();
		
	}
	
	
	}
