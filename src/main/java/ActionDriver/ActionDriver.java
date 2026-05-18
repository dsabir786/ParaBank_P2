package ActionDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.BaseClass;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	
	public ActionDriver(WebDriver driver) {
		this.driver =driver;
		int explicitWait = Integer.parseInt(BaseClass.getpro().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
	}
	
	public void Click(By by) {
		waitForElementToBeClickable(by);
		driver.findElement(by).click();
	}
	
	public void enterText (By by,String value) {
		waitForElementToBeVisible(by);
		driver.findElement(by).clear();
		driver.findElement(by).sendKeys(value);
	}
	
	public String getText(By by) {
		waitForElementToBeVisible(by);
		return driver.findElement(by).getText();
	}
	
	public void compareText(By by, String expectedText) {
		waitForElementToBeVisible(by);
		String actualText = driver.findElement(by).getText();
		if(expectedText.equals(actualText)) {
			System.out.println("text matching "+actualText+" not equals"+expectedText);
		}
		else {
			System.out.println("text not matching "+actualText+" not equals"+expectedText);

		}
	}
	
	public boolean isDisplayed(By by) {
		waitForElementToBeVisible(by);
		boolean isDisplayed= driver.findElement(by).isDisplayed();
		if(isDisplayed) {
			System.out.println("element is visible");
			return isDisplayed;
		}
		else {
			System.out.println("element is not visible");
			return isDisplayed;
		}
	}
	
	public void waitForPageLoad(int timesOutInsec) {
		wait.withTimeout(Duration.ofSeconds(timesOutInsec)).until(WebDriver ->((JavascriptExecutor)WebDriver)
				.executeScript("return document.readyState").equals("complete"));
	}
	
	public void scrollToElement(By by) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement element =driver.findElement(by);
		js.executeScript("arguments[0], scrollInToView(true)",element);
	}
	
	
	
	private void waitForElementToBeClickable(By by) {
		wait.until(ExpectedConditions.elementToBeClickable(by));
		
	}
	private void waitForElementToBeVisible(By by) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
	
}
