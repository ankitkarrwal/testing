package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Webtablepage extends Baselibrary
{
	public Webtablepage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[class='btn btn-block p-0 text-left']")
	private WebElement elements;
	
	@FindBy(css = "a[href=\"#tab_4\"]")
	private WebElement webtable;
	
	@FindBy(xpath= "//iframe[@src=\"Webtable.html\"]")
	private WebElement frame;
	
	@FindBy(xpath   = "//input[@pattern=\"^[a-zA-Z][\\sa-zA-Z]{2,32}\"]")
	private WebElement name;
	@FindBy(xpath= "//input[@pattern=\"[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$\"]")
	private WebElement email;
	@FindBy(css="button[type=\"submit\"]")
	private WebElement save;
	
	
	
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
	public void clickonwebtable()
	{
		webtable.click();
	}
	
	public void filldetails()
	{
		driver.switchTo().frame(frame);
		for(int i =0;i<=4;i++)
		{
			name.sendKeys(getreaddata(0, i, 0));
			email.sendKeys(getreaddata(0, i, 1));
			save.click();
		}
		driver.switchTo().defaultContent();
	}
	

}
