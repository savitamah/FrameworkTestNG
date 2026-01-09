package test;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day3 {
	@Parameters({"URL"})
	@Test
	public void weblogincarloan(String urlname) {
		System.out.println("web login car");
		System.out.println(urlname);
		Assert.assertTrue(false);
	}
	
	@Test(groups= {"Smoke"})
	public void mobilelogincarloan() {
		
		System.out.println("Mobile login car");
	}
	
//	@BeforeMethod
//	public void beforemeth()
//	{
//		System.out.println("i will execute before every test method in day 3 class");
//	}
	
	@Test(enabled=false)
	public void mobilesignincarloan() {
		
		System.out.println("Mobile signin car");
	}
	
	@Test(dependsOnMethods= {"loginapicarloan"})
	public void mobilesignoutcarloan() {
		
		System.out.println("Mobile signout car");
	}
	
	@Test
	public void loginapicarloan() {
		System.out.println("Api login car");
		
		
	}
	@BeforeSuite
	public void bfsui() {
		System.out.println("I am the first one");
	}
}
