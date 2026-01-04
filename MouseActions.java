package performmouseactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/computers");
	WebElement computer=driver.findElement(By.xpath("//ul[@class='top-menu']//a[@href='/computers']"));
    WebElement notebooks=driver.findElement(By.xpath("//ul[@class='top-menu']//li[2]//ul/li[2]/a"));
	Actions mouse=new Actions(driver);
     mouse.moveToElement(computer);
     notebooks.click();
      mouse.contextClick(notebooks);
      mouse.clickAndHold(notebooks);
      mouse.dragAndDrop(computer, notebooks);
      mouse.doubleClick(computer);
      mouse.release();
      mouse.perform();
       
}
}
