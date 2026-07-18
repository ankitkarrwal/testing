package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Alertpage extends Baselibrary
{
	public Alertpage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[data-target=\"#alerts\"]")
	private WebElement alertwindow;
	
	@FindBy(	css = "a[href=\"#tab_12\"]")
	private WebElement alerts;
	
	@FindBy(css = "button[onclick=\"myalert()\"]")
	private WebElement clicktosee;
	
	@FindBy(css = "button[onclick=\"aftersec5()\"]")
	private WebElement after5sec;
	
	@FindBy(css = "button[onclick=\"myconfirm()\"]")
	private WebElement confirmbox;
	
	@FindBy(css="button[onclick=\"myprompt()\"]")
	private WebElement promotebox;
	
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
	public void clickonalerts()
	{
		alerts.click();
	}
	
	public void clickonclicktosee()
	{
	   clicktosee.click();
	   driver.switchTo().alert().accept();
	   
	}
	
	public void clickonafter5sec()
	{
		after5sec.click();
		foralertispresent();
		driver.switchTo().alert().accept();
	}
	
	public void clickonconfirmbox()
	{
		waitforvisibility(confirmbox);
		confirmbox.click();
		driver.switchTo().alert().dismiss();
	}
	
	public void clickonpromotebox()
	{
		waitforvisibility(promotebox);
		promotebox.click();
		driver.switchTo().alert().sendKeys("Ankit");
	}

}
