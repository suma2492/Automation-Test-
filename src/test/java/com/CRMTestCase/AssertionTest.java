package com.CRMTestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionTest {
  @Test
  public void hardAssertionTest()
  {
	 String act="Selenium WebDriver is API for Webui Test";
	 String exp="Selenium WebDriver is API for WebUi Test";
	 
	 Assert.assertEquals(act,exp,"Test Fail:String are not equal!");
	 System.out.println("Test Pass: String are equal");
	 
	 
 }
}
