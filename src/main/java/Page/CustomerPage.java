package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import ActionDriver.ActionDriver;

public class CustomerPage {
	
	private ActionDriver actionDriver;
	
	private By ContactData= By.linkText("contact");
	private By EnterData = By.id("name");
	private By EmailData =By .id("email");
	private By PhoneData = By.id("phone");
	private By MsgData=By.id("message");
	//private By SendBt = By.xpath("(//input[@class=\"button\"])[2]");

	
	public CustomerPage(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
	}
	
	public void CustomerDetails(String namedata,String emaildata,String phone,String msg) {
		actionDriver.Click(ContactData);
		actionDriver.enterText(EnterData, namedata);
		actionDriver.enterText(EmailData, emaildata);
		actionDriver.enterText(PhoneData, phone);
		actionDriver.enterText(MsgData, msg);
		//actionDriver.Click(SendBt);
	}

}
