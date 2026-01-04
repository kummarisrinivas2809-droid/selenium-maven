package learnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Validation_webElement {
public static void main(String[] args) {
	boolean exp_displaystatus=true;
	boolean exp_enablestatus=true;
	String exptext=" ";
	String exptagname=" ";
	String expattribute=" ";
	String expcssvalue=" ";
	int expsize_width=0;
	int expsize_height=0;
	int explocation_x=0;
	int explocation_y=0;
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	WebElement button=driver.findElement(By.xpath("//button[@name='login']"));
	boolean act_displaystatus=button.isDisplayed();
	if (exp_displaystatus== act_displaystatus) {
		System.out.println("isdisplayed is same");
	}
	else {
		System.out.println("isdisplayed is not same");
	}
	boolean act_enablestatus=button.isEnabled();
	if (exp_enablestatus==act_enablestatus ) {
		System.out.println("isenabled is same");
	}
	else {
		System.out.println("isenabled is not same");
	}
	String acttext=button.getText();
	if (acttext.equals(acttext) ) {
		System.out.println("text is same");
	}
	else {
		System.out.println("text is not same");
	}
	String acttagname=button.getTagName();
	if (acttagname.equals(acttagname) ) {
		System.out.println("tagname is same");
	}
	else {
		System.out.println("tagname is not same");
	}
	String actattribute=button.getAttribute("type");
	if (expattribute.equals(actattribute) ) {
		System.out.println("attribute is same");
	}
	else {
		System.out.println("attribute is not same");
	}
	String actcssvalue=button.getCssValue("colour");
	if (expcssvalue.equals(actcssvalue) ) {
		System.out.println("cssvalue is same");
	}
	else {
		System.out.println("cssvalue is not same");
	}
	int act_sizewidth=button.getSize().getWidth();
	if (expsize_width==act_sizewidth ) {
		System.out.println("width is same");
	}
	else {
		System.out.println("width is not same");
	}
	int act_sizehight=button.getSize().getHeight();
	if (expsize_height==act_sizehight ) {
		System.out.println("height is same");
	}
	else {
		System.out.println("height  is not same");
	}
	int actlocation_x=button.getLocation().getX();
	if (explocation_x==actlocation_x ) {
		System.out.println("x cordinate location is same");
	}
	else {
		System.out.println("x cordinate location   is not same");
	}
	int actlocation_y=button.getLocation().getY();
	if (explocation_y==actlocation_y ) {
		System.out.println("y coordinate location is same");
	}
	else {
		System.out.println("y co-ordinate location is not same");
	}
}
}
