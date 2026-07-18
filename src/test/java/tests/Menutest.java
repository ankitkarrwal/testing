package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Alertpage;
import pages.Menupage;

public class Menutest extends Baselibrary
{
Menupage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Menupage();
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
	public void clickonwidgets()
	{
	  obj.clickonwidgets();	
	}
	@Test(priority = 5)
	public void clickonmenu()
	{
		obj.clickonsemenu();
	}
	@Test(priority = 6)
	public void mousehower()
	{
		obj.movetoservices();
	}
	
	
	
	

}
