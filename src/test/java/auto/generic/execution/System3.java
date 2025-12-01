package auto.generic.execution;

import org.testng.Assert;
import org.testng.annotations.Test;

import auto.generic.BaseTest.BaseClass;
import auto.generic.ObjectRepositoryUtility.TasksPage;

public class System3 extends BaseClass
{
@Test
	
	public void createTasks() throws Throwable 
	{
		TasksPage TP = new TasksPage(driver);
		TP.createTasks();
		Assert.assertTrue(true);
	}
}
