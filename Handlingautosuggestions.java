package learnmultipulwebelements;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlingautosuggestions{
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the data");
	String data=sc.next();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.amazon.in/");
    WebElement searchbox=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
    searchbox.sendKeys(data);
    String xpath="//div[contains(text(),'watch') and contains(@class,'s-suggestions')]";
    String dynamicxpath="//div[@class='autocomplete-results-container']//span";
    List<WebElement> autosuggestions=driver.findElements(By.xpath(dynamicxpath));
    System.out.println("autosuggestions");
    int count=autosuggestions.size();
    for (int i = 0; i < count; i++) {
    	String elements=autosuggestions.get(i).getText();
    System.out.println(data+" "+elements);}
}
}
