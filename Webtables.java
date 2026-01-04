package practicewebsites;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtables {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://vinothqaacademy.com/webtable/");
    WebElement table=driver.findElement(By.xpath("//table[@id='myTable']"));
    
    List<WebElement> autosuggestions=driver.findElements(By.xpath("//table[@id='myTable']//tr"));
    
    int count=autosuggestions.size();
    for (int i = 1; i < count; i++) {
    	String elements=autosuggestions.get(i).getText();
    System.out.println(elements);}
}
}
