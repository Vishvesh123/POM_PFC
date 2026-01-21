package Pages;



import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Browser.browser;
import Locators.Page1Object;

public class page1 extends browser {

     static Page1Object obj;
	public static void click(String text) {
		try {
		obj=PageFactory.initElements(driver, Page1Object.class);
		//obj=new Page1Object();
		wait.until(ExpectedConditions.visibilityOf(obj.logo));
		
		for(int i=0;i<obj.link.size();i++) {
			if(obj.link.get(i).getText().equalsIgnoreCase(text)) {
				obj.link.get(i).click();
				break;
			}
		}
	}catch(Exception e) {
		System.out.println("page1 - click"+e);
	}
	}
	
}
