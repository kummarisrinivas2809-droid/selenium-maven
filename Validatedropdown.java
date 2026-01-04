package handlingdropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Validatedropdown {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
	WebElement dropdown=driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
	Select selobj=new Select(dropdown);
	if (selobj.isMultiple()) {
		System.out.println("multiple elements");
	}
	else {
		System.out.println("single element");
	}
	
	             List<WebElement> drop=selobj.getOptions();
	         int count  = drop.size();
	          String elements = drop.get(0).getText();
	         for (int i = 0; i < count; i++) {
	        	elements = drop.get(i).getText();
				System.out.println(elements);
			}
	         selobj.selectByIndex(1);
	         selobj.selectByValue("search-alias=appliances");
	         selobj.selectByValue("Books");
}
}
