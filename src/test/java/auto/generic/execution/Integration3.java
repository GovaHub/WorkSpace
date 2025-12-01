package auto.generic.execution;

import org.testng.Assert;
import org.testng.annotations.Test;

import auto.generic.BaseTest.BaseClass;
import auto.generic.ObjectRepositoryUtility.ContactsPage;

public class Integration3 extends BaseClass
{
	@Test
	public void SendEmailToContact() throws InterruptedException 
	{
		ContactsPage CP = new ContactsPage(driver);
		CP.sendEmailToContact();
		Assert.assertTrue(true);
	}
}
