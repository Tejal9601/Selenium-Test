package xpathPrcatice;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class XptahTwo {
	// By using attribute 
@FindBy(xpath="//a[@href='https://auction.mygetepay.com/admin/department/create']")
WebElement department  ;
// by using and 
@FindBy(xpath="//a[@href='https://auction.mygetepay.com/admin/auction/create' and normalize-space()='Rent']")
WebElement rent;
// by using or 
@FindBy(xpath="//a[@href='https://auction.mygetepay.com/admin/auction/sell' or normalize-space()='Sell']")
WebElement sell;


}