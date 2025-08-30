package selenium;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class testListners implements ITestListener{
    @Override
    public void onTestSuccess(ITestResult result)
    {
        System.out.println("This lister will execute on every test success"+result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result)
    {
        System.out.println("This lister will execute on every test failure"+result.getName());
    }
}
