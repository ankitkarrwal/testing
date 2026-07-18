package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Buttonspage;
import pages.Webtablepage;

public class Buttonstest extends Baselibrary
{
Buttonspage obj;
	
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Buttonspage();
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
	public void clickonbuttons()
	{
		obj.clickonradiobutton();
	}
	@Test(priority = 6)
	public void clicks()
	{
		obj.doubleclick();
		
	}
	@Test(priority =  7)
	public void rightclcik()
	{
		obj.rightclick();
	}
   @Test(priority = 8)
   public void clickonclickmea()
   {
	   obj.clickme();
   }
}
