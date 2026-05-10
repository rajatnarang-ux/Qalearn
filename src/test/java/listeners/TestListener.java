package listeners;

import org.testng.*;
import utils.*;

public class TestListener implements ITestListener {

    public void onTestFailure(ITestResult result)
    {

        System.out.println("Test Failed");
    }

    public void onTestSuccess(ITestResult result) {

        System.out.println("Test Passed");
    }
}