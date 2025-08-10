package Assertions;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertEqual {
/*@Test  
//hardassertion

public void Assrt() {
	
	Assert.assertEquals("hdfc", "hfdc");
	Reporter.log("Executed");
} */

@Test
//SoftAssertion
public void m1() {
	SoftAssert sf = new SoftAssert();
	//sf.assertTrue("hdfc".equals("hfdc"));
	sf.assertEquals("hdfc", "hdfc");
	System.out.println("Executed");
	sf.assertAll();
}
}
