package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage

{
	public WebDriver driver;
public HomePage(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver,this );
	
}
		
		@FindBy(xpath="//img[@class='img-circle']") WebElement adminbutton;
		@FindBy(xpath="//i[@class='ace-icon fa fa-power-off']") WebElement logoutbutton;
		@FindBy(xpath="//p[text()='Admin Users']")WebElement adminuser;
		@FindBy(xpath="//p[normalize-space()='Admin Users']/ancestor::div[contains(@class,'small-box')]//a[contains(@class,'small-box-footer')]")WebElement moreinfo;
		@FindBy(xpath="//p[normalize-space()='Manage News']/ancestor::div[contains(@class,'small-box')]//a[contains(@class,'small-box-footer')]")WebElement managenewsmoreinfo;
		
		public HomePage adminbutton()
		{
			adminbutton.click();
			return this;
		}
		
		public LoginPage logout()
		{
			
			logoutbutton.click();
			return new LoginPage(driver);
			
		}
	
		
	}


