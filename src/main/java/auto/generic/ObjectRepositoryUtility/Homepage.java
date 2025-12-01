package auto.generic.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

	public class Homepage 
	{
		WebDriver driver;  
	
	public Homepage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebDriver getDriver() 
	{
		return driver;
	}

	public WebElement getFormsdd() 
	{
		return Formsdd;
	}

	public WebElement getLandingpagesdd() 
	{
		return Landingpagesdd;
	}

	public WebElement getPlusbtn() 
	{
		return Plusbtn;
	}

	public WebElement getAddContact() 
	{
		return AddContact;
	}

	public WebElement getAddDeal() 
	{
		return AddDeal;
	}

	public WebElement getAddTask() 
	{
		return AddTask;
	}
	
	public WebElement getLogoutBtn() 
	{
		return LogoutBtn;
	}
@FindBy(xpath="(//a[text()=' Forms'])[2]")
private WebElement Formsdd;

@FindBy(xpath="//span[text()='Logout']")
private WebElement LogoutBtn;

@FindBy(xpath="(//a[@href='#landingpages'])[1]")
private WebElement Landingpagesdd;

@FindBy(xpath="(//span[@class='btn header-item btn-nav-icon'])[2]")
private WebElement Plusbtn;

@FindBy(xpath="//span[text()='Add Contact']")
private WebElement AddContact;

@FindBy(xpath="//span[text()='Add Deal']")
private WebElement AddDeal;

@FindBy(xpath="//span[text()='Add Task']")
private WebElement AddTask;

public void clickOnContact() 
{
	AddContact.click();
}
public void clickOnLandingPage() 
{
	Landingpagesdd.click();
}
public void clickOnForms() 
{
	Formsdd.click();
}
public void clickOnPlusBtn()
{
	Plusbtn.click();
}
}
