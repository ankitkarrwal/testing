package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Buttonspage extends Baselibrary
{
	public Buttonspage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[class='btn btn-block p-0 text-left']")
	private WebElement elements;
	
	@FindBy(css = "a[href=\"#tab_5\"]")
	private WebElement buttons;
	
	@FindBy(css = "button[ondblclick=\"doubletext()\"]")
	private WebElement doubleclick;
	
	@FindBy(css="button[oncontextmenu=\"righttext()\"]")
	private WebElement rightclick;
	
	@FindBy(css = "button[onclick=\"clicktext()\"]")
	private WebElement clickme;
	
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
	public void clickonradiobutton()
	{
		buttons.click();
	}
	
	public void doubleclick()
	{
		doubleclick(doubleclick);
	}
	
	public void rightclick()
	{
		rightclick(rightclick);
	}
	public void clickme()
	{
		clickme(clickme);
	}

}
