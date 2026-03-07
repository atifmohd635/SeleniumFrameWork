package Listeners;

import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class RetryAnalyzer  implements IRetryAnalyzer {
    private int retryCount=0;
    private int maxRetry=0;

    @Override
    public boolean retry(ITestResult iTestResult) {
        if(retryCount<maxRetry){
            retryCount++;
            return true;
        }
        return false;
    }
}
