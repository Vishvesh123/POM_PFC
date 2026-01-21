package Locators;
import Browser.browser;

import java.util.List;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

public class Page1Object extends browser {
@FindBy(xpath="//div[@class='logo']")
public WebElement logo;

@FindAll(@FindBy(tagName="a"))
@CacheLookup
public List<WebElement> link;
}
