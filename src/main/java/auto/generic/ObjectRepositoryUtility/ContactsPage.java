package auto.generic.ObjectRepositoryUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactsPage 
{
	WebDriver driver;
	
	public ContactsPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "(//li[@class='nav-item dropdown parent'])[1]")
	private WebElement ContactsDD;
	
	@FindBy(xpath = "//a[@class='dropdown-item ' and @href='#list/0/subscribers']")
	private WebElement ContactsDDitem;
	
	@FindBy(xpath = "(//*[name()='svg']//*[name()='g']//*[name()='circle'])[6]")
	private WebElement OptionsOfContact;
	
	@FindBy(xpath="(//a[@href='#' and @class='dropdown-item edit-subscriber'])[1]")
	private WebElement EditContacts;
	
	@FindBy(xpath="//input[@property-name='last_name']")
	private WebElement Lastname;
	
	@FindBy(xpath="//span[text()='Submit']")
	private WebElement SubmitBtn;
	
	@FindBy(xpath="(//span[text()='Duplicate'])[position()=1]")
	private WebElement DuplicateContact;
	
	@FindBy(xpath="(//a[@title=\'Email\'])[position()=1]")
	private WebElement EmailOption;
	
	@FindBy (xpath = "//div[@class='emojionearea-editor']")
	private WebElement EmailSubject;
	
	@FindBy(xpath="//button[@class='btn btn-primary send-now submit-loading']")
	private WebElement SendNowBtn;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getContactsDD() {
		return ContactsDD;
	}

	public WebElement getContactsDDitem() {
		return ContactsDDitem;
	}

	public WebElement getOptionsOfContact() {
		return OptionsOfContact;
	}

	public WebElement getEditContacts() {
		return EditContacts;
	}

	public WebElement getLastname() {
		return Lastname;
	}

	public WebElement getSubmitBtn() {
		return SubmitBtn;
	}
	
	
	public WebElement getDuplicateContact()
	{
		return DuplicateContact;
	}
	
	public WebElement getEmailOption() {
		return EmailOption;
	}

	public WebElement getEmailSubject() {
		return EmailSubject;
	}

	public WebElement getSendNowBtn() {
		return SendNowBtn;
	}

	public void clickOnContactsDD() throws InterruptedException 
	{
		ContactsDD.click();
		Thread.sleep(2000);
		ContactsDDitem.click();
		Thread.sleep(2000);
		OptionsOfContact.click();
		Thread.sleep(2000);
		EditContacts.click();
		Lastname.sendKeys("Jairam");
		SubmitBtn.click();
	}
	
	public void duplicateContact() throws InterruptedException
	{
		ContactsDD.click();
		Thread.sleep(2000);
		ContactsDDitem.click();
		Thread.sleep(2000);
		OptionsOfContact.click();
		Thread.sleep(2000);
		DuplicateContact.click();
		Thread.sleep(2000);
	}
	
	public void sendEmailToContact() throws InterruptedException
	{
		ContactsDD.click();
		Thread.sleep(2000);
		ContactsDDitem.click();
		Thread.sleep(2000);
		OptionsOfContact.click();
		Thread.sleep(2000);
		EmailOption.click();
		Thread.sleep(5000);
		EmailSubject.sendKeys("Hello,Greetings of the Day");
		Thread.sleep(2000);
		SendNowBtn.click();
	}
}
