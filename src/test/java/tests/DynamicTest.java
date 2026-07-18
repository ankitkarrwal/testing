package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Dynamicpage;
import pages.Uploadpage;

public class DynamicTest extends Baselibrary
{
Dynamicpage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Dynamicpage();
	}
	@Test(priority = 1)
	public void clickcross() throws InterruptedException 
	{
		obj.clickoncross();
	}
	
	@Test(priority = 3)
	public void clickonpractice()
	{
		obj.clickonpractice();
	}
	@Test(priority = 4)
	
	public void clickonelements()
	{
		obj.clickonelements();
	}@Test(priority = 5)
	public void clickondynamic()
	{
		obj.clickondynamic();
	}
	@Test(priority = 6)
	public void clickon5sec()
	{
		obj.clickon5sec();
	}
	
	@Test(priority = 7)
	public void clickonvisibleafter()
	{
		obj.visibilty();
	}


}
