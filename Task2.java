package learningLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	WebElement username=driver.findElement(By.id("user-name"));
	username.sendKeys("standard_user");
	
	WebElement password=driver.findElement(By.id("password"));
	password.sendKeys("secret_sauce");
	
	driver.findElement(By.id("login-button")).click();
	WebElement name=driver.findElement(By.linkText("Sauce Labs Backpack"));
	name.click();
	
	driver.findElement(By.id("add-to-cart")).click();
	driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
	driver.findElement(By.xpath("//button[@id='checkout']"));
	
	WebElement firstname=driver.findElement(By.xpath("//input[contains(@id,'first-name')]"));
	firstname.sendKeys("kummari");
	
	WebElement lastname=driver.findElement(By.xpath("//input[contains(@id,'last-name')]"));
	lastname.sendKeys("srinivas");
	
	WebElement postalcode=driver.findElement(By.xpath("//input[@id='postal-code']"));
	postalcode.sendKeys("501503");
	
	driver.findElement(By.xpath("//input[@id='continue']")).click();
	WebElement finish=driver.findElement(By.xpath("//button[@id='finish']"));
	finish.click();
	
}
}
