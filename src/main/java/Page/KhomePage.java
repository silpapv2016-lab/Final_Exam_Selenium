package Page;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class KhomePage 
{
	WebDriver driver;
	WebDriverWait wait;
	
	By logo = By.xpath("/html/body/div[1]/div[1]/div[4]/div[1]/div/div[1]/div[1]/div/a/img");
	By register = By.xpath("/html/body/div[1]/div[1]/div[2]/div/div/div[2]/ul/li[5]/a");
	
	By firstname = By.xpath("//*[@id=\"name\"]");
	By email = By.xpath("//*[@id=\"email\"]");
	By mob = By.xpath("//*[@id=\"mobile\"]");
	By password = By.xpath("//*[@id=\"password\"]");
	By confirmpass = By.xpath("//*[@id=\"password_confirmation\"]");
	By checkbox = By.xpath("//*[@id=\"terms\"]");
	By registerbutton = By.xpath("//*[@id=\"registerForm\"]/button");
	
	By backtohome = By.xpath("//*[@id=\"main-wrapper\"]/div/div/div[2]/div/div/div/div[1]/a[2]");
	By accessories = By.xpath("/html/body/div[1]/div[1]/div[4]/div[1]/div/div[2]/div/ul/li[1]/a");
	By firstproduct = By.xpath("//*[@id=\"search-form\"]/div/div[2]/div[2]/div/div[1]/div/div[1]/a/img");
    By addtocart = By.xpath("/html/body/div[1]/section[1]/div/div/div/div[2]/div/div[6]/div/button[2]");
    
	public KhomePage(WebDriver driver,WebDriverWait wait)
	{
		this.driver = driver;
		this.wait = wait;
	}
	
    public void links()
	{
		List<WebElement> link = driver.findElements(By.tagName("a"));  
		System.out.println("Number of links : " +link.size());
	}
    
    public boolean logodisplayed()
    {
	   return driver.findElement(logo).isDisplayed();
    }
    
    public void clickregister()
    {
    	driver.findElement(register).click();
    }
    
    public void registration()
    {
    	driver.findElement(firstname).sendKeys("Silpa");
    	driver.findElement(email).sendKeys("silpapv2016@gmail.com");
    	driver.findElement(mob).sendKeys("8138866321");
    	driver.findElement(password).sendKeys("Silpa@123");
    	driver.findElement(confirmpass).sendKeys("Silpa@123");
    	wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
        wait.until(ExpectedConditions.elementToBeClickable(registerbutton)).click();
    }
    public void backtohomeclick()
    {
    	driver.findElement(backtohome).click();
    }
    public void accessoriesclicks() 
    {
    	
    	driver.findElement(accessories).click();
    	wait.until(ExpectedConditions.elementToBeClickable(firstproduct)).click();
    	
    }
    public void clicksscshot() throws IOException
    {
    	wait.until(ExpectedConditions.elementToBeClickable(addtocart)).click();
		
    	File scn = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(scn, new File("./scnshot/pagescnshot.png"));
    	
    }
    
    
}
