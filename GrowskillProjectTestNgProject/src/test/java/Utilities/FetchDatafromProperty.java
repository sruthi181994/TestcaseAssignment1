package Utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import ConstantsData.ConstantData;

public class FetchDatafromProperty {
	
	public static Properties getDatafromProperty() throws Exception {
	
	FileReader fr = new FileReader(ConstantData.PROP_FILE_PATH);
	Properties prop = new Properties();
	prop.load(fr);
	return prop;
	
	
	
	}
}
