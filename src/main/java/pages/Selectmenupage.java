package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Selectmenupage extends Baselibrary
{
	public Selectmenupage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[data-target=\"#widget\"]")
	private WebElement widgets;
	@FindBy(css = "a[href=\"#tab_24\"]")
	private WebElement selectmenu;
	@FindBy(xpath = "(//select[@class=\"form-control\"])[2]")
	private WebElement value;
	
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
	
	public void clickonselectmenu()
	{
		selectmenu.click();
	}
	public void selectvalue()
	{
		
		selectbytext(value, "Group 1, Option 1");
	}
	

}
