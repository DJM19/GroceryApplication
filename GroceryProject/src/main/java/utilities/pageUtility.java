package utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class pageUtility {
	
	public void selectDragDropWithValue(WebElement element, String value)
	{
		Select object=new Select(element);
		object.selectByValue(value);
	}
	public void selectDragDropWithIndex(WebElement element, int index) {
		Select object=new Select(element);
		object.selectByIndex(index);
	}
	public void VisibleText(WebElement element, String text) {
		Select object=new Select(element);
		object.selectByVisibleText(text);
	}
	public void ContainsVisibleText(WebElement element, String partialtext) {
		Select object=new Select(element);
		object.selectByContainsVisibleText(partialtext);
	}
	public void deselectDragDropWithValue(WebElement element, String value) {
		Select object=new Select(element);
		object.deselectByValue(value);
	}
}
