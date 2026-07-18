package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Linkspage;
import pages.Webtablepage;

public class Linkstest extends Baselibrary
{
Linkspage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Linkspage();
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
	public void clickonlinks()
	{
		obj.clickonlinks();
	}
	@Test(priority = 6)
	public void clickomdemopage()
	{
		obj.clickondemopage();
	}

}
