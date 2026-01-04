package learnWebElement;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Task_1 {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	WebDriverWait waitobj=new WebDriverWait(driver, Duration.ofSeconds(20));
	driver.manage().window().maximize();
	driver.get("https://www.shoppersstack.com/");
	waitobj.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//button[@id='loginBtn']"))));
	ExpectedConditions.visibilityOf(driver.findElement(By.xpath(null)));
	ExpectedConditions.textToBe(By.xpath(""),"");
	ExpectedConditions.presenceOfElementLocated(By.xpath(""));
	ExpectedConditions.titleContains("ShoppersStack");
	
	WebElement loginbutton=driver.findElement(By.xpath("//button[@id='loginBtn']"));
	loginbutton.click();
}
}
