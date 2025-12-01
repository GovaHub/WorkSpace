package auto.generic.ObjectRepositoryUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SalesPage 
{
WebDriver driver;  
	
	public SalesPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[@id='dropdownMenuLink']")
	private WebElement MenuDD;
	
	@FindBy(xpath="//span[text()='Sales']")
	private WebElement SalesMenu;
	
	@FindBy(xpath="//a[@href='#deals' and @class='nav-link']")
	private WebElement Deals;
	
	@FindBy(xpath="(//a[@onclick='Engage_Hub_Deal_Router_Utils.createDeal();'])[position()=2]")
	private WebElement CreateDealBtn;
	
	@FindBy(xpath="//input[@placeholder='Deal Name']")
	private WebElement DealName;
	
	@FindBy(xpath="//input[@placeholder='Deal Amount']")
	private WebElement DealAmount;
	
	
	@FindBy(xpath="//button[text()='Save' and @class='btn btn-primary save']")
	private WebElement SaveBtn;
	
	
	@FindBy(xpath="//a[@href='#calendar']")
	private WebElement Calender;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getMenuDD() {
		return MenuDD;
	}

	public WebElement getSalesMenu() {
		return SalesMenu;
	}

	public WebElement getDeals() {
		return Deals;
	}

	public WebElement getCreateDealBtn() {
		return CreateDealBtn;
	}

	public WebElement getDealName() {
		return DealName;
	}

	public WebElement getDealAmount() {
		return DealAmount;
	}

	public WebElement getSaveBtn() {
		return SaveBtn;
	}

	public WebElement getCalender() {
		return Calender;
	}
	
	public void createDeal() throws InterruptedException 
	{
		MenuDD.click();
		Thread.sleep(2000);
		SalesMenu.click();
		Thread.sleep(2000);
		Deals.click();
		Thread.sleep(2000);
		CreateDealBtn.click();
		Thread.sleep(2000);
		DealName.sendKeys("Aadi Consignment");
		Thread.sleep(2000);
		DealAmount.sendKeys("93500");
		Thread.sleep(5000);
		SaveBtn.click();
		Thread.sleep(2000);
		Deals.click();
		Thread.sleep(10000);
	}
}
