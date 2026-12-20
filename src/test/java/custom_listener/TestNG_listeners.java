package custom_listener;

public class TestNG_listeners implements org.testng.ITestListener {

    @Override
    public void onTestStart(org.testng.ITestResult result) {
        System.out.println("Test started: " + result.getName() + " in class: " + result.getTestClass().getName());
    }

    @Override
    public void onTestSuccess(org.testng.ITestResult result) {
        System.out.println("Test passed: " + result.getName() + " in class: " + result.getTestClass().getName());
    }

    @Override
    public void onTestFailure(org.testng.ITestResult result) {
        System.out.println("Test failed: " + result.getName() + " in class: " + result.getTestClass().getName());
    }

    @Override
    public void onTestSkipped(org.testng.ITestResult result) {
        System.out.println("Test skipped: " + result.getName() + " in class: " + result.getTestClass().getName());
    }

    @Override
    public void onStart(org.testng.ITestContext context) {
        System.out.println("Test suite started: " + context.getName());
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        System.out.println("Test suite finished: " + context.getName());
    }

}
