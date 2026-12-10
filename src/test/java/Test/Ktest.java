package Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.KBase;

public class Ktest extends KBase
{
	@Test(priority = 1)
	public void linkscount()
	{
		home.links();
	}
	
	@Test(priority = 2)
	public void logo()
	{
		boolean logodisplay = home.logodisplayed();
		Assert.assertTrue(logodisplay, "Logo is not displayed" );
		System.out.println("Logo displayed succeesfully");
	}
	
	@Test(priority = 3)
	public void registerclicks()
	{
		home.clickregister();
	}
	
	@Test(priority = 4)
	public void registrationprocess()
	{
		home.registration();
	}
	
	@Test(priority = 5)
	public void backclick()
	{
	    home.backtohomeclick();	
	}
	
	@Test(priority = 6)
	public void cartclicks() 
	{
		home.accessoriesclicks();
	}
	
	public void scnshotsclicks() throws IOException
	{
		home.clicksscshot();
	}

}
