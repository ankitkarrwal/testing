package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Alertpage;
import pages.Uploadpage;

public class Alerttest extends Baselibrary
{
Alertpage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Alertpage();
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
	public void clickonalerts()
	{
		obj.clickonalerts();
	}
	@Test(priority = 6)
	public void clickonsimplealert()
	{
		obj.clickonclicktosee();
	}
	@Test(priority = 7)
	public void clickonafter5sec()
	{
		obj.clickonafter5sec();
	}
	
	@Test(priority = 8)
	public void clcikonconfirmbox()
	{
		obj.clickonconfirmbox();
	}
	@Test(priority = 9)
	public void clickonpromotebox()
	{
		obj.clickonpromotebox();
	}


}
