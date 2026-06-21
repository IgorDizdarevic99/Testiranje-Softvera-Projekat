package utils;

import base.BaseTest;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class TestListener implements AfterTestExecutionCallback{

    @Override
    public void afterTestExecution(ExtensionContext context){
        boolean testFailed = context.getExecutionException().isPresent();

        if (testFailed)
            ((BaseTest) context.getRequiredTestInstance())
                .attachScreenshot(
                "Test_Failure_" + System.currentTimeMillis(),
                "Screenshot taken at the end of the test.");
    }
}
