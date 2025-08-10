package SampleTestNG;

import org.testng.annotations.Test;

public class Run1 {
@Test(groups ="smoke")
public void check1() {
	System.out.println("1st menthod ===");
}
@Test (groups = "regression")
public void check2() {
	System.out.println("2nd method =====");
}
}
