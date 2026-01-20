import org.openqa.selenium.OutputType;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.ITestListener;
import org.testng.ITestContext;


import com.crm.FileUtility.GenerateDynamicdata;

public class WithScreenShot extends HomePageBaseOrang implements ITestListener{
	@Override
	public void onTestStart(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name +"is onTestStart",true);
	}

	@Override
	public void onTestSuccess(ITestResult result){
		String name = result.getMethod().getMethodName();
		Reporter.log(name+"is onTestSuccess",true);
		
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+"is onTestFailure",true);
		String dynamicName =GenerateDynamicdata.nameWithDateAndTime(name);
		TakesScreenshot ts = (TakesScreenshot)driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to=new File(".C:\\Users\\takra\\eclipse-workspace\\OrangeHrm\\src\\test\\resources\\ScreenShot\\"+dynamicName+".png");
		
		try {
			FileHandler.copy(from,to);
		}  catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	@Override 
	
	public void onTestSkipped(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name+"is onTestSkipped",true);
		}
	
	@Override
	
	public void onStart(ITestContext context) {
		Reporter.log("onStart",true);
	}
	
	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish",true);
	}
	
}

