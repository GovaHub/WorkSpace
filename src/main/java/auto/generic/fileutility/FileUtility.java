package auto.generic.fileutility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility 
{
	public String getDataFromPropertiesFile(String Key) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./commonData/commomdata.Properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		String data = pobj.getProperty(Key);
		return data;
	}

}
