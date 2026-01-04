package learningLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Learnxpath {
public static void main(String[] args) {
	WebDriver driver =new ChromeDriver();
	driver.get("https://www.facebook.com/");
	//WebElement forggentenpassword=driver.findElement(By.xpath("(//a)[2]"));
	
	//WebElement forggentenpassword=driver.findElement(By.xpath("//a[text()='Forgotten password?' and contains(@href,'recover')]"));
	//forggentenpassword.click();
	
	//WebElement forggentenpassword=driver.findElement(By.xpath("//a[text()='Forgotten password?' or contains(@href,'recover')]"));
	//forggentenpassword.click();
	//WebElement forggentenpassword=driver.findElement(By.xpath("//button/following::a[@class='/97w4']"));
	//forggentenpassword.click();
	
	WebElement forggentenpassword=driver.findElement(By.xpath("//a/preceding::a[text()='Forgotten password?']"));
	forggentenpassword.click();
}
}
