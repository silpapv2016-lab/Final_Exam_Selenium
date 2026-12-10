package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Page.KhomePage;


public class KBase
{
	public static WebDriver driver;
	public static WebDriverWait wait;
	
	public static KhomePage home;
	
	
	
	@BeforeTest
	public void setup()
	{
	driver = new ChromeDriver();
	driver.get("https://www.ekhadiindia.com/");
	driver.manage().window().maximize();
	wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	
	}
	
	@BeforeMethod
	public void objects()
	{
		home = new KhomePage(driver,wait);
		
	}
}
