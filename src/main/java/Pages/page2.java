package Pages;
import org.openqa.selenium.By;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Browser.browser;

import Locators.Page2Object;

public class page2 extends browser{
	 static Page2Object obj;
public static void fullName(String name) {
	try {
		obj=PageFactory.initElements(driver, Page2Object.class);
		wait.until(ExpectedConditions.visibilityOf(obj.waitCondition));
		obj.fullName.sendKeys(name);
		
	}catch(Exception e) {
		System.out.println("Error"+e);
	}

}

public static void mail(String id) {
obj.mail.sendKeys(id);

}

public static void checkAvailability() {
	try {
		obj.availabilityButton.click();
		
	}catch(Exception e) {
		System.out.println("Error"+e);
	}
}
public static String message() {
	String msg=null;
	try {
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("success")));
	msg=obj.message.getText();
	System.out.println(msg);
	}catch(Exception e) {
		System.out.println(e);
	}
	return msg;
}

	
}
