package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import baselibrary.Baselibrary;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;


public class Textboxpage extends Baselibrary
{
	public Textboxpage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[class='btn btn-block p-0 text-left']")
	private WebElement elements;
	
	@FindBy(css = "a[href='#tab_1']")
	private WebElement textbox;
	
	@FindBy(css = "input[id='fullname1']")
	private WebElement fullname;
	@FindBy(css= "input[id=\"fullemail1\"]")
	private WebElement email;
	@FindBy(css="textarea[id='fulladdresh1']")
	private WebElement fulladdress;
	@FindBy(css= "textarea[id=\"paddresh1\"]")
	private WebElement paddress;
	@FindBy(css="input[value=\"Submit\"]")
	private WebElement submit;
	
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
	public void clickontextbox()
	{
		textbox.click();
	}
	public void filldetails()
	{
		fullname.sendKeys(getreaddata(0, 1, 0));
		email.sendKeys(getreaddata(0, 1, 1));
		fulladdress.sendKeys(getreaddata(0, 1, 2));
		paddress.sendKeys(getreaddata(0, 1, 3));
		submit.click();
	}

}
