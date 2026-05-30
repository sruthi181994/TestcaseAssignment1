package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyser implements IRetryAnalyzer {

	
	private int count=0;
	private static final int maxCount=0;
	@Override
	public boolean retry(ITestResult result) {
		
		if(!result.isSuccess())
		{
			if(count<maxCount)
			{
			count++;
			return true;
		}
		}
		
	
		
		
		return false;
	}

}
