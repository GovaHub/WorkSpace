package auto.generic.execution;



import org.testng.Assert;
import org.testng.annotations.Test;

import auto.generic.BaseTest.BaseClass;
import auto.generic.ObjectRepositoryUtility.Homepage;

public class smoke extends BaseClass
{
	
	@Test
	public void AddingContact()
	{
		Homepage h = new Homepage(driver);
		h.clickOnPlusBtn();
		h.clickOnContact();
		Assert.assertTrue(true);
	}
	
	@Test
	public void landingPage()
	{
	Homepage h = new Homepage(driver);
	h.clickOnLandingPage();
	Assert.assertTrue(true);
	}

	@Test
	public void Formslist()
	{
	Homepage h = new Homepage(driver);
	h.clickOnForms() ;
	Assert.assertTrue(true);
	}


}
