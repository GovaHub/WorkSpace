package auto.generic.ObjectRepositoryUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FormsPage
{
WebDriver driver;
	
	public FormsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@href='#lead-grabbers' and text()=' Forms' and @class=\"nav-link\"]")
	private WebElement formsDD;
	
	@FindBy(xpath = "//a[text()='Create Form']")
	private WebElement createFormBtn;
	
	@FindBy(xpath = "(//span[@class='fw-semibold fs-15 text-muted'])[position()=1]")
	private WebElement embedForm;
	
	@FindBy(xpath = "(//a[@class='btn btn-success btn-xl edit-lp-designer'])[position()=3]")
	private WebElement chooseForm;
	
	@FindBy(xpath = "//a[text()='Save' and @class='btn btn-primary px-3']")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//input[@class='form-name-input form-control']")
	private WebElement formNameTextField;
	
	@FindBy(xpath = "//button[@id='__BVID__222__BV_toggle_']")
	private WebElement saveDD;
	
	@FindBy(xpath = "//a[text()='Save & Exit']")
	private WebElement saveNexit;
	
	@FindBy(xpath = "(//div[@class='badge badge-light-aqua mb-1'])[position()=1]")
	private WebElement viewEmbededForm;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getFormsDD() {
		return formsDD;
	}

	public WebElement getCreateFormBtn() {
		return createFormBtn;
	}

	public WebElement getEmbedForm() {
		return embedForm;
	}

	public WebElement getChooseForm() {
		return chooseForm;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getFormNameTextField() {
		return formNameTextField;
	}

	public WebElement getSaveDD() {
		return saveDD;
	}

	public WebElement getSaveNexit() {
		return saveNexit;
	}

	public WebElement getViewEmbededForm() {
		return viewEmbededForm;
	}
	
	public void createForm() throws InterruptedException
	{
		formsDD.click();
		Thread.sleep(2000);
		createFormBtn.click();
		Thread.sleep(2000);
		embedForm.click();
		Thread.sleep(2000);
		chooseForm.click();
		//Thread.sleep(3000);
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
		  //  saveBtn));
		//element.click();
		//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);
		Thread.sleep(2000);
		formNameTextField.clear();
		Thread.sleep(2000);
		formNameTextField.sendKeys("Registration");
		Thread.sleep(2000);
		saveDD.click();
		Thread.sleep(2000);
		saveNexit.click();
		Thread.sleep(2000);
		viewEmbededForm.click();
		Thread.sleep(2000);
	}
}
