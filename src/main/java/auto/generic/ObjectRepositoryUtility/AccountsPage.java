package auto.generic.ObjectRepositoryUtility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountsPage {
WebDriver driver;

public AccountsPage(WebDriver driver) 
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

	@FindBy(xpath="//img[@class='avatar-img user-img']")
	private WebElement AccountIcon;
	
	@FindBy(xpath="//span[text()='Account Settings']")
	private WebElement AccountSettings;
	
	@FindBy(xpath="//a[@href='#admin-settings/users' and @class='nav-link active']")
	private WebElement Users;
	
	@FindBy(xpath="//a[@href='#admin-settings/user-add']")
	private WebElement AddUsers;
	
	@FindBy(xpath="//input[@placeholder='Name of the account']")
	private WebElement NameOfUser;
	
	@FindBy(id="user-email-settings")
	private WebElement UserEmail;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	private WebElement UserPassword;
	
	@FindBy(xpath="//select[@id='role-id']")
	private WebElement SelectRoleBtn;
	
	@FindBy(xpath="//option[text()='Team User']")
	private WebElement SelectRole;
	
	@FindBy(xpath="//button[@class='btn  btn-primary save user-save-button ms-1']/child::span[text()='Save']")
	private WebElement SaveBtn;

	public WebElement getAccountIcon() 
	{
		return AccountIcon;
	}

	public WebElement getAccountSettings() 
	{
		return AccountSettings;
	}

	public WebElement getUsers() 
	{
		return Users;
	}

	public WebElement getAddUsers() 
	{
		return AddUsers;
	}

	public WebElement getNameOfUser() 
	{
		return NameOfUser;
	}

	public WebElement getUserEmail() 
	{
		return UserEmail;
	}

	public WebElement getUserPassword()
	{
		return UserPassword;
	}

	public WebElement getSelectRoleBtn()
	{
		return SelectRoleBtn;
	}

	public WebElement getSelectRole() 
	{
		return SelectRole;
	}

	public WebElement getSaveBtn() 
	{
		return SaveBtn;
	}
	
	public void createUser() throws InterruptedException
	{
		AccountIcon.click();
		Thread.sleep(2000);
		AccountSettings.click();
		Thread.sleep(2000);
		Users.click();
		Thread.sleep(2000);
		AddUsers.click();
		Thread.sleep(2000);
		NameOfUser.sendKeys("Aditya");
		Thread.sleep(2000);
		UserEmail.sendKeys("aditya@gmail.com");
		Thread.sleep(4000);
		UserPassword.sendKeys("Password");
		Thread.sleep(2000);
		SelectRoleBtn.click();
		Thread.sleep(2000);
		SelectRole.click();
		Thread.sleep(2000);
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", SaveBtn);
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", SaveBtn);
//		Thread.sleep(2000);
//		SaveBtn.click();
		Thread.sleep(2000);
	}
}

