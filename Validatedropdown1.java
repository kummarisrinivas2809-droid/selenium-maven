package handlingdropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Validatedropdown1 {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("file:///C:/Users/Admin/Downloads/EmbededWebpage.html");
	WebElement country1=driver.findElement(By.xpath("//select[@name='country1']"));
	WebElement country2=driver.findElement(By.xpath("//select[@name='country2']"));
	 Select single=new Select(country1);
	 single.selectByIndex(2);
	 single.selectByValue("ind");
	 single.selectByVisibleText("AUSTRALIA");
	 
	 Select multiple=new Select(country2);
     multiple.getFirstSelectedOption();
}
}
