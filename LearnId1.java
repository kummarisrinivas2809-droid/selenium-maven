package learningLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
public class LearnId1 {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/register");
driver.findElement(By.id("gender-male")).click();
	WebElement FirstName=driver.findElement(By.id("FirstName"));
	FirstName.sendKeys("guna");
	WebElement LastName=driver.findElement(By.id("LastName"));
	LastName.sendKeys("sekhar");
	WebElement Email=driver.findElement(By.id("Email"));
	Email.sendKeys("gunabulla1229@gmail.com");
	WebElement Password=driver.findElement(By.id("Password"));
	Password.sendKeys("Sharath@143");
	WebElement ConfirmPassword=driver.findElement(By.id("ConfirmPassword"));
	ConfirmPassword.sendKeys("Sharath@143");
	driver.findElement(By.id("register-button")).click();
	}

}
