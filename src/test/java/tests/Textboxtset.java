package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;

import pages.Textboxpage;

public class Textboxtset extends Baselibrary
{
	Textboxpage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Textboxpage();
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
	public void clickontextbox()
	{
		obj.clickontextbox();
	}
	@Test(priority = 6)
	public void filldetails()
	{
		obj.filldetails();
	}


}
