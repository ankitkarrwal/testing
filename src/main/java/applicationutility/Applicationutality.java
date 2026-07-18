package applicationutility;

import org.openqa.selenium.WebElement;

public interface Applicationutality 
{
	public void waitforvisibility(WebElement eee);
	public void waitforclick(WebElement eee);
	public void foralertispresent();
	
	public void doubleclick( WebElement eee);
	public void rightclick(WebElement eee);
	public void clickme(WebElement eee);
	public void changetab(int index);
	public void uploadfile(String file);
	public void mousehower(WebElement eee);
	public void selectbytext(WebElement eee, String text);

}
