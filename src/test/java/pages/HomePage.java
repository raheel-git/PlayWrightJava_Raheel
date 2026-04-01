package pages;

import com.microsoft.playwright.Page;

public class HomePage {
	private final Page page; //define or create variable
	//private final String timeLink = "getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(\"Time\"))";
	private final String adminLink = "link[innertext='Admin']";
			
		public HomePage(Page page) {
			this.page = page;
		}
		
		public void clickAdminLink() {
			//page.click(timeLink);	
			page.locator(adminLink).click();
		}
}
