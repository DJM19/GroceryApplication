package Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	public WebDriver driver;
	public ManageNewsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this );
		
	}
	
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and text()='More info ']") WebElement manageNews;
	@FindBy(xpath="//h1[text()='Manage News']") WebElement titleText;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") WebElement addn;
	@FindBy(xpath="//textarea[@id='news']") WebElement textarea;
	@FindBy(xpath="//button[@name ='create']") WebElement saveButton;
	@FindBy(xpath="//h5[text() =' Alert!']") WebElement alert;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") WebElement searchButton;
	@FindBy(xpath="//h4[text()='Search Manage News']") WebElement searchpage;
	@FindBy(xpath="//input[@name='un']") WebElement searchtextbox;
	@FindBy(xpath="//button[@name='Search']") WebElement searchbuttontrigger;
	
     public void managenewsinfo()
     {
    	 manageNews.click();
     }
     public String isManageNewspageDisplayed()
 	{
 		 return titleText.getText();
 	}
     public void addnews()
     {
    	 addn.click();
     }
     public boolean istextAreaEnabled() {
    	 
    	 return textarea.isEnabled();
    	 
     }
     public void addNews(String news)
     {
    	textarea.sendKeys(news);
     }
     public void saveNews()
     {
    	 saveButton.click();
    	 
     }
     public String isNewsSuccessfullyadded()
     {
    	 return alert.getText();
     }
     public void searchNews()
     {
    	 searchButton.click();
    	 
     }
     public String isSearchNewspageDisplayed()
     {
    	 return searchpage.getText();
     }
     public void searchnewsWithTitle(String searchkey)
     {
    	 searchtextbox.sendKeys(searchkey);
    	 searchbuttontrigger.click();
     }
}
     
