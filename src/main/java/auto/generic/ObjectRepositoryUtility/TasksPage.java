package auto.generic.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TasksPage 
{
WebDriver driver;  
	
	public TasksPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@id='dropdownMenuLink']")
	private WebElement MenuDD;
	
	@FindBy(xpath="//span[text()='Sales']")
	private WebElement SalesMenu;
	
	@FindBy(xpath="//a[@href='#tasks' and @class='nav-link']")
	private WebElement Tasks;
	
	@FindBy(xpath="//a[@class='btn btn-primary btn-sm']")
	private WebElement CreateTaskBtn;
	
	@FindBy(xpath="//input[@placeholder='Task name']")
	private WebElement TaskName;
	
	@FindBy(xpath="//input[@placeholder='Due Date']")
	private WebElement DueDate;
	
	@FindBy(xpath="//button[@class='btn btn-primary save']")
	private WebElement SaveBtn;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getMenuDD() {
		return MenuDD;
	}

	public WebElement getSalesMenu() {
		return SalesMenu;
	}

	public WebElement getTasks() {
		return Tasks;
	}

	public WebElement getCreateTaskBtn() {
		return CreateTaskBtn;
	}

	public WebElement getTaskName() {
		return TaskName;
	}

	public WebElement getDueDate() {
		return DueDate;
	}

	public WebElement getSaveBtn() {
		return SaveBtn;
	}

	public void createTasks() throws Throwable 
	{
		MenuDD.click();
		Thread.sleep(2000);
		SalesMenu.click();
		Thread.sleep(2000);
		Tasks.click();
		Thread.sleep(2000);
		CreateTaskBtn.click();
		Thread.sleep(2000);
		TaskName.sendKeys("Training");
		Thread.sleep(2000);
		DueDate.click();
		Thread.sleep(2000);
		SaveBtn.click();
		Thread.sleep(2000);
	}
}

