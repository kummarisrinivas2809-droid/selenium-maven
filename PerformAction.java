package learnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformAction {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	WebElement searchbox=driver.findElement(By.xpath("//input[@id='small-searchterms']"));
	WebElement button=driver.findElement(By.xpath("//input[@type='submit']"));
	if (searchbox.isDisplayed()&&searchbox.isEnabled()) {
		System.out.println("pass");
	}
	else
	{
	System.out.println("fail");
	}
	if (button.isDisplayed()&&button.isEnabled()) {
		System.out.println("pass");
	}
	else
	{
	System.out.println("fail");
	}
	searchbox.sendKeys("mobile");
	searchbox.clear();
	searchbox.sendKeys("bag");
	button.click();
}
}