package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Modaldailougepage extends Baselibrary
{
	public Modaldailougepage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[data-target=\"#alerts\"]")
	private WebElement alertwindow;
	
	@FindBy(css="a[href=\"#tab_15\"]")
	private WebElement modaledialouge;
	
	@FindBy(xpath = "(//button[@class=\"btn btn-primary mt-2\"])[1]")
	private WebElement smallmodule;
	
	@FindBy(xpath = "(//button[@class=\"btn btn-primary mt-2\"])[2]")
	private WebElement largemodule;
	
	@FindBy(xpath = "(//button[@data-dismiss=\"modal\"])[4]")
	private WebElement close;
	
	@FindBy(xpath = "(//button[@class=\"btn btn-primary\"])[13]")
	private WebElement close1;
	
	public void clickoncross() throws InterruptedException
	{
		Thread.sleep(3000);
		cross.click();
	}
	
	
	public void clickonpractice()
	{
		practice.click();
	}
	
	public void clickonalertwindow()
	{
		alertwindow.click();
		
	}
	
	public void clickonmoduledialouge()
	{
		modaledialouge.click();
	}
	
	public void clickonsmallmodule()
	{
		smallmodule.click();
		changetab(1);
		close.click();
	}
	
	public void clickonlargemodule()
	{
		largemodule.click();
		changetab(1);
		close1.click();
	}
	
			

}
