package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Framespages;
import pages.Modaldailougepage;

public class Moduledialougetest extends Baselibrary
{
Modaldailougepage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Modaldailougepage();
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
	
	public void clickonalertwindow()
	{
		obj.clickonalertwindow();
	}
	@Test(priority = 5)
	public void clickonmodaldialouge()
	{
		obj.clickonmoduledialouge();
	}
	@Test(priority = 6)
	public void clickonsmallmodule()
	{
		obj.clickonsmallmodule();
	}
	@Test(priority = 7)
	public void clcikonlargemodule()
	{
		obj.clickonlargemodule();
	}

}
