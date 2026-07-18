package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Framespages extends Baselibrary
{
	public Framespages()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[data-target=\"#alerts\"]")
	private WebElement alertwindow;
	
	@FindBy(css="a[href=\"#tab_14\"]")
	private WebElement nestedframes;
	
	@FindBy(css="a[href=\"text1.html\"]")
	private WebElement clickhere;
	
	@FindBy(css ="iframe[src=\"target1.html\"]")
	private WebElement frame1;
	
	@FindBy(css="iframe[src=\"text.html\"]")
	private WebElement frame2;
	
	@FindBy(css="iframe[src=\"example.html\"]")
	private WebElement frame3;
	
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
	
	public void clickonnestedframes()
	{
		nestedframes.click();
	}
	
	public void clickonclickhere()
	{
		
		driver.switchTo().frame(frame1);
		driver.switchTo().frame(frame2);
		driver.switchTo().frame(frame3);
		clickhere.click();
		driver.switchTo().parentFrame();
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
	}
	


}
