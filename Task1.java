package learningLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

       
        WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
        username.sendKeys("standard_user");

        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
        password.sendKeys("secret_sauce");

        driver.findElement(By.xpath("//input[@id='login-button']")).click();

  
        WebElement productName = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
        productName.click();

        driver.findElement(By.xpath("//button[contains(@id,'add-to-cart')]")).click();
        
        driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
        
        driver.findElement(By.xpath("//button[@id='checkout']")).click();

        
        WebElement firstName = driver.findElement(By.xpath("//input[contains(@id,'first-name')]"));
        firstName.sendKeys("kummari");

        WebElement lastName = driver.findElement(By.xpath("//input[contains(@id,'last-name')]"));
        lastName.sendKeys("srinivas");

        WebElement postalCode = driver.findElement(By.xpath("//input[@id='postal-code']"));
        postalCode.sendKeys("501503");

        driver.findElement(By.xpath("//input[@id='continue']")).click();

        WebElement finish = driver.findElement(By.xpath("//button[@id='finish']"));
        finish.click();

    }
}
