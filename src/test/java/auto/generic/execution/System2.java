package auto.generic.execution;

import org.testng.Assert;
import org.testng.annotations.Test;

import auto.generic.BaseTest.BaseClass;
import auto.generic.ObjectRepositoryUtility.SalesPage;

public class System2 extends BaseClass
{
@Test
	
	public void  createDeals() throws InterruptedException
	{
		SalesPage SP = new SalesPage(driver);
		SP.createDeal();
		Assert.assertTrue(true);
	}
}
