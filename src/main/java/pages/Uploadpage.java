package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

import baselibrary.Baselibrary;

public class Uploadpage extends Baselibrary 
{
	String file="\"Manual Testing_Q&A_67faead8-7324-4516-b242-3d91e2d9c7f6 (3)\"";
	public Uploadpage()
	{
		PageFactory.initElements(new DefaultElementLocatorFactory(driver), this);

	}
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement cross;
	
	@FindBy(css = "a[href='newdemo.html']")
	private WebElement practice;
	
	@FindBy(css = "button[class='btn btn-block p-0 text-left']")
	private WebElement elements;
	
	@FindBy(css = "a[href=\"#tab_8\"]")
	private WebElement upload;
	
	@FindBy(css = "input[id=\"File1\"]")
	private WebElement choose;
	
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
	public void clickonupload()
	{
		upload.click();
	}
	
	public void clickonchoose()
	{
		clickme(choose);
		
	}
	public void uploadfile()
	{
	    uploadfile(file);
	}

	

}
