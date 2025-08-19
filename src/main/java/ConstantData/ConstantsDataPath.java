package ConstantData;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ConstantsDataPath {
	
	//for better memory management and for less execution time we used like this
	public final static  String POPFILEPATH="src\\main\\java\\Global.properties";
    static String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    public final static String EXCELPATH="src\\main\\java\\TestData\\FetchDataFile.xlsx";
    public final static String WriteFilePath="src\\main\\java\\TestData\\WriteDataFile.xlsx";;
    public static final  String EXTENTREPORTPATH="Reports\\ExtentReport_"+timestamp+"_.html";
    public static final  String SCREENSHOT_PATH="src\\test\\java\\output\\test1_"+timestamp+"_.png";

}
