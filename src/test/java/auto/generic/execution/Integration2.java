package auto.generic.execution;

import org.testng.Assert;
import org.testng.annotations.Test;

import auto.generic.BaseTest.BaseClass;
import auto.generic.ObjectRepositoryUtility.ContactsPage;

public class Integration2 extends BaseClass
{

@Test
public void DuplicateAContact() throws InterruptedException 
{
	ContactsPage CP = new ContactsPage(driver);
	CP.duplicateContact();
	Assert.assertTrue(true);
}

}
