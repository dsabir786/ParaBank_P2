package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import ActionDriver.ActionDriver;

public class Pages {

	
	private ActionDriver actionDriver;
	
	private By Username = By.name("username");
	private By Password = By.name("password");
	private By logBt= By.xpath("//input[@class=\"button\"]");
	
	public Pages(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
	}
	
	public void logine(String username, String password) {
		actionDriver.enterText(Username, username);
		actionDriver.enterText(Password, password);
		actionDriver.Click(logBt);
	}
	
}
