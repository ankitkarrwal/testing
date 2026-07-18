package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrary.Baselibrary;
import pages.Loginpage;

public class Logintest extends Baselibrary
{
	Loginpage obj;
	@BeforeTest
	public void launchUrl()
	{
		launchurl();
		obj = new Loginpage();
	}
	
	@Test(priority = 0)
	public void clickoncross()
	{
		obj.clickoncross();
	}

}
