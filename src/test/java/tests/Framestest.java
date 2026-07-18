package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Alertpage;
import pages.Framespages;

public class Framestest extends Baselibrary
{
Framespages obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Framespages();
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
	public void clickonnestedframes()
	{
		obj.clickonnestedframes();
	}
	@Test(priority = 6)
	public void clickonclickhere()
	{
		obj.clickonclickhere();
	}
	
}
