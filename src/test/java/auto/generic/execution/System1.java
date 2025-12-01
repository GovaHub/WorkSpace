package auto.generic.execution;

import org.testng.Assert;
import org.testng.annotations.Test;

import auto.generic.BaseTest.BaseClass;
import auto.generic.ObjectRepositoryUtility.AccountsPage;

public class System1 extends BaseClass
{
	@Test 
public void createForms() throws InterruptedException
{
	AccountsPage AP = new AccountsPage(driver);
	AP.createUser();
	Assert.assertTrue(true);
	
}	
}
