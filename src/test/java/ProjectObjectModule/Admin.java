package ProjectObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
@Test
public class Admin {
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add_plus;
	
	@FindBy(xpath="//div[@class='oxd-select-wrapper']")
	private WebElement user_role;
	
	@FindBy(xpath="(//div[@class='oxd-select-wrapper'])[2]")
	private WebElement status;
	
	@FindBy(xpath="input[@type='password']")
	private WebElement passwoed;
	
	@FindBy(xpath="//div[@class='oxd-autocomplete-wrapper']")
	private WebElement employee_name;
	
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement username;
	
	@FindBy(xpath="(//input[@type='password'])[2]")
	private WebElement confirm_password;
	
	@FindBy(xpath="//button[@type='submit' and text()='']")
	private WebElement save;
	
	
	public Admin(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement add_plus() {
		return add_plus;
	}
	
	public WebElement user_role() {
		return user_role;
	}
	public WebElement status() {
		return status;
	}
	public WebElement passwoed() {
		return passwoed;
	}
	public WebElement employee_name() {
		return employee_name;
	}
	public WebElement username() {
		return username;
	}
	public WebElement confirm_password() {
		return confirm_password;
	}
	public WebElement save () {
		return save ;
	}
}
 