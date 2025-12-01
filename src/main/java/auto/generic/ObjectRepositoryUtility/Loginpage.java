package auto.generic.ObjectRepositoryUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import auto.generic.webdriverutility.WebDriverUtility;

public class Loginpage extends WebDriverUtility
{
WebDriver driver;  
	
	public Loginpage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//li[@class='nav-item nav-item-line']/child::a[@class='nav-link']")
	private WebElement HLoginBtn;
	
	@FindBy(xpath="//input[@type='email']")
	private WebElement EmailText;
	
	@FindBy(xpath="//input[@id='password-field']")
	private WebElement PasswordText;
	
	@FindBy(xpath="//div[@class='d-grid']/child::button[@type='submit']")
	private WebElement LoginBtn;
	
	@FindBy(xpath="//img[@class='avatar-img user-img']")
	private WebElement AccountIcon;
	
	@FindBy(xpath="//span[text()='Logout']")
	private WebElement LogoutBtn;
	
	public WebDriver getDriver() 
	{
		return driver;
	}

	public WebElement AccountIcon() 
	{
		return AccountIcon;
	}

	public WebElement getHLoginBtn() 
	{
		return HLoginBtn;
	}

	public WebElement getEmailText() 
	{
		return EmailText;
	}

	public WebElement getPasswordText() 
	{
		return PasswordText;
	}

	public WebElement getLoginBtn() 
	{
		return LoginBtn;
	}
	

	public WebElement getLogoutBtn() 
	{
		return LogoutBtn;
	}

	public void loginToApp(String url , String username, String password)
	{  
		waitForPageToLoad(driver);
		driver.get(url);
		driver.manage().window().maximize();
		HLoginBtn.click();
		WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(90));
		w.until(ExpectedConditions.visibilityOf(EmailText));
		EmailText.sendKeys(username);
		PasswordText.sendKeys(password);
		LoginBtn.click();
	}
	public void logoutFromApp() {
		AccountIcon.click();
		LogoutBtn.click();
	}
}
