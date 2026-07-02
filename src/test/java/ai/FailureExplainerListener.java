package ai;

import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.FileWriter;
import java.io.IOException;

// Chose the Failure Explainer over the Flaky Classifier because it gives
// immediate, per-failure actionable value without needing historical
// multi-run data. Used Google Gemini API (free tier, no billing required)
// as the LLM provider for this integration.
public class FailureExplainerListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String errorDetails = result.getThrowable() != null
                ? result.getThrowable().toString()
                : "Unknown failure";

        try {
            String explanation = LLMApiClient.explainFailure(testName, errorDetails);
            appendToReport(testName, errorDetails, explanation);
        } catch (Exception e) {
            System.err.println("Failure explainer call failed: " + e.getMessage());
        }
    }

    private void appendToReport(String testName, String error, String explanation) {
        try (FileWriter fw = new FileWriter("reports/failure-report.md", true)) {
            fw.write("## " + testName + "\n\n");
            fw.write("**Error:**\n```\n" + error + "\n```\n\n");
            fw.write("**Gemini's Explanation:**\n" + explanation + "\n\n---\n\n");
        } catch (IOException e) {
            System.err.println("Could not write failure report: " + e.getMessage());
        }
    }
}