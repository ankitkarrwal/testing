package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Textboxpage;
import pages.Webtablepage;

public class Webtabletest extends Baselibrary
{
Webtablepage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Webtablepage();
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
	public void clickonwebtable()
	{
		obj.clickonwebtable();
	}
	@Test(priority = 6)
	public void filldetails()
	{
		obj.filldetails();
	}

}
