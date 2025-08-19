package Utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import ConstantData.ConstantsDataPath;

public class FetchDataFromPropertyFile {
	static FileReader reader;
	public static Properties readDataFromProperty() {
		// we know exception will not come but to guard the method we have used try catch
		try {
			reader = new FileReader(ConstantsDataPath.POPFILEPATH);
		} 
		catch (FileNotFoundException e) 
		{
		}
		Properties prop  =new Properties();
		try {
			prop.load(reader);
		} 
		catch (IOException e) 
		{
		}
		return prop;
	}


}
