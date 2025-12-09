package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this );
		
	}
	@FindBy(xpath="//input[@name='username']") WebElement username;
	@FindBy(xpath="//input[@name='password']") WebElement password;
	@FindBy(xpath="//button[text()='Sign In']") WebElement signin;
	@FindBy(xpath="//p[text()='Admin Users']") WebElement admin;
	@FindBy(xpath="//b[text()='7rmart supermarket']") WebElement titleText;
	
	
	public LoginPage enterUsernameField(String usernamevalue)
	{
		
		username.sendKeys(usernamevalue);
		return this;
	}
	public LoginPage enterPasswordKeys(String passwordvalue)
	{
		password.sendKeys(passwordvalue);
		return this;
	}
	public HomePage loginButtonPage()
	{
		signin.click();
		return new HomePage(driver);
	}
	public boolean isadminloggedin()
	{
		return admin.isDisplayed();
		
	}
	public String isSiteDisplayed()
	{
		 return titleText.getText();
	}
	
}