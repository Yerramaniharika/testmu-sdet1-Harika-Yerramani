package ai;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class FailureExplainerListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Failure explanation placeholder for: " + result.getName());
    }
}
