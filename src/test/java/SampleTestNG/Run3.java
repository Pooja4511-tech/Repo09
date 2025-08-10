package SampleTestNG;


import org.testng.annotations.Test;

public class Run3 {
@Test(priority = 2)
public void check5() {
	System.out.println("5th menthod ===");
}
@Test (priority =1)
public void check6() {
	System.out.println("6th method =====");
}
}
