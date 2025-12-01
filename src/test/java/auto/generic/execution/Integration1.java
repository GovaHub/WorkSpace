package auto.generic.execution;

import org.testng.Assert;
import org.testng.annotations.Test;

import auto.generic.BaseTest.BaseClass;
import auto.generic.ObjectRepositoryUtility.ContactsPage;

public class Integration1 extends BaseClass
{
@Test
public void editContact() throws InterruptedException 
{
	ContactsPage CP = new ContactsPage(driver);
	CP.clickOnContactsDD() ;
	
	Assert.assertTrue(true);
}

}
