package learningLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssLocater {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/register");
	driver.manage().window().maximize();
	driver.findElement(By.cssSelector("gender-male")).click();
	WebElement Firstname =driver.findElement(By.cssSelector("Firstname"));
	Firstname.sendKeys("kummari");
	WebElement Lastname =driver.findElement(By.cssSelector("LastName"));
	Lastname.sendKeys("srinivas");
	WebElement Email =driver.findElement(By.cssSelector("Email"));
	Email.sendKeys("lovelysrinu200@gmail.com");
	WebElement Password =driver.findElement(By.cssSelector("Password"));
	Password.sendKeys("Srinu@2809");
	WebElement Conformpassword =driver.findElement(By.cssSelector("ConfirmPassword"));
	Conformpassword.sendKeys("Srinu@2809");
	driver.findElement(By.cssSelector("Register")).click();
}
}
