package SampleTestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Run4 {
@Test (invocationCount = 2, threadPoolSize=1)
public void check7() {
	Reporter.log("7th menthod ===");
}
@Test (invocationCount = 0)
public void check8() {
	Reporter.log("8th method =====");
}
}

