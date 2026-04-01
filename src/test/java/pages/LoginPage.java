package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	private Page page; //define or create variable
	private final String usernameTextbox = "input[name='username']";
	private final String passowrdTextbox = "input[name='password']";
	private final String loginButton = "button[type='submit']";

	public LoginPage(Page page) { //constructor for this class LoginPage
		this.page = page;
	}
	
	public void addUsername(String Username) {
		page.fill(usernameTextbox, Username);
	}
	
	public void addPassword(String Password) {
		page.fill(passowrdTextbox, Password);
	}
	
	public void clickLoginButton() {
		page.click(loginButton);
	}
	
//      public void login(String Username, String Password) {
//		page.fill(usernameTextbox, Username);
//		page.fill(passowrdTextbox, Password);
//		page.click(loginButton);		
//	}
	
	
}
