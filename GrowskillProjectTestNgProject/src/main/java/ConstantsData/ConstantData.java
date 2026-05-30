package ConstantsData;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConstantData {
	
	public static final String PROP_FILE_PATH = "src/main/java/Global.properties";

	public static final String EXCEL_DATA = "D:/TestDataTestNg.xlsx";
	
	public static final String FAIL_SCREENSHOT ="target/FailedScreenshot/" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy")) + "Test.png";
}
