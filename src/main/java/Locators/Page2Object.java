package Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Browser.browser;

public class Page2Object extends browser{
	@FindBy(xpath="//h2[text()='Create a Rediffmail account']")
	public WebElement waitCondition;
	
	@FindBy(xpath="//input[@placeholder='Enter your full name']")
	public WebElement fullName;

	@FindBy(xpath="//input[@placeholder='Enter Rediffmail ID']")
	public WebElement mail;
 
	@FindBy(xpath="//input[@value='Check availability']")
	public WebElement availabilityButton;

	@FindBy(xpath="//span[@class='success']")
	public WebElement message;


}
