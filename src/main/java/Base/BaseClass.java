package Base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

	protected static Properties pro;
	protected static WebDriver driver;

	@BeforeSuite
	public void loadConfig() throws IOException {
		pro= new Properties();
		FileInputStream fil = new FileInputStream("src/main/resources/config.properties");
		pro.load(fil);
	}
	@BeforeMethod
	public void Setup()throws IOException {
		System.out.println("Settings up of WebDriver:"+this.getClass().getSimpleName());
		lunchBrowser();
		configBrowser();
		staticWait(3);
	}
	
	private void lunchBrowser() {
		String browser = pro.getProperty("browser");
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			throw new IllegalArgumentException("browser not supported");
		}
	}
	private void configBrowser() {
		int implicitWait = Integer.parseInt(pro.getProperty("implicitWait"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		driver.manage().window().maximize();
		try {
			driver.get(pro.getProperty("url"));
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Failed to navigate to the url"+e.getMessage());
		}
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver !=null) {
			driver.quit();
		}
	}
	
	public static Properties getpro() {
		return pro;
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
	public void setDriver(WebDriver driver) {
		this.driver=driver;
	}
	
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
		
	
}
