package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Dynamicpage extends Baselibrary
{
	public Dynamicpage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[class='btn btn-block p-0 text-left']")
	private WebElement elements;
	
	@FindBy(css = "a[href=\"#tab_9\"]")
	private WebElement dynamic;
	
	@FindBy(css = "button[id=\"Enable\"]")
	private WebElement wait5sec;
	
	@FindBy(css = "button[id=\"Visible\"]")
	private WebElement visibleafter;
	
	public void clickoncross() throws InterruptedException
	{
		Thread.sleep(3000);
		cross.click();
	}
	
	
	public void clickonpractice()
	{
		practice.click();
	}
	
	public void clickonelements()
	{
		elements.click();
		
	}
	public void clickondynamic()
	{
		dynamic.click();
	}
	
	public void clickon5sec()
	{
		waitforclick(wait5sec);
	}
	
	public void visibilty()
	{
		waitforvisibility(visibleafter);
		visibleafter.click();
	}

}
