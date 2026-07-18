package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Menupage extends Baselibrary
{
	public Menupage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[data-target=\"#widget\"]")
	private WebElement widgets;
	
	@FindBy(css="a[href=\"#tab_23\"]")
	private WebElement menu;
	
	@FindBy(xpath = "(//nav[@id=\"navbar\"]/ul/li)[3]")
	private WebElement services;
	
	@FindBy(xpath = "//a[text()='Web Development']")
	private WebElement webdevelopment;
	
	public void clickoncross() throws InterruptedException
	{
		Thread.sleep(3000);
		cross.click();
	}
	
	
	public void clickonpractice()
	{
		practice.click();
	}
	
	public void clickonwidgets()
	{
		widgets.click();
	}
	
	public void clickonsemenu()
	{
		menu.click();
	}
	
	public void movetoservices()
	{
		mousehower(services);
		webdevelopment.click();
	}
	

}
