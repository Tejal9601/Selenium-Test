package xpathPrcatice;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class XpathOne {
	//1 by using attribute value 
@FindBy(xpath="//*[@id='new-object']")
WebElement plusBtn;
//2 Attribute and using and 
@FindBy(xpath="//*[@class='overview selected' and normalize-space()='Overview']")
WebElement overviewBtn;
@FindBy(xpath="//a[@class='activity' and text()='Activity']")
WebElement activtyBtn;
@FindBy(xpath="//*[@class='issues' or href='/projects/getepay-esp/issues']")
WebElement issues;

}
