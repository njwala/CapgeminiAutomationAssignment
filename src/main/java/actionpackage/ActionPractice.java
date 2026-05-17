package actionpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionPractice {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver driver=new ChromeDriver(options);
		driver.get("http://www.automationpractice.pl/index.php");
		WebDriverWait waitDriver=new WebDriverWait(driver,Duration.ofSeconds(10));
		By searchBoxLocator=By.id("search_query_top");
		WebElement searchBox=waitDriver.until(ExpectedConditions.visibilityOfElementLocated(searchBoxLocator));
		searchBox.sendKeys("Dress");
		//searchBox.clear();
		//searchBox.sendKeys(Keys.CONTROL+"a");
		
        Actions action=new Actions(driver);
        action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        Thread.sleep(3000);
        action.keyDown(Keys.CONTROL).sendKeys("x").keyUp(Keys.CONTROL).perform();
        Thread.sleep(3000);
        action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
        Thread.sleep(3000);
        action.keyDown(Keys.SHIFT).sendKeys("jwala").keyUp(Keys.CONTROL).perform();
        
        
        By navlinkLocator=By.xpath("\"//ul[contains(@class,'sf-menu')]//a[contains(text(),'Women')]\"");
        action.moveToElement(waitDriver.until(ExpectedConditions.visibilityOfElementLocated(navlinkLocator))).perform();
        
		
  }
}
