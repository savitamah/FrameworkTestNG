package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day4 {
	@Test(dependsOnMethods= {"mobileloginhomeloan"})
	public void webloginhomeloan() {
		System.out.println("web login home");
	}
	
	@Test(groups= {"Smoke"})
	public void mobileloginhomeloan() {
		
		System.out.println("Mobile login home");
	}
	@Parameters({"URL","Api/Username"})
	@Test
	public void loginapihomeloan(String uname,String key) {
		System.out.println("Api login home");
		System.out.println(uname);
		System.out.println(key);
		
	}
}
