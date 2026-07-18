package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Checkboxpage;
import pages.Textboxpage;

public class Checkboxtest extends Baselibrary
{
	Checkboxpage obj;
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Checkboxpage();
	}
	@Test(priority = 1)
	public void clickcross() throws InterruptedException 
	{
		obj.clickoncross();
	}
	
	@Test(priority = 2)
	public void clickonpractice()
	{
		obj.clickonpractice();
	}
	@Test(priority = 3)
	
	public void clickonelements()
	{
		obj.clickonelements();
	}
	@Test(priority = 4)
	public void clickoncheckbox()
	{
		obj.clickoncheckbox();
	}
	@Test(priority = 5)
	public void clickonlaptop()
	{
		obj.clickonlaptop();
		
	}

}
