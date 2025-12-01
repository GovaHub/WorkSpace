package auto.generic.BaseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import auto.generic.ObjectRepositoryUtility.Homepage;
import auto.generic.ObjectRepositoryUtility.Loginpage;
import auto.generic.fileutility.ExcelUtility;
import auto.generic.fileutility.FileUtility;
import auto.generic.webdriverutility.UtilityClassObject;
import auto.generic.webdriverutility.WebDriverUtility;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public FileUtility FU=new FileUtility();
	public  ExcelUtility EU=new ExcelUtility();
	public WebDriverUtility WU=new WebDriverUtility();
	
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	public ExtentSparkReporter spark;
	
	@BeforeClass(groups = {"smokeTest","regressionTest"})
	public void configBC() throws Throwable {
		System.out.println("==Launch the BROWSER==");
	String BROWSER = FU.getDataFromPropertiesFile("browser");
		
	if (BROWSER.equals("chrome")) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	} else if (BROWSER.equals("firefox")) {
		WebDriverManager.firefoxdriver().setup();
		driver = new FirefoxDriver();
	} else if (BROWSER.equals("edge")) {
		driver = new EdgeDriver();
	} else {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}
	sdriver=driver;
	UtilityClassObject.setDriver(driver);
}

	@BeforeMethod(groups = {"smokeTest","regressionTest"})
	public void configBM() throws Throwable {
		System.out.println("==Login==");
		String USERNAME = FU.getDataFromPropertiesFile("email");
		String PASSWORD = FU.getDataFromPropertiesFile("password");
		String URL=FU.getDataFromPropertiesFile("url");
		
		Loginpage lp = new Loginpage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
	}
	@AfterClass(groups = {"smokeTest","regressionTest"})
	public void configAC() {
		System.out.println("==Close the BROWSER==");
		driver.quit();
	}
}

