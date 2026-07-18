package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Menupage;
import pages.Selectmenupage;

public class Selectmenutest extends Baselibrary

{
Selectmenupage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Selectmenupage();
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
	public void clickonselectmenu()
	{
		obj.clickonselectmenu();
	}
	@Test(priority = 6)
	public void selectvalue()
	{
		obj.selectvalue();
	}

}
