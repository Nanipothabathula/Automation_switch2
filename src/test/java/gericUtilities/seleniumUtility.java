package gericUtilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class seleniumUtility 
{
	public void handleDropDown(WebElement element, int index)
	{
		Select DD = new Select( element);
		DD.selectByIndex(index);		
	}

}
