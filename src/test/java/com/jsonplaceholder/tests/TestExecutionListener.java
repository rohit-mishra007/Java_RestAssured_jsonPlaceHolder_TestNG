package com.jsonplaceholder.tests;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener for test execution reporting
 */
public class TestExecutionListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Test Started: " + result.getTestClass().getRealClass().getSimpleName() 
                + "." + result.getMethod().getMethodName());
        System.out.println("Description: " + result.getMethod().getDescription());
        System.out.println("=".repeat(60));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✓ TEST PASSED: " + result.getMethod().getMethodName());
        System.out.println("  Duration: " + (result.getEndMillis() - result.getStartMillis()) + "ms\n");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("✗ TEST FAILED: " + result.getMethod().getMethodName());
        System.out.println("  Error: " + result.getThrowable().getMessage());
        System.out.println("  Duration: " + (result.getEndMillis() - result.getStartMillis()) + "ms\n");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⊘ TEST SKIPPED: " + result.getMethod().getMethodName() + "\n");
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n" + "#".repeat(60));
        System.out.println("# Test Suite Started: " + context.getName());
        System.out.println("#".repeat(60) + "\n");
    }

    @Override
    public void onFinish(ITestContext context) {
        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();
        
        System.out.println("\n" + "#".repeat(60));
        System.out.println("# Test Suite Finished: " + context.getName());
        System.out.println("# Total Tests: " + (passed + failed + skipped));
        System.out.println("# Passed: " + passed);
        System.out.println("# Failed: " + failed);
        System.out.println("# Skipped: " + skipped);
        System.out.println("#".repeat(60) + "\n");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not used
    }
}
