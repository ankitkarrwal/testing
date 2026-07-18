package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;
import org.testng.Assert;

import baselibrary.Baselibrary;

public class Checkboxpage extends Baselibrary
{
	public Checkboxpage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[class='btn btn-block p-0 text-left']")
	private WebElement elements;
	
	@FindBy(	css = "a[href=\"#tab_2\"]")
	private WebElement checkbox;
	
	@FindBy(css = "iframe[src=\"Checkbox.html\"]")
	private WebElement frame;
	
	@FindBy(css = "input[id=\"mylaptop\"]")
	private WebElement laptop;
	
	@FindBy(xpath = "//h6[text()='You are Selected Laptop']")
	private WebElement laptoptext;
	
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
		getscreenshot(null, null);
		
	}
	
	public void clickoncheckbox()
	{
		checkbox.click();
	}
	public void clickonlaptop()
	{
		driver.switchTo().frame(frame);
		laptop.click();
		String expected =getreaddata("Laptop");
		String actual = laptoptext.getText();
		Assert.assertEquals(actual, expected);
		System.out.println("Verified");
		driver.switchTo().defaultContent();
	}

}
