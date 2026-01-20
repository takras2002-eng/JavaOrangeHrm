package AdminModule;

import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBaseOrange;

import ProjectObjectModule.HomePage;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
public class admin extends HomePageBaseOrange{
	@Test
	public void tc_0020() {
		HomePagePom home = new HomePagePom(driver);
		home.admin().click();
		AdminPom admin = new AdminPom(driver);
		admin.addPlus().click();
		Actions act = new Actions(driver);
		act.click(admin.userRole()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	}
}