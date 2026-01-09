package test;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day1 {
	
	@AfterSuite
	public void afsui() {
		System.out.println("I am the last one");
	}
	
	@Test(groups= {"Smoke"})
	public void demo() {
		System.out.println("hello day 1");
		Assert.assertTrue(false);
	}
	
	@Test
	public void SecondTEst() {
		System.out.println("bye day 1");
	}
	
	@Test
	public void ThirdTEst() {
		System.out.println("Goodmorning");
	}
}
