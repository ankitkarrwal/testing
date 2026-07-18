package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Linkspage;
import pages.Uploadpage;

public class Uploadtest extends Baselibrary
{
Uploadpage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Uploadpage();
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
	public void clickonupload()
	{
		obj.clickonupload();
	}
	@Test(priority = 6)
	public void clickonchoose()
	{
		obj.clickonchoose();
	}
	
	@Test(priority = 7)
	public void uploadfile()
	{
		obj.uploadfile();
	}

}
