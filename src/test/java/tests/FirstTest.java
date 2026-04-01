package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTest extends BaseTest { //extends BaseTest, means we can use here variables from baseTest class 
	
	@Test
	public void verifyTitle() {
		page.navigate("http://google.com/ncr"); // ncr means no country redirect
		// optional: Handle cookie Popup
		if (page.isVisible("button:has-text('Accept all')")) {
			page.click("button:has-text('Accept all')");
		}
		System.out.println("The Page title is : " + page.title());
	}
}
