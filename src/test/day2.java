package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {
	@AfterTest
	public void lastexceution() {
		System.out.println("I will execute last");
	}

	@Test(groups= {"Smoke"})
	public void signoff() {
		System.out.println("Good Bye");
	}
	
	@BeforeTest
	public void prerequisite() {
		System.out.println("I will execute first");
	}

}
